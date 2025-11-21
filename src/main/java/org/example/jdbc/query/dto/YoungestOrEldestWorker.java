package org.example.jdbc.query.dto;

import java.time.LocalDate;

/**
 * DTO for youngest/eldest worker.
 *
 * @param type - youngest or eldest
 * @param name - worker's name
 * @param birthdate - worker's birthday
 */
public record YoungestOrEldestWorker(
        Type type,
        String name,
        LocalDate birthdate
) {}
