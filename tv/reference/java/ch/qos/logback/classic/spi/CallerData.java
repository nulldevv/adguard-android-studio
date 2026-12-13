package ch.qos.logback.classic.spi;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CallerData {
    public static final String CALLER_DATA_NA = "?#?:?" + CoreConstants.LINE_SEPARATOR;
    public static final StackTraceElement[] EMPTY_CALLER_DATA_ARRAY = new StackTraceElement[0];
    public static final int LINE_NA = -1;
    private static final String LOG4J_CATEGORY = "org.apache.log4j.Category";

    /* JADX INFO: renamed from: NA */
    public static final String f8635NA = "?";
    private static final String SLF4J_BOUNDARY = "org.slf4j.Logger";

    public static StackTraceElement[] extract(Throwable th, String str, int i9, List<String> list) {
        if (th == null) {
            return null;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i10 = -1;
        for (int i11 = 0; i11 < stackTrace.length; i11++) {
            if (!isInFrameworkSpace(stackTrace[i11].getClassName(), str, list)) {
                if (i10 != -1) {
                    break;
                }
            } else {
                i10 = i11 + 1;
            }
        }
        if (i10 == -1) {
            return EMPTY_CALLER_DATA_ARRAY;
        }
        int length = stackTrace.length - i10;
        if (i9 >= length) {
            i9 = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i9];
        for (int i12 = 0; i12 < i9; i12++) {
            stackTraceElementArr[i12] = stackTrace[i10 + i12];
        }
        return stackTraceElementArr;
    }

    public static boolean isInFrameworkSpace(String str, String str2, List<String> list) {
        return str.equals(str2) || str.equals(LOG4J_CATEGORY) || str.startsWith(SLF4J_BOUNDARY) || isInFrameworkSpaceList(str, list);
    }

    private static boolean isInFrameworkSpaceList(String str, List<String> list) {
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static StackTraceElement naInstance() {
        return new StackTraceElement(f8635NA, f8635NA, f8635NA, -1);
    }
}
