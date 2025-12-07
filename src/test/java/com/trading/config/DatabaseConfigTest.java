package com.trading.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class DatabaseConfigTest {

    @Test
    void databaseConfigLoads() {
        assertDoesNotThrow(DatabaseConfig::new);
    }
}
