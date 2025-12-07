package com.trading.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SecurityConfigTest {

    private final SecurityConfig securityConfig = new SecurityConfig();

    @Test
    void securityWebFilterChainCreated() {
        ServerHttpSecurity http = ServerHttpSecurity.http();
        assertNotNull(securityConfig.securityWebFilterChain(http));
    }

    @Test
    void passwordEncoderBeanCreated() {
        PasswordEncoder encoder = securityConfig.passwordEncoder();
        assertNotNull(encoder);
    }
}
