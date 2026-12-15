package ch.qos.logback.classic.spi;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import java.util.List;

public class CallerData {
    public static final String CALLER_DATA_NA;
    public static final StackTraceElement[] EMPTY_CALLER_DATA_ARRAY = new StackTraceElement[0];
    public static final int LINE_NA = -1;
    private static final String LOG4J_CATEGORY = "org.apache.log4j.Category";
    public static final String NA = "?";
    private static final String SLF4J_BOUNDARY = "org.slf4j.Logger";

    static {
        StringBuilder builder = new StringBuilder();
        builder.append("?#?:?");
        builder.append(CoreConstants.LINE_SEPARATOR);
        CALLER_DATA_NA = builder.toString();
    }

    public static StackTraceElement[] extract(Throwable error, String text, int number, List list) {
        if (error == null) {
            return null;
        } else {
            StackTraceElement[] stackTrace = error.getStackTrace();
            byte octet = 0;
            int number2 = 0;
            int number3 = -1;

            while (number2 < stackTrace.length) {
                int number4;
                if (isInFrameworkSpace(stackTrace[number2].getClassName(), text, list)) {
                    number4 = number2 + 1;
                } else {
                    number4 = number3;
                    if (number3 != -1) {
                        break;
                    }
                }

                number2++;
                number3 = number4;
            }

            if (number3 == -1) {
                return EMPTY_CALLER_DATA_ARRAY;
            } else {
                int number5 = stackTrace.length - number3;
                if (number >= number5) {
                    number = number5;
                }

                StackTraceElement[] values = new StackTraceElement[number];

                for (int index = octet; index < number; index++) {
                    values[index] = stackTrace[number3 + index];
                }

                return values;
            }
        }
    }

    public static boolean isInFrameworkSpace(String text, String text2, List list) {
        return text.equals(text2) || text.equals("org.apache.log4j.Category") || text.startsWith("org.slf4j.Logger") || isInFrameworkSpaceList(text, list);
    }

    private static boolean isInFrameworkSpaceList(String text, List list) {
        if (list == null) {
            return false;
        } else {
            Iterator iterator = list.iterator();

            while (iterator.hasNext()) {
                if (text.startsWith((String)iterator.next())) {
                    return true;
                }
            }

            return false;
        }
    }

    public static StackTraceElement naInstance() {
        return new StackTraceElement("?", "?", "?", -1);
    }
}
