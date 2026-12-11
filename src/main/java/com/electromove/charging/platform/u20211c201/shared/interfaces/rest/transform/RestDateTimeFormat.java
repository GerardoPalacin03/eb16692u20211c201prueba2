package com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Date and time format used by the REST API: {@code yyyy-MM-dd HH:mm:ss}.
 *
 * <p>The parsing is strict, so impossible dates such as 2026-02-30 are rejected instead of being adjusted.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class RestDateTimeFormat {
    /**
     * Textual pattern of the format, used to document it.
     */
    public static final String PATTERN = "yyyy-MM-dd HH:mm:ss";

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    private RestDateTimeFormat() {
    }

    /**
     * Parses a text with the REST format.
     *
     * @param text the text to parse
     * @return the {@link LocalDateTime} represented by the text
     * @throws IllegalArgumentException if the text is not a valid date and time with the REST format.
     */
    public static LocalDateTime parse(String text) {
        try {
            return LocalDateTime.parse(text, FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Date and time must have the format " + PATTERN, e);
        }
    }

    /**
     * Formats a date and time with the REST format.
     *
     * @param dateTime the value to format
     * @return the text with the format {@code yyyy-MM-dd HH:mm:ss}
     */
    public static String format(LocalDateTime dateTime) {
        return FORMATTER.format(dateTime);
    }
}
