package com.trading;

import org.junit.jupiter.api.Test;

class TradingApplicationTest {

    @Test
    void mainRunsApplication() {
        // Run main with a flag that disables SQL initialization to avoid R2DBC/data.sql issues during tests.
        TradingApplication.main(new String[]{"--spring.sql.init.mode=never", "--spring.main.web-application-type=reactive"});
    }
}
