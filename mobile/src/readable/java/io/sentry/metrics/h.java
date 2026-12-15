package io.sentry.metrics;

import io.sentry.u0;
import io.sentry.util.s;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;

/** MetricsHelper.java */
public final class h {
    public static final Pattern a = Pattern.compile("\\W+");
    public static final Pattern b = Pattern.compile("[^\\w\\-.]+");
    public static final Pattern c = Pattern.compile("[^\\w\\-./]+");
    public static long d = (long)(new s().d() * 10000.0F);

    public static void a(long number, Collection collection, StringBuilder builder) {
        for (Object elementOfvar6 : collection) {
            e value = (e) elementOfvar6;
            builder.append(e(value.a()));
            builder.append("@");
            builder.append(h(d(value.d())));

            for (Object value2 : value.f()) {
                builder.append(":");
                builder.append(value2);
            }

            builder.append("|");
            builder.append(value.c().statsdCode);
            Map map = value.b();
            if (map != null) {
                builder.append("|#");
                Iterator iterator = map.entrySet().iterator();
                boolean flag = true;

                while (iterator.hasNext()) {
                    Entry entry = (Entry)iterator.next();
                    String text = f((String)entry.getKey());
                    if (flag) {
                        flag = false;
                    } else {
                        builder.append(",");
                    }

                    builder.append(text);
                    builder.append(":");
                    builder.append(g((String)entry.getValue()));
                }
            }

            builder.append("|T");
            builder.append(number);
            builder.append("\n");
        }
    }

    public static long b(long number) {
        return number - 10000L - d;
    }

    public static long c(long number) {
        long number2 = number / 1000L / 10L * 10L;
        return number >= 0L ? number2 : number2 - 1L;
    }

    public static String d(u0 value) {
        String text;
        if (value != null) {
            text = value.apiName();
        } else {
            text = "none";
        }

        return text;
    }

    public static String e(String text) {
        return b.matcher(text).replaceAll("_");
    }

    public static String f(String text) {
        return c.matcher(text).replaceAll("");
    }

    public static String g(String text) {
        StringBuilder builder = new StringBuilder(text.length());

        for (int index = 0; index < text.length(); index++) {
            char character = text.charAt(index);
            if (character == '\n') {
                builder.append("\\n");
            } else if (character == '\r') {
                builder.append("\\r");
            } else if (character == '\t') {
                builder.append("\\t");
            } else if (character == '\\') {
                builder.append("\\\\");
            } else if (character == '|') {
                builder.append("\\u{7c}");
            } else if (character == ',') {
                builder.append("\\u{2c}");
            } else {
                builder.append(character);
            }
        }

        return builder.toString();
    }

    public static String h(String text) {
        return a.matcher(text).replaceAll("");
    }
}
