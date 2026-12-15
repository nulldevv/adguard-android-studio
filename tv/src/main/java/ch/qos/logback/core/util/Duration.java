package ch.qos.logback.core.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Duration {
    static final long DAYS_COEFFICIENT = 86400000L;
    private static final int DOUBLE_GROUP = 1;
    private static final String DOUBLE_PART = "([0-9]*(.[0-9]+)?)";
    private static final Pattern DURATION_PATTERN = Pattern.compile("([0-9]*(.[0-9]+)?)\\s*(|milli(second)?|second(e)?|minute|hour|day)s?", 2);
    static final long HOURS_COEFFICIENT = 3600000L;
    static final long MINUTES_COEFFICIENT = 60000L;
    static final long SECONDS_COEFFICIENT = 1000L;
    private static final int UNIT_GROUP = 3;
    private static final String UNIT_PART = "(|milli(second)?|second(e)?|minute|hour|day)s?";
    final long millis;

    public Duration(long millis) {
        this.millis = millis;
    }

    public static Duration buildByDays(double amount) {
        return new Duration((long)(amount * 8.64E7));
    }

    public static Duration buildByHours(double amount) {
        return new Duration((long)(amount * 3600000.0));
    }

    public static Duration buildByMilliseconds(double amount) {
        return new Duration((long)amount);
    }

    public static Duration buildByMinutes(double amount) {
        return new Duration((long)(amount * 60000.0));
    }

    public static Duration buildBySeconds(double amount) {
        return new Duration((long)(amount * 1000.0));
    }

    public static Duration buildUnbounded() {
        return new Duration(Long.MAX_VALUE);
    }

    public static Duration valueOf(String text) {
        Matcher matcher = DURATION_PATTERN.matcher(text);
        if (matcher.matches()) {
            text = matcher.group(1);
            String text2 = matcher.group(3);
            double amount = Double.valueOf(text);
            if (text2.equalsIgnoreCase("milli") || text2.equalsIgnoreCase("millisecond") || text2.length() == 0) {
                return buildByMilliseconds(amount);
            } else if (text2.equalsIgnoreCase("second") || text2.equalsIgnoreCase("seconde")) {
                return buildBySeconds(amount);
            } else if (text2.equalsIgnoreCase("minute")) {
                return buildByMinutes(amount);
            } else if (text2.equalsIgnoreCase("hour")) {
                return buildByHours(amount);
            } else if (text2.equalsIgnoreCase("day")) {
                return buildByDays(amount);
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("Unexpected ");
                builder.append(text2);
                throw new IllegalStateException(builder.toString());
            }
        } else {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("String value [");
            builder2.append(text);
            builder2.append("] is not in the expected format.");
            throw new IllegalArgumentException(builder2.toString());
        }
    }

    public long getMilliseconds() {
        return this.millis;
    }

    public String toString() {
        long millis = this.millis;
        StringBuilder builder;
        String text;
        if (millis < 1000L) {
            builder = new StringBuilder();
            builder.append(this.millis);
            text = " milliseconds";
        } else if (millis < 60000L) {
            builder = new StringBuilder();
            builder.append(this.millis / 1000L);
            text = " seconds";
        } else if (millis < 3600000L) {
            builder = new StringBuilder();
            builder.append(this.millis / 60000L);
            text = " minutes";
        } else {
            builder = new StringBuilder();
            builder.append(this.millis / 3600000L);
            text = " hours";
        }

        builder.append(text);
        return builder.toString();
    }
}
