package lowered.kotlinx.datetime.format;

/** UtcOffsetFormat.kt (kotlinx.datetime.format.IncompleteUtcOffset) */
public final class IncompleteUtcOffset {
    /** Ljava/lang/Boolean; */
    public Object isNegative;
    /** Ljava/lang/Integer; */
    public Object minutesOfHour;
    /** Ljava/lang/Integer; */
    public Object secondsOfMinute;
    /** Ljava/lang/Integer; */
    public Object totalHoursAbs;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 15;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).$init(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V */
    public static void initialize$2(Object self, Object isNegative, Object totalHoursAbs, Object minutesOfHour, Object secondsOfMinute) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative = isNegative;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).totalHoursAbs = totalHoursAbs;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).minutesOfHour = minutesOfHour;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).secondsOfMinute = secondsOfMinute;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg3 = o0;
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    arg4 = o0;
                case 8:
                    ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** copy()Ljava/lang/Object; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).copy();
        return o0;
    }

    /** copy()Lkotlinx/datetime/format/IncompleteUtcOffset; */
    public static Object copy2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.kotlinx.datetime.format.IncompleteUtcOffset.$allocate();
        o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative();
        o2 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getTotalHoursAbs();
        o3 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getMinutesOfHour();
        o4 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getSecondsOfMinute();
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).$init(o1, o2, o3, o4);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.IncompleteUtcOffset ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative();
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.IncompleteUtcOffset.class);
                    o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) other).isNegative();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getTotalHoursAbs();
                    o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) other).getTotalHoursAbs();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getMinutesOfHour();
                    o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) other).getMinutesOfHour();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getSecondsOfMinute();
                    other = ((api.kotlinx.datetime.format.IncompleteUtcOffset) other).getSecondsOfMinute();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    other = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** getMinutesOfHour()Ljava/lang/Integer; */
    public static Object getMinutesOfHour(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).minutesOfHour;
        return o0;
    }

    /** getSecondsOfMinute()Ljava/lang/Integer; */
    public static Object getSecondsOfMinute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).secondsOfMinute;
        return o0;
    }

    /** getTotalHoursAbs()Ljava/lang/Integer; */
    public static Object getTotalHoursAbs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).totalHoursAbs;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    o2 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getTotalHoursAbs();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getMinutesOfHour();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 9; continue;
                case 8:
                    i2 = i1;
                case 9:
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getSecondsOfMinute();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 11:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isNegative()Ljava/lang/Boolean; */
    public static Object isNegative(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative;
        return o0;
    }

    /** populateFrom(Lkotlinx/datetime/UtcOffset;)V */
    public static void populateFrom(Object self, Object offset) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "offset";
                    api.kotlin.jvm.internal.Intrinsics.f(offset, o0);
                    i0 = ((api.kotlinx.datetime.UtcOffset) offset).getTotalSeconds();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).setIsNegative(o0);
                    iA1 = ((api.kotlinx.datetime.UtcOffset) offset).getTotalSeconds();
                    iA1 = api.java.lang.Math.abs(iA1);
                    i0 = iA1 / 3600;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).setTotalHoursAbs(o0);
                    i0 = iA1 / 60;
                    i0 = i0 % 60;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).setMinutesOfHour(o0);
                    iA1 = iA1 % 60;
                    offset = api.java.lang.Integer.valueOf(iA1);
                    ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).setSecondsOfMinute(offset);
                    return;
            }
        }
    }

    /** setMinutesOfHour(Ljava/lang/Integer;)V */
    public static void setMinutesOfHour(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).minutesOfHour = arg1;
        return;
    }

    /** setNegative(Ljava/lang/Boolean;)V */
    public static void setIsNegative(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative = arg1;
        return;
    }

    /** setSecondsOfMinute(Ljava/lang/Integer;)V */
    public static void setSecondsOfMinute(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).secondsOfMinute = arg1;
        return;
    }

    /** setTotalHoursAbs(Ljava/lang/Integer;)V */
    public static void setTotalHoursAbs(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).totalHoursAbs = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative();
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = "-";
                    block = 5; continue;
                case 3:
                    o1 = "+";
                    block = 5; continue;
                case 4:
                    o1 = " ";
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getTotalHoursAbs();
                    o2 = "??";
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = o2;
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = 58;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o3 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getMinutesOfHour();
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o3 = o2;
                case 9:
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getSecondsOfMinute();
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = o1;
                case 12:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** toUtcOffset()Lkotlinx/datetime/UtcOffset; */
    public static Object toUtcOffset(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).isNegative();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    o1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getTotalHoursAbs();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    i1 = i1 * i0;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o3 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getMinutesOfHour();
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    i3 = ((api.java.lang.Number) o3).intValue();
                    i3 = i3 * i0;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    o4 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) self).getSecondsOfMinute();
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Number) o4).intValue();
                    i2 = i2 * i0;
                    o2 = api.java.lang.Integer.valueOf(i2);
                case 11:
                    o0 = api.kotlinx.datetime.UtcOffsetJvmKt.UtcOffset(o1, o3, o2);
                    return o0;
            }
        }
    }
}
