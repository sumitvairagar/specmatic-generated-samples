package com.example.store;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.graphql.test.tester.GraphQlTester;
import com.example.store.config.GraphQlScalarConfig;
import com.example.store.graphql.ProductGraphQlController;
import org.springframework.context.annotation.Import;

@GraphQlTest(ProductGraphQlController.class)
@Import(GraphQlScalarConfig.class)
class GraphQlControllerTest {
    @Autowired
    private GraphQlTester graphQlTester;

    @Test
    void returnsContractProductExample() {
        graphQlTester.document("""
                query {
                  findAvailableProducts(type: gadget, pageSize: 10) { id name inventory type }
                }
                """)
            .execute()
            .path("findAvailableProducts[0].id").entity(String.class).isEqualTo("10")
            .path("findAvailableProducts[1].name").entity(String.class).isEqualTo("iPhone");
    }

    @Test
    void returnsContractOfferExample() {
        graphQlTester.document("""
                query {
                  findOffersForDate(date: "2024-12-31") { offerCode validUntil }
                }
                """)
            .execute()
            .path("findOffersForDate[0].offerCode").entity(String.class).isEqualTo("WKND30")
            .path("findOffersForDate[1].validUntil").entity(String.class).isEqualTo("2024-12-25");
    }

    @Test
    void returnsContractCreateProductExample() {
        graphQlTester.document("""
                mutation {
                  createProduct(newProduct: { name: "The Almanac", inventory: 10, type: book }) {
                    id name inventory type
                  }
                }
                """)
            .execute()
            .path("createProduct.id").entity(String.class).isEqualTo("10")
            .path("createProduct.type").entity(String.class).isEqualTo("book");
    }
}
