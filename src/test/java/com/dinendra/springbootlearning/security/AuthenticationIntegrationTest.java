package com.dinendra.springbootlearning.security;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class AuthenticationIntegrationTest {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Test
    void shouldRejectInvalidPasswword() {
        Authentication request = UsernamePasswordAuthenticationToken.unauthenticated("admin@bizflow.local", "incorrect password");
        Assertions.assertThrows(AuthenticationException.class, () -> authenticationManager.authenticate(request));
    }

    @Test
    void shouldAuthenticateAdminWithValidCredentials() {
        String password = System.getenv("ADMIN_PASSWORD");

        Assertions.assertNotNull(password, "ADMIN_PASSWORD must be configured for this test");

        Authentication request = UsernamePasswordAuthenticationToken.unauthenticated("admin@bizflow.local", password);

        Authentication result = authenticationManager.authenticate(request);

        assertTrue(result.isAuthenticated());

        assertEquals("admin@bizflow.local", result.getName());

        assertTrue(result.getAuthorities().stream().anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN")));
    }

}
