package org.example.jdbc.query.dto;

/**
 * DTO for client with maximum projects.
 *
 * @param name - client's name
 * @param projectsCount - number to project's assigned to the client
 */
public record MaxProjectsClient(
        String name,
        int projectsCount
) {}
