package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.DatePatternToRegexUtil */
public final class DatePatternToRegexUtil {
    public String datePattern;
    public int datePatternLength;
    /** Lch/qos/logback/core/util/CharSequenceToRegexMapper; */
    public Object regexMapper;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.ch.qos.logback.core.util.CharSequenceToRegexMapper.$allocate();
        ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) o0).$init();
        ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) self).regexMapper = o0;
        ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) self).datePattern = arg1;
        iA1 = ((api.java.lang.String) arg1).length();
        ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) self).datePatternLength = iA1;
        return;
    }

    /** tokenize()Ljava/util/List; */
    public static Object tokenize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) self).datePatternLength;
                    if (i2 >= i3) { block = 8; continue; }
                case 2:
                    o3 = ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) self).datePattern;
                    i3 = ((api.java.lang.String) o3).charAt(i2);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    i4 = ((api.ch.qos.logback.core.util.CharSequenceState) o1).c;
                    if (i4 == i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.ch.qos.logback.core.util.CharSequenceState) o1).incrementOccurrences();
                    block = 7; continue;
                case 6:
                    o1 = api.ch.qos.logback.core.util.CharSequenceState.$allocate();
                    ((api.ch.qos.logback.core.util.CharSequenceState) o1).$init(i3);
                    ((api.java.util.List) o0).add(o1);
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** toRegex()Ljava/lang/String; */
    public static Object toRegex(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) self).tokenize();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.util.CharSequenceState.class);
                    o3 = ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) self).regexMapper;
                    o2 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) o3).toRegex(o2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
