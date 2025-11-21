package org.example.jdbc.query.dto;

/**
 * DTO for worker with max salary.
 *
 * @param name - worker's name
 * @param salary - worker's salary
 */
public record MaxSalaryWorker(
        String name,
        int salary
) {}
