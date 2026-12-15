package ch.qos.logback.classic.spi;

public class STEUtil {
    public static int findNumberOfCommonFrames(StackTraceElement[] values, StackTraceElementProxy[] values2) {
        int number = 0;
        if (values2 == null) {
            return 0;
        } else {
            int number2 = values.length - 1;

            for (int index = values2.length - 1; number2 >= 0 && index >= 0 && values[number2].equals(values2[index].ste); index--) {
                number++;
                number2--;
            }

            return number;
        }
    }
}
