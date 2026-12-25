package com.epam.bsp.controller.command;

import com.epam.bsp.dao.criteria.Range;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility for tokenizing command lines (preserving quoted values) and parsing {@code key=value} arguments.
 */
public final class QueryParser {
    private QueryParser() {
    }

    public static List<String> tokenize(String input) {
        List<String> tokens = new ArrayList<>();
        if (input == null || input.trim().isEmpty()) {
            return tokens;
        }
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == '"') {
                inQuotes = !inQuotes;
            } else if (Character.isWhitespace(ch) && !inQuotes) {
                if (current.length() > 0) {
                    tokens.add(current.toString());
                    current.setLength(0);
                }
            } else {
                current.append(ch);
            }
        }
        if (inQuotes) {
            throw new IllegalArgumentException("Unclosed quotation mark in command");
        }
        if (current.length() > 0) {
            tokens.add(current.toString());
        }
        return tokens;
    }

    public static Map<String, String> parseKeyValues(List<String> tokens, int startIndex) {
        Map<String, String> params = new LinkedHashMap<>();
        for (int i = startIndex; i < tokens.size(); i++) {
            String token = tokens.get(i);
            int eq = token.indexOf('=');
            if (eq <= 0 || eq == token.length() - 1) {
                throw new IllegalArgumentException("Invalid parameter syntax (expected key=value): " + token);
            }
            String key = token.substring(0, eq).trim().toLowerCase();
            String value = token.substring(eq + 1).trim();
            params.put(key, value);
        }
        return params;
    }

    public static Range<Double> parseDoubleRange(String raw, String field) {
        String[] parts = splitRange(raw);
        try {
            Double min = parts[0].isEmpty() ? null : Double.parseDouble(parts[0]);
            Double max = parts[1] == null || parts[1].isEmpty() ? null : Double.parseDouble(parts[1]);
            if (parts.length == 1) {
                max = min;
            }
            return new Range<>(min, max);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid numeric range for " + field + ": " + raw, e);
        }
    }

    public static Range<Integer> parseIntRange(String raw, String field) {
        String[] parts = splitRange(raw);
        try {
            Integer min = parts[0].isEmpty() ? null : Integer.parseInt(parts[0]);
            Integer max = parts[1] == null || parts[1].isEmpty() ? null : Integer.parseInt(parts[1]);
            if (parts.length == 1) {
                max = min;
            }
            return new Range<>(min, max);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid integer range for " + field + ": " + raw, e);
        }
    }

    public static int parseInt(String raw, String field) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid integer for " + field + ": " + raw, e);
        }
    }

    public static boolean parseBoolean(String raw, String field) {
        String val = raw.trim().toLowerCase();
        if ("true".equals(val) || "yes".equals(val)) {
            return true;
        }
        if ("false".equals(val) || "no".equals(val)) {
            return false;
        }
        throw new IllegalArgumentException("Invalid boolean for " + field + ": " + raw);
    }

    private static String[] splitRange(String raw) {
        if (raw.contains(";")) {
            String[] split = raw.split(";", -1);
            if (split.length != 2) {
                throw new IllegalArgumentException("Range must have at most one ';': " + raw);
            }
            return new String[] {split[0].trim(), split[1].trim()};
        }
        return new String[] {raw.trim(), raw.trim()};
    }
}
