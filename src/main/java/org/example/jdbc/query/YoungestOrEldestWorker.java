package org.example.jdbc.query;

import java.time.LocalDate;

public record YoungestOrEldestWorker (
        Type type,
        String name,
        LocalDate birthdate
) {}
