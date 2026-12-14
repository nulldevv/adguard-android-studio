package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.CharSequenceToRegexMapper */
public final class CharSequenceToRegexMapper {
    /** Ljava/text/DateFormatSymbols; */
    public Object symbols;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.text.DateFormatSymbols.getInstance();
        ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbols = o0;
        return;
    }

    /** findMinMaxLengthsInSymbols([Ljava/lang/String;)[I */
    public static Object findMinMaxLengthsInSymbols(Object arg1) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0x7fffffff;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i2];
                    i4 = ((api.java.lang.String) o4).length();
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = api.java.lang.Math.min(i1, i4);
                    i3 = api.java.lang.Math.max(i3, i4);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = new int[] {i1, i3};
                    return arg1;
            }
        }
    }

    /** getRegexForAmPms()Ljava/lang/String; */
    public static Object getRegexForAmPms(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbols;
        o0 = ((api.java.text.DateFormatSymbols) o0).getAmPmStrings();
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbolArrayToRegex(o0);
        return o0;
    }

    /** getRegexForLongDaysOfTheWeek()Ljava/lang/String; */
    public static Object getRegexForLongDaysOfTheWeek(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbols;
        o0 = ((api.java.text.DateFormatSymbols) o0).getWeekdays();
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbolArrayToRegex(o0);
        return o0;
    }

    /** getRegexForLongMonths()Ljava/lang/String; */
    public static Object getRegexForLongMonths(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbols;
        o0 = ((api.java.text.DateFormatSymbols) o0).getMonths();
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbolArrayToRegex(o0);
        return o0;
    }

    /** getRegexForShortDaysOfTheWeek()Ljava/lang/String; */
    public static Object getRegexForShortDaysOfTheWeek(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbols;
        o0 = ((api.java.text.DateFormatSymbols) o0).getShortWeekdays();
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbolArrayToRegex(o0);
        return o0;
    }

    /** number(I)Ljava/lang/String; */
    public static Object number(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "\\d{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = "}";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA1;
    }

    /** symbolArrayToRegex([Ljava/lang/String;)Ljava/lang/String; */
    public static Object symbolArrayToRegex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        arg1 = api.ch.qos.logback.core.util.CharSequenceToRegexMapper.findMinMaxLengthsInSymbols(arg1);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ".{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 0;
        o1 = null;
        i1 = ((int[]) arg1)[i1];
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ",";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 1;
        iA1 = ((int[]) arg1)[i1];
        ((api.java.lang.StringBuilder) o0).append(iA1);
        arg1 = "}";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** getRegexForShortMonths()Ljava/lang/String; */
    public static Object getRegexForShortMonths(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbols;
        o0 = ((api.java.text.DateFormatSymbols) o0).getShortMonths();
        o0 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).symbolArrayToRegex(o0);
        return o0;
    }

    /** toRegex(Lch/qos/logback/core/util/CharSequenceState;)Ljava/lang/String; */
    public static Object toRegex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.util.CharSequenceState) arg1).occurrences;
                    iA1 = ((api.ch.qos.logback.core.util.CharSequenceState) arg1).c;
                    i1 = 121;
                    if (iA1 == i1) { block = 23; continue; }
                case 1:
                    i1 = 122;
                    if (iA1 == i1) { block = 22; continue; }
                case 2:
                    o1 = "";
                    i2 = 1;
                    switch (iA1) {
                        case 39: block = 19; continue;
                        case 46: block = 18; continue;
                        case 75: block = 23; continue;
                        case 77: block = 13; continue;
                        case 83: block = 23; continue;
                        case 87: block = 23; continue;
                        case 90: block = 12; continue;
                        case 92: block = 11; continue;
                        case 97: block = 10; continue;
                        case 100: block = 23; continue;
                        case 104: block = 23; continue;
                        case 107: block = 23; continue;
                        case 109: block = 23; continue;
                        case 115: block = 23; continue;
                        case 119: block = 23; continue;
                    }
                case 3:
                    switch (iA1) {
                        case 68: block = 23; continue;
                        case 69: block = 7; continue;
                        case 70: block = 23; continue;
                        case 71: block = 22; continue;
                        case 72: block = 23; continue;
                    }
                case 4:
                    if (i0 != i2) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$2(iA1);
                    arg1 = "{";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    arg1 = "}";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
                case 7:
                    iA1 = 4;
                    if (i0 < iA1) { block = 9; continue; }
                case 8:
                    arg1 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).getRegexForLongDaysOfTheWeek();
                    return arg1;
                case 9:
                    arg1 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).getRegexForShortDaysOfTheWeek();
                    return arg1;
                case 10:
                    arg1 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).getRegexForAmPms();
                    return arg1;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Forward slashes are not allowed";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = "(\\+|-)\\d{4}";
                    return arg1;
                case 13:
                    iA1 = 2;
                    if (i0 > iA1) { block = 15; continue; }
                case 14:
                    arg1 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).number(i0);
                    return arg1;
                case 15:
                    iA1 = 3;
                    if (i0 != iA1) { block = 17; continue; }
                case 16:
                    arg1 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).getRegexForShortMonths();
                    return arg1;
                case 17:
                    arg1 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).getRegexForLongMonths();
                    return arg1;
                case 18:
                    arg1 = "\\.";
                    return arg1;
                case 19:
                    if (i0 != i2) { block = 21; continue; }
                case 20:
                    return o1;
                case 21:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Too many single quotes";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 22:
                    arg1 = ".*";
                    return arg1;
                case 23:
                    arg1 = ((api.ch.qos.logback.core.util.CharSequenceToRegexMapper) self).number(i0);
                    return arg1;
            }
        }
    }
}
