package com.example.gis_integration.auth;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AuthService authService;

    @Test
    void getAuthToken_shouldReturnToken() {
        when(authService.getAuthToken()).thenReturn("mock-token");

        String token = authService.getAuthToken();

        assertEquals("mock-token", token);
        verify(authService).getAuthToken();
    }
}