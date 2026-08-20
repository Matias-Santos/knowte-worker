package com.knowtes.worker.knowte.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Locale;

public enum LinkType {
    SUPPORTS,
    CONTRADICTS,
    CAUSES,
    EVOLVES_TO,
    RELATED;

    @JsonCreator
    public static LinkType fromJson(String value) {
        return LinkType.valueOf(value.toUpperCase(Locale.ROOT));
    }

    @JsonValue
    public String toJson() {
        return name().toLowerCase(Locale.ROOT);
    }
}
