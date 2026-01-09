package com.example.demo.product;

import java.math.BigDecimal;

public record ProductRequest(String name, BigDecimal price) {
}
