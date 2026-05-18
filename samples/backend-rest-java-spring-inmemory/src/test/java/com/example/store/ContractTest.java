package com.example.store;

import io.specmatic.test.SpecmaticContractTest;
import org.junit.jupiter.api.BeforeAll;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class ContractTest implements SpecmaticContractTest {

    @LocalServerPort
    private int port;

    @BeforeAll
    public static void setUp() {
        String baseUrl = System.getenv("SUT_BASE_URL");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "http://localhost:8080";
        }
        System.setProperty("testBaseURL", baseUrl);
    }
}
