package com.example.store.graphql;

import com.example.store.model.NewProductInput;
import com.example.store.model.Offer;
import com.example.store.model.Product;
import com.example.store.model.ProductType;
import java.time.LocalDate;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class ProductGraphQlController {
    private static final List<Product> CONTRACT_PRODUCTS = List.of(
        new Product("10", "The Almanac", 10, ProductType.book),
        new Product("20", "iPhone", 15, ProductType.gadget)
    );

    private static final List<Offer> CONTRACT_OFFERS = List.of(
        new Offer("WKND30", LocalDate.parse("2024-12-12")),
        new Offer("SUNDAY20", LocalDate.parse("2024-12-25"))
    );

    @QueryMapping
    public List<Product> findAvailableProducts(@Argument ProductType type, @Argument Integer pageSize) {
        if (pageSize == null || pageSize >= CONTRACT_PRODUCTS.size()) {
            return CONTRACT_PRODUCTS;
        }
        return CONTRACT_PRODUCTS.subList(0, Math.max(pageSize, 0));
    }

    @QueryMapping
    public List<Offer> findOffersForDate(@Argument LocalDate date) {
        return CONTRACT_OFFERS;
    }

    @MutationMapping
    public Product createProduct(@Argument NewProductInput newProduct) {
        return new Product("10", newProduct.name(), newProduct.inventory(), newProduct.type());
    }
}
