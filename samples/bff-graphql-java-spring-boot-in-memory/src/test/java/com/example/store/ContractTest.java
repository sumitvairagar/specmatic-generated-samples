package com.example.store;

import io.specmatic.test.SpecmaticContractTest;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.boot.test.context.SpringBootTest;

@Tag("contract")
@EnabledIfEnvironmentVariable(named = "SPECMATIC_GRAPHQL_CONTRACT_TESTS", matches = "true")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
class ContractTest implements SpecmaticContractTest {
    @BeforeAll
    static void setUp() {
        String baseUrl = System.getenv().getOrDefault("SUT_BASE_URL", "http://localhost:8080");
        System.setProperty("testBaseURL", baseUrl);
    }
}
