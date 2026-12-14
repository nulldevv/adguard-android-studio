package lowered.ch.qos.logback.core.pattern;

/** ch.qos.logback.core.pattern.FormatInfo */
public final class FormatInfo {
    public boolean leftPad;
    public boolean leftTruncate;
    public int max;
    public int min;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).min = i0;
        i0 = 0x7fffffff;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).max = i0;
        i0 = 1;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad = i0;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate = i0;
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad = i0;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate = i0;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).min = arg1;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).max = arg2;
        return;
    }

    /** <init>(IIZZ)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).min = arg1;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).max = arg2;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad = arg3;
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate = arg4;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/pattern/FormatInfo; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 17; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.pattern.FormatInfo.$allocate();
                    ((api.ch.qos.logback.core.pattern.FormatInfo) o0).$init();
                    i1 = 46;
                    i1 = ((api.java.lang.String) arg1).indexOf(i1);
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.lang.String) arg1).substring(i3, i1);
                    i1 = i1 + 1;
                    i4 = ((api.java.lang.String) arg1).length();
                    if (i1 == i4) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    o1 = arg1;
                    arg1 = o2;
                    block = 6; continue;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Formatting string [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "] should not end with \'.\'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    if (arg1 == null) { block = 11; continue; }
                case 7:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i2 <= 0) { block = 11; continue; }
                case 8:
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    if (iA0 < 0) { block = 10; continue; }
                case 9:
                    ((api.ch.qos.logback.core.pattern.FormatInfo) o0).min = iA0;
                    block = 11; continue;
                case 10:
                    iA0 = -iA0;
                    ((api.ch.qos.logback.core.pattern.FormatInfo) o0).min = iA0;
                    ((api.ch.qos.logback.core.pattern.FormatInfo) o0).leftPad = i3;
                case 11:
                    if (o1 == null) { block = 16; continue; }
                case 12:
                    iA0 = ((api.java.lang.String) o1).length();
                    if (iA0 <= 0) { block = 16; continue; }
                case 13:
                    iA0 = api.java.lang.Integer.parseInt(o1);
                    if (iA0 < 0) { block = 15; continue; }
                case 14:
                    ((api.ch.qos.logback.core.pattern.FormatInfo) o0).max = iA0;
                    block = 16; continue;
                case 15:
                    iA0 = -iA0;
                    ((api.ch.qos.logback.core.pattern.FormatInfo) o0).max = iA0;
                    ((api.ch.qos.logback.core.pattern.FormatInfo) o0).leftTruncate = i3;
                case 16:
                    return o0;
                case 17:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "Argument cannot be null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.ch.qos.logback.core.pattern.FormatInfo ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.pattern.FormatInfo.class);
                    i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).min;
                    i3 = ((api.ch.qos.logback.core.pattern.FormatInfo) arg1).min;
                    if (i1 != i3) { block = 9; continue; }
                case 5:
                    i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).max;
                    i3 = ((api.ch.qos.logback.core.pattern.FormatInfo) arg1).max;
                    if (i1 != i3) { block = 9; continue; }
                case 6:
                    i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad;
                    i3 = ((api.ch.qos.logback.core.pattern.FormatInfo) arg1).leftPad;
                    if (i1 != i3) { block = 9; continue; }
                case 7:
                    i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate;
                    iA1 = ((api.ch.qos.logback.core.pattern.FormatInfo) arg1).leftTruncate;
                    if (i1 != iA1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i2;
                case 10:
                    return i0;
            }
        }
    }

    /** getMax()I */
    public static int getMax(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).max;
        return i0;
    }

    /** getMin()I */
    public static int getMin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).min;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).min;
        i0 = i0 * 31;
        i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).max;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate;
        i0 = i0 + i1;
        return i0;
    }

    /** isLeftPad()Z */
    public static int isLeftPad(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad;
        return i0;
    }

    /** isLeftTruncate()Z */
    public static int isLeftTruncate(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate;
        return i0;
    }

    /** setLeftPad(Z)V */
    public static void setLeftPad(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad = arg1;
        return;
    }

    /** setLeftTruncate(Z)V */
    public static void setLeftTruncate(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate = arg1;
        return;
    }

    /** setMax(I)V */
    public static void setMax(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).max = arg1;
        return;
    }

    /** setMin(I)V */
    public static void setMin(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.FormatInfo) self).min = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "FormatInfo(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).min;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i2 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).max;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i2 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftPad;
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) self).leftTruncate;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
