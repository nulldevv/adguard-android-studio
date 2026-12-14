package ch.qos.logback.classic.util;

public class LoggerNameUtil {
    public LoggerNameUtil() {}

    public static int getFirstSeparatorIndexOf(String text) {
        return ch.qos.logback.classic.util.LoggerNameUtil.getSeparatorIndexOf(text, 0);
    }

    public static int getSeparatorIndexOf(String text, int value) {
        int value2 = text.indexOf(46, value);
        int value3 = text.indexOf(36, value);
        if (value2 != -1) {
            if (value2 != -1) {
                if (value3 != -1) {
                    if (value2 >= value3) {
                        return value3;
                    }
                    return value2;
                }
                return value2;
            }
            return value3;
        }
        if (value3 != -1) {
            if (value2 != -1) {
                if (value3 != -1) {
                    if (value2 >= value3) {
                        return value3;
                    }
                    return value2;
                }
                return value2;
            }
            return value3;
        }
        return -1;
    }
}
