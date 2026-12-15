package ch.qos.logback.classic.spi;

import ch.qos.logback.core.CoreConstants;

public class ThrowableProxyUtil {
    private static final int BUILDER_CAPACITY = 2048;
    public static final int REGULAR_EXCEPTION_INDENT = 1;
    public static final int SUPPRESSED_EXCEPTION_INDENT = 1;

    public static String asString(IThrowableProxy iThrowableProxy) {
        StringBuilder builder = new StringBuilder(2048);
        recursiveAppend(builder, null, 1, iThrowableProxy);
        return builder.toString();
    }

    public static void build(ThrowableProxy throwableProxy, Throwable error, ThrowableProxy throwableProxy2) {
        StackTraceElement[] stackTrace = error.getStackTrace();
        int number;
        if (throwableProxy2 != null) {
            number = findNumberOfCommonFrames(stackTrace, throwableProxy2.getStackTraceElementProxyArray());
        } else {
            number = -1;
        }

        throwableProxy.commonFrames = number;
        throwableProxy.stackTraceElementProxyArray = steArrayToStepArray(stackTrace);
    }

    public static int findNumberOfCommonFrames(StackTraceElement[] values, StackTraceElementProxy[] values2) {
        int number = 0;
        int number2 = 0;
        int number3 = number;
        if (values2 != null) {
            if (values == null) {
                number3 = number;
            } else {
                int number4 = values.length - 1;
                number = values2.length - 1;

                while (true) {
                    number3 = number2;
                    if (number4 < 0) {
                        break;
                    }

                    number3 = number2;
                    if (number < 0) {
                        break;
                    }

                    number3 = number2;
                    if (!values[number4].equals(values2[number].ste)) {
                        break;
                    }

                    number2++;
                    number4--;
                    number--;
                }
            }
        }

        return number3;
    }

    public static void indent(StringBuilder builder, int number) {
        for (int index = 0; index < number; index++) {
            builder.append('\t');
        }
    }

    private static void recursiveAppend(StringBuilder builder, String text, int number, IThrowableProxy iThrowableProxy) {
        if (iThrowableProxy != null) {
            subjoinFirstLine(builder, text, number, iThrowableProxy);
            builder.append(CoreConstants.LINE_SEPARATOR);
            subjoinSTEPArray(builder, number, iThrowableProxy);
            IThrowableProxy[] suppressed = iThrowableProxy.getSuppressed();
            if (suppressed != null) {
                int number2 = suppressed.length;

                for (int index = 0; index < number2; index++) {
                    recursiveAppend(builder, "Suppressed: ", number + 1, suppressed[index]);
                }
            }

            recursiveAppend(builder, "Caused by: ", number, iThrowableProxy.getCause());
        }
    }

    public static StackTraceElementProxy[] steArrayToStepArray(StackTraceElement[] values) {
        int number = 0;
        if (values == null) {
            return new StackTraceElementProxy[0];
        } else {
            int number2 = values.length;

            StackTraceElementProxy[] values2;
            for (values2 = new StackTraceElementProxy[number2]; number < number2; number++) {
                values2[number] = new StackTraceElementProxy(values[number]);
            }

            return values2;
        }
    }

    private static void subjoinExceptionMessage(StringBuilder builder, IThrowableProxy iThrowableProxy) {
        builder.append(iThrowableProxy.getClassName());
        builder.append(": ");
        builder.append(iThrowableProxy.getMessage());
    }

    public static void subjoinFirstLine(StringBuilder builder, IThrowableProxy iThrowableProxy) {
        if (iThrowableProxy.getCommonFrames() > 0) {
            builder.append("Caused by: ");
        }

        subjoinExceptionMessage(builder, iThrowableProxy);
    }

    private static void subjoinFirstLine(StringBuilder builder, String text, int number, IThrowableProxy iThrowableProxy) {
        indent(builder, number - 1);
        if (text != null) {
            builder.append(text);
        }

        subjoinExceptionMessage(builder, iThrowableProxy);
    }

    public static void subjoinFirstLineRootCauseFirst(StringBuilder builder, IThrowableProxy iThrowableProxy) {
        if (iThrowableProxy.getCause() != null) {
            builder.append("Wrapped by: ");
        }

        subjoinExceptionMessage(builder, iThrowableProxy);
    }

    public static void subjoinPackagingData(StringBuilder builder, StackTraceElementProxy stackTraceElementProxy) {
        if (stackTraceElementProxy != null) {
            ClassPackagingData classPackagingData = stackTraceElementProxy.getClassPackagingData();
            if (classPackagingData != null) {
                String text;
                if (!classPackagingData.isExact()) {
                    text = " ~[";
                } else {
                    text = " [";
                }

                builder.append(text);
                builder.append(classPackagingData.getCodeLocation());
                builder.append(':');
                builder.append(classPackagingData.getVersion());
                builder.append(']');
            }
        }
    }

    public static void subjoinSTEP(StringBuilder builder, StackTraceElementProxy stackTraceElementProxy) {
        builder.append(stackTraceElementProxy.toString());
        subjoinPackagingData(builder, stackTraceElementProxy);
    }

    public static void subjoinSTEPArray(StringBuilder builder, int number, IThrowableProxy iThrowableProxy) {
        StackTraceElementProxy[] stackTraceElementProxyArray = iThrowableProxy.getStackTraceElementProxyArray();
        int commonFrames = iThrowableProxy.getCommonFrames();

        for (int index = 0; index < stackTraceElementProxyArray.length - commonFrames; index++) {
            StackTraceElementProxy stackTraceElementProxy = stackTraceElementProxyArray[index];
            indent(builder, number);
            subjoinSTEP(builder, stackTraceElementProxy);
            builder.append(CoreConstants.LINE_SEPARATOR);
        }

        if (commonFrames > 0) {
            indent(builder, number);
            builder.append("... ");
            builder.append(commonFrames);
            builder.append(" common frames omitted");
            builder.append(CoreConstants.LINE_SEPARATOR);
        }
    }

    public static void subjoinSTEPArray(StringBuilder builder, IThrowableProxy iThrowableProxy) {
        subjoinSTEPArray(builder, 1, iThrowableProxy);
    }
}
