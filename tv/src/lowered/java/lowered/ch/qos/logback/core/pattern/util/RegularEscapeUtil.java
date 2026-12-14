package lowered.ch.qos.logback.core.pattern.util;

/** ch.qos.logback.core.pattern.util.RegularEscapeUtil */
public final class RegularEscapeUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** basicEscape(Ljava/lang/String;)Ljava/lang/String; */
    public static Object basicEscape(Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 13; continue; }
                case 2:
                    i3 = i2 + 1;
                    i4 = ((api.java.lang.String) arg1).charAt(i2);
                    i5 = 92;
                    if (i4 != i5) { block = 11; continue; }
                case 3:
                    i2 = i2 + 2;
                    i4 = ((api.java.lang.String) arg1).charAt(i3);
                    i3 = 110;
                    if (i4 != i3) { block = 5; continue; }
                case 4:
                    i4 = 10;
                    block = 12; continue;
                case 5:
                    i3 = 114;
                    if (i4 != i3) { block = 7; continue; }
                case 6:
                    i4 = 13;
                    block = 12; continue;
                case 7:
                    i3 = 116;
                    if (i4 != i3) { block = 9; continue; }
                case 8:
                    i4 = 9;
                    block = 12; continue;
                case 9:
                    i3 = 102;
                    if (i4 != i3) { block = 12; continue; }
                case 10:
                    i4 = 12;
                    block = 12; continue;
                case 11:
                    i2 = i3;
                case 12:
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    block = 1; continue;
                case 13:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** escape(Ljava/lang/String;Ljava/lang/StringBuffer;CI)V */
    public static void escape(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).indexOf(arg3);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) arg2).append(arg3);
                    block = 12; continue;
                case 2:
                    i0 = 92;
                    if (arg3 == i0) { block = 1; continue; }
                case 3:
                    i0 = 95;
                    if (arg3 == i0) { block = 12; continue; }
                case 4:
                    i0 = 110;
                    if (arg3 == i0) { block = 11; continue; }
                case 5:
                    i0 = 114;
                    if (arg3 == i0) { block = 10; continue; }
                case 6:
                    i0 = 116;
                    if (arg3 != i0) { block = 9; continue; }
                case 7:
                    iA1 = 9;
                case 8:
                    ((api.java.lang.StringBuffer) arg2).append(iA1);
                    block = 12; continue;
                case 9:
                    arg1 = ((api.ch.qos.logback.core.pattern.util.RegularEscapeUtil) self).formatEscapeCharsForListing(arg1);
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Illegal char \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg3);
                    oA3 = " at column ";
                    ((api.java.lang.StringBuilder) o0).append(oA3);
                    ((api.java.lang.StringBuilder) o0).append(arg4);
                    oA3 = ". Only \\\\, \\_";
                    ((api.java.lang.StringBuilder) o0).append(oA3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ", \\t, \\n, \\r combinations are allowed as escape characters.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 10:
                    iA1 = 13;
                    block = 8; continue;
                case 11:
                    iA1 = 10;
                    block = 8; continue;
                case 12:
                    return;
            }
        }
    }

    /** formatEscapeCharsForListing(Ljava/lang/String;)Ljava/lang/String; */
    public static Object formatEscapeCharsForListing(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ", \\";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }
}
