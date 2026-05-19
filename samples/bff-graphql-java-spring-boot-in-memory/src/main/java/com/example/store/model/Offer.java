package com.example.store.model;

import java.time.LocalDate;

public record Offer(String offerCode, LocalDate validUntil) {
}
