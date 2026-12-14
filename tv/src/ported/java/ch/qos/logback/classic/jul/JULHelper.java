package ch.qos.logback.classic.jul;

public class JULHelper {
    public JULHelper() {}

    public static java.util.logging.Level asJULLevel(ch.qos.logback.classic.Level level) {
        if (level == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Unexpected level [null]");
            throw illegalArgumentException;
        }
        int value = level.levelInt;
        if (value == -2147483648) {
            return java.util.logging.Level.ALL;
        }
        if (value == 5000) {
            return java.util.logging.Level.FINEST;
        }
        if (value == 10000) {
            return java.util.logging.Level.FINE;
        }
        if (value == 20000) {
            return java.util.logging.Level.INFO;
        }
        if (value == 30000) {
            return java.util.logging.Level.WARNING;
        }
        if (value == 40000) {
            return java.util.logging.Level.SEVERE;
        }
        if (value != 0x7fffffff) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected level [");
            stringBuilder.append((Object) level);
            stringBuilder.append("]");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text);
            throw illegalArgumentException2;
        }
        return java.util.logging.Level.OFF;
    }

    public static java.util.logging.Logger asJULLogger(ch.qos.logback.classic.Logger logger) {
        String text = logger.getName();
        return ch.qos.logback.classic.jul.JULHelper.asJULLogger(text);
    }

    public static java.util.logging.Logger asJULLogger(String text) {
        String text2 = ch.qos.logback.classic.jul.JULHelper.asJULLoggerName(text);
        return java.util.logging.Logger.getLogger(text2);
    }

    public static String asJULLoggerName(String text) {
        boolean flag = "ROOT".equals((Object) text);
        if (!flag) {
            return text;
        }
        return "";
    }

    public static final boolean isRegularNonRootLogger(java.util.logging.Logger logger) {
        if (logger != null) {
            String text = logger.getName();
            boolean flag = text.equals((Object) "");
            return (flag ^ true);
        }
        return false;
    }

    public static final boolean isRoot(java.util.logging.Logger logger) {
        if (logger != null) {
            String text = logger.getName();
            return text.equals((Object) "");
        }
        return false;
    }
}
