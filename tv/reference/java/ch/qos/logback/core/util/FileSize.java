package ch.qos.logback.core.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class FileSize {
    private static final int DOUBLE_GROUP = 1;
    private static final Pattern FILE_SIZE_PATTERN = Pattern.compile("([0-9]+)\\s*(|kb|mb|gb)s?", 2);
    public static final long GB_COEFFICIENT = 1073741824;
    public static final long KB_COEFFICIENT = 1024;
    private static final String LENGTH_PART = "([0-9]+)";
    public static final long MB_COEFFICIENT = 1048576;
    private static final int UNIT_GROUP = 2;
    private static final String UNIT_PART = "(|kb|mb|gb)s?";
    final long size;

    public FileSize(long j9) {
        this.size = j9;
    }

    public static FileSize valueOf(String str) {
        long j9;
        Matcher matcher = FILE_SIZE_PATTERN.matcher(str);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("String value [" + str + "] is not in the expected format.");
        }
        String strGroup = matcher.group(1);
        String strGroup2 = matcher.group(2);
        long jLongValue = Long.valueOf(strGroup).longValue();
        if (strGroup2.equalsIgnoreCase("")) {
            j9 = 1;
        } else if (strGroup2.equalsIgnoreCase("kb")) {
            j9 = KB_COEFFICIENT;
        } else if (strGroup2.equalsIgnoreCase("mb")) {
            j9 = MB_COEFFICIENT;
        } else {
            if (!strGroup2.equalsIgnoreCase("gb")) {
                throw new IllegalStateException("Unexpected " + strGroup2);
            }
            j9 = GB_COEFFICIENT;
        }
        return new FileSize(jLongValue * j9);
    }

    public long getSize() {
        return this.size;
    }

    public String toString() {
        long j9 = this.size;
        long j10 = j9 / KB_COEFFICIENT;
        if (j10 == 0) {
            return this.size + " Bytes";
        }
        long j11 = j9 / MB_COEFFICIENT;
        if (j11 == 0) {
            return j10 + " KB";
        }
        long j12 = j9 / GB_COEFFICIENT;
        if (j12 == 0) {
            return j11 + " MB";
        }
        return j12 + " GB";
    }
}
