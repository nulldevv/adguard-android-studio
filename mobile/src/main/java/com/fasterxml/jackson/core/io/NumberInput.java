package com.fasterxml.jackson.core.io;

import java.math.BigDecimal;

public final class NumberInput {
    static final long L_BILLION = 1_000_000_000L;
    static final String MAX_LONG_STR = String.valueOf(Long.MAX_VALUE);
    static final String MIN_LONG_STR_NO_SIGN = String.valueOf(Long.MIN_VALUE).substring(1);
    public static final String NASTY_SMALL_DOUBLE = "2.2250738585072012e-308";

    private static NumberFormatException _badBD(String text) {
        return new NumberFormatException("Value \"" + text + "\" can not be represented as BigDecimal");
    }

    /** The caller supplies the unsigned decimal digits and the sign separately. */
    public static boolean inLongRange(String digits, boolean negative) {
        String limit = negative ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        if (digits.length() != limit.length()) return digits.length() < limit.length();
        return digits.compareTo(limit) <= 0;
    }

    public static boolean inLongRange(char[] digits, int offset, int length, boolean negative) {
        String limit = negative ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        if (length != limit.length()) return length < limit.length();
        for (int i = 0; i < length; i++) {
            int difference = digits[offset + i] - limit.charAt(i);
            if (difference != 0) return difference < 0;
        }
        return true;
    }

    public static double parseAsDouble(String text, double fallback) {
        if (text == null) return fallback;
        String value = text.trim();
        if (value.isEmpty()) return fallback;
        try {
            return parseDouble(value);
        } catch (NumberFormatException invalid) {
            return fallback;
        }
    }

    public static int parseAsInt(String text, int fallback) {
        if (text == null) return fallback;
        String value = text.trim();
        if (value.isEmpty()) return fallback;
        int first = value.startsWith("-") ? 1 : 0;
        if (value.startsWith("+")) value = value.substring(1);
        try {
            for (int i = first; i < value.length(); i++) {
                char digit = value.charAt(i);
                if (digit < '0' || digit > '9') return (int) parseDouble(value);
            }
            return Integer.parseInt(value);
        } catch (NumberFormatException invalid) {
            return fallback;
        }
    }

    public static long parseAsLong(String text, long fallback) {
        if (text == null) return fallback;
        String value = text.trim();
        if (value.isEmpty()) return fallback;
        int first = value.startsWith("-") ? 1 : 0;
        if (value.startsWith("+")) value = value.substring(1);
        try {
            for (int i = first; i < value.length(); i++) {
                char digit = value.charAt(i);
                if (digit < '0' || digit > '9') return (long) parseDouble(value);
            }
            return Long.parseLong(value);
        } catch (NumberFormatException invalid) {
            return fallback;
        }
    }

    public static BigDecimal parseBigDecimal(String text) {
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException invalid) {
            throw _badBD(text);
        }
    }

    public static BigDecimal parseBigDecimal(char[] digits) {
        return parseBigDecimal(digits, 0, digits.length);
    }

    public static BigDecimal parseBigDecimal(char[] digits, int offset, int length) {
        try {
            return new BigDecimal(digits, offset, length);
        } catch (NumberFormatException invalid) {
            throw _badBD(new String(digits, offset, length));
        }
    }

    public static double parseDouble(String text) {
        return NASTY_SMALL_DOUBLE.equals(text) ? Double.MIN_VALUE : Double.parseDouble(text);
    }

    public static int parseInt(String text) {
        boolean negative = text.charAt(0) == '-';
        int first = negative ? 1 : 0;
        int length = text.length() - first;
        if (length == 0 || length > 9) return Integer.parseInt(text);
        int value = 0;
        for (int i = first; i < text.length(); i++) {
            char digit = text.charAt(i);
            if (digit < '0' || digit > '9') return Integer.parseInt(text);
            value = value * 10 + (digit - '0');
        }
        return negative ? -value : value;
    }

    /** Fast path for a previously validated group of one to nine digits. */
    public static int parseInt(char[] digits, int offset, int length) {
        if (length < 2 || length > 9) return digits[offset + length - 1] - '0';
        int value = 0;
        for (int i = 0; i < length; i++) {
            value = value * 10 + (digits[offset + i] - '0');
        }
        return value;
    }

    public static long parseLong(String text) {
        return text.length() <= 9 ? parseInt(text) : Long.parseLong(text);
    }

    public static long parseLong(char[] digits, int offset, int length) {
        int highDigits = length - 9;
        long high = parseInt(digits, offset, highDigits);
        int low = parseInt(digits, offset + highDigits, 9);
        return high * L_BILLION + low;
    }
}
