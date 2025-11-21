package org.example.jdbc.query.dto;

/**
 * DTO for Longest Project.
 *
 * @param name - project's name
 * @param monthCount - project's duration
 */
public record LongestProject(
        String name,
        int monthCount
) {}
