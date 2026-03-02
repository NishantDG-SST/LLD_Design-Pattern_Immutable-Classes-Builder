package com.example.tickets;

import java.util.regex.Pattern;
import java.util.Set;

/**
 * Central place for validation helpers.
 *
 * Students can extend this as needed.
 */
public final class Validation {

    private static final Set<String> VALID_PRIORITIES =
            Set.of("LOW", "MEDIUM", "HIGH", "CRITICAL");

    public static void requireValidId(String id) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("Id cannot be empty");

        if (id.length() > 20)
            throw new IllegalArgumentException("Id too long");

        if (!id.matches("[A-Z0-9-]+"))
            throw new IllegalArgumentException("Invalid id format");
    }

    public static void requireEmail(String email, String field) {
        if (email == null || !email.matches("^[^@]+@[^@]+\\.[^@]+$"))
            throw new IllegalArgumentException(field + " invalid");
    }


    public static void requirePriority(String priority) {
        if (!VALID_PRIORITIES.contains(priority))
            throw new IllegalArgumentException("Invalid priority");
    }

    public static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }

    public static void requireMaxLen(String value, int max, String fieldName) {
        if (value != null && value.length() > max) {
            throw new IllegalArgumentException(fieldName + " must be <= " + max + " chars");
        }
    }

    public static void requireRange(Integer value, int min, int max, String fieldName) {
        if (value == null) return; // optional
        if (value < min || value > max) {
            throw new IllegalArgumentException(fieldName + " must be between " + min + " and " + max);
        }
    }

}