package ch.qos.logback.core.util;

public class ContentTypeUtil {
    public ContentTypeUtil() {}

    public static String getSubType(String text) {
        if (text != null) {
            int value = text.indexOf(47);
            if (value != -1) {
                int value2 = (value + 1);
                int value3 = text.length();
                if (value2 >= value3) {
                    return null;
                }
                return text.substring(value2);
            }
            return null;
        }
        return null;
    }

    public static boolean isTextual(String text) {
        if (text != null) {
            return text.startsWith("text");
        }
        return false;
    }
}
