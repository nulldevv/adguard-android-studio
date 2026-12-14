package ch.qos.logback.core.util;

public class FileSize {
    private static final int DOUBLE_GROUP = 1;
    private static final java.util.regex.Pattern FILE_SIZE_PATTERN;
    public static final long GB_COEFFICIENT = 1073741824L;
    public static final long KB_COEFFICIENT = 1024L;
    private static final String LENGTH_PART = "([0-9]+)";
    public static final long MB_COEFFICIENT = 1048576L;
    private static final int UNIT_GROUP = 2;
    private static final String UNIT_PART = "(|kb|mb|gb)s?";
    final long size;

    static {
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("([0-9]+)\\s*(|kb|mb|gb)s?", 2);
        FILE_SIZE_PATTERN = pattern;
    }

    public FileSize(long value) {
        this.size = value;
    }

    public static ch.qos.logback.core.util.FileSize valueOf(String text) {
        java.util.regex.Pattern pattern = ch.qos.logback.core.util.FileSize.FILE_SIZE_PATTERN;
        java.util.regex.Matcher matcher = pattern.matcher((CharSequence) text);
        boolean flag = matcher.matches();
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("String value [");
            stringBuilder.append(text);
            stringBuilder.append("] is not in the expected format.");
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        String text3 = matcher.group(1);
        String text4 = matcher.group(2);
        Long item = Long.valueOf(text3);
        long value = item.longValue();
        boolean flag2 = text4.equalsIgnoreCase("");
        if (!flag2) {
            boolean flag3 = text4.equalsIgnoreCase("kb");
            if (!flag3) {
                boolean flag4 = text4.equalsIgnoreCase("mb");
                if (!flag4) {
                    boolean flag5 = text4.equalsIgnoreCase("gb");
                    if (!flag5) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Unexpected ");
                        stringBuilder2.append(text4);
                        String text5 = stringBuilder2.toString();
                        IllegalStateException illegalStateException = new IllegalStateException(text5);
                        throw illegalStateException;
                    }
                    long value2 = (value * 1073741824L);
                    return new ch.qos.logback.core.util.FileSize(value2);
                }
                long value3 = (value * 1048576L);
                return new ch.qos.logback.core.util.FileSize(value3);
            }
            long value4 = (value * 1024L);
            return new ch.qos.logback.core.util.FileSize(value4);
        }
        long value5 = (value * 1L);
        return new ch.qos.logback.core.util.FileSize(value5);
    }

    public long getSize() {
        return this.size;
    }

    public String toString() {
        long value = this.size;
        long value2 = (value / 1024L);
        int value3 = Long.compare(value2, 0L);
        if (value3 != 0) {
            long value4 = (value / 1048576L);
            int value5 = Long.compare(value4, 0L);
            if (value5 != 0) {
                long value6 = (value / 1073741824L);
                int value7 = Long.compare(value6, 0L);
                if (value7 != 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(value6);
                    stringBuilder.append(" GB");
                    return stringBuilder.toString();
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(value4);
                stringBuilder2.append(" MB");
                return stringBuilder2.toString();
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(value2);
            stringBuilder3.append(" KB");
            return stringBuilder3.toString();
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        long value8 = this.size;
        stringBuilder4.append(value8);
        stringBuilder4.append(" Bytes");
        return stringBuilder4.toString();
    }
}
