package com.taskdesk.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Priority {
    HIGH, LOW;

    @JsonCreator
    public static Priority from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("priority is required");
        }
        try {
            return Priority.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("priority must be HIGH or LOW");
        }
    }
}