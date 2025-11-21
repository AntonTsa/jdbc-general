package org.example.jdbc.query.dto;

/**
 * DTOfor Project with price.
 *
 * @param name - project's name
 * @param price - project's total price
 */
public record ProjectPrice(
        String name,
        int price
) {}
