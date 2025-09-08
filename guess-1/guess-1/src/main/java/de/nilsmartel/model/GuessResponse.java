package de.nilsmartel.model;

public enum GuessResponse {
    TooLow,
    Hacked,
    TooHigh;

    public static GuessResponse fromString(String value) {
        return switch (value.toLowerCase()) {
            case "\"too low\"" -> TooLow;
            case "\"hacked\"" -> Hacked;
            case "\"too high\"" -> TooHigh;
            default -> throw new IllegalArgumentException("Unknown value: " + value);
        };
    }
}
