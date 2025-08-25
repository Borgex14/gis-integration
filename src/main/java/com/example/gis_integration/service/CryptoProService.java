package com.example.gis_integration.service;

import com.example.gis_integration.exception.CryptoException;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Base64;

@Service
@ConditionalOnProperty(name = "crypto.pro.enabled", havingValue = "true", matchIfMissing = false)
public class CryptoProService {
    private static final Logger log = LoggerFactory.getLogger(CryptoProService.class);

    private Provider provider;
    @Getter
    private boolean enabled = false;

    @Value("${crypto.keystore.path:}")
    private String keystorePath;

    @Value("${crypto.keystore.password:}")
    private String keystorePassword;

    @Value("${crypto.key.alias:}")
    private String keyAlias;

    @Value("${crypto.key.password:}")
    private String keyPassword;

    public CryptoProService() {
    }

    @PostConstruct
    public void init() {
        try {
            this.provider = Security.getProvider("JCP");
            if (this.provider != null) {
                this.enabled = true;
                log.info("CryptoPro provider initialized successfully");
            } else {
                log.warn("CryptoPro provider not available. Using mock mode.");
                this.enabled = false;
            }
        } catch (Exception e) {
            log.warn("Failed to initialize CryptoPro provider: {}", e.getMessage());
            this.enabled = false;
        }
    }

    public String signData(String data) {
        if (!enabled) {
            log.warn("CryptoPro disabled, returning mock signature");
            return "MOCK_SIGNATURE_" + Base64.getEncoder().encodeToString(
                    data.getBytes(StandardCharsets.UTF_8));
        }
        try {
            PrivateKey privateKey = loadPrivateKey();
            Signature signature = Signature.getInstance("GOST3411WITHECGOST3410", provider);
            signature.initSign(privateKey);
            signature.update(data.getBytes(StandardCharsets.UTF_8));
            byte[] signedData = signature.sign();
            return Base64.getEncoder().encodeToString(signedData);
        } catch (Exception e) {
            throw new CryptoException("Error signing data", e);
        }
    }

    public String signDocument(Object document) {
        try {
            String documentString = convertDocumentToString(document);
            return signData(documentString);
        } catch (Exception e) {
            throw new CryptoException("Error signing document", e);
        }
    }

    public boolean verifySignature(String data, String signature, String certificateBase64) {
        if (!enabled) {
            log.warn("CryptoPro disabled, signature verification skipped");
            return true;
        }
        try {
            Certificate certificate = loadCertificateFromBase64(certificateBase64);
            Signature sig = Signature.getInstance("GOST3411WITHECGOST3410", provider);
            sig.initVerify(certificate);
            sig.update(data.getBytes(StandardCharsets.UTF_8));
            byte[] signatureBytes = Base64.getDecoder().decode(signature);
            return sig.verify(signatureBytes);
        } catch (Exception e) {
            throw new CryptoException("Error verifying signature", e);
        }
    }

    private PrivateKey loadPrivateKey() {
        try {
            KeyStore keyStore = KeyStore.getInstance("HDImageStore", provider);
            keyStore.load(null, null);

            Key key = keyStore.getKey(keyAlias, keyPassword.toCharArray());
            if (key instanceof PrivateKey) {
                return (PrivateKey) key;
            }
            throw new CryptoException("Private key not found for alias: " + keyAlias);
        } catch (Exception e) {
            throw new CryptoException("Error loading private key", e);
        }
    }

    private Certificate loadCertificateFromBase64(String certificateBase64) {
        try {
            byte[] certBytes = Base64.getDecoder().decode(certificateBase64);
            CertificateFactory certFactory = CertificateFactory.getInstance("X.509");
            return certFactory.generateCertificate(new ByteArrayInputStream(certBytes));
        } catch (Exception e) {
            throw new CryptoException("Error loading certificate from Base64", e);
        }
    }

    private String convertDocumentToString(Object document) {
        if (document == null) {
            return "";
        }
        return document.toString();
    }

    public String getCertificateBase64() {
        if (!enabled) {
            log.warn("CryptoPro disabled, returning mock certificate");
            return "MOCK_CERTIFICATE_BASE64";
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("HDImageStore", provider);
            keyStore.load(null, null);
            Certificate certificate = keyStore.getCertificate(keyAlias);
            return Base64.getEncoder().encodeToString(certificate.getEncoded());
        } catch (Exception e) {
            throw new CryptoException("Error getting certificate", e);
        }
    }

}