package lowered.kotlinx.datetime;

/** LocalTime.kt (kotlinx.datetime.LocalTime) */
public final class LocalTime {
    /** Lkotlinx/datetime/LocalTime$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/LocalTime; */
    public static Object MAX;
    /** Lkotlinx/datetime/LocalTime; */
    public static Object MIN;
    /** Ljava/time/LocalTime; */
    public Object value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.LocalTime$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.LocalTime$Companion) o0).$init(o1);
        api.kotlinx.datetime.LocalTime.Companion = o0;
        o0 = api.kotlinx.datetime.LocalTime.$allocate();
        o1 = api.java.time.LocalTime.MIN;
        o2 = "MIN";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.kotlinx.datetime.LocalTime) o0).$init(o1);
        api.kotlinx.datetime.LocalTime.MIN = o0;
        o0 = api.kotlinx.datetime.LocalTime.$allocate();
        o1 = api.java.time.LocalTime.MAX;
        o2 = "MAX";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.kotlinx.datetime.LocalTime) o0).$init(o1);
        api.kotlinx.datetime.LocalTime.MAX = o0;
        return;
    }

    /** <init>(IIII)V */
    public static void initialize(Object self, int hour, int minute, int second, int nanosecond) throws Throwable {
        Object oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA1 = api.java.time.LocalTime.of(hour, minute, second, nanosecond);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    ((api.kotlinx.datetime.LocalTime) self).$init(oA1);
                    return;
                case 2:
                    oA1 = caughtError;
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA2).$init$2(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** <init>(IIIIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    ((api.kotlinx.datetime.LocalTime) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** <init>(Ljava/time/LocalTime;)V */
    public static void initialize$3(Object self, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.LocalTime) self).value = value;
        return;
    }

    /** access$getMAX$cp()Lkotlinx/datetime/LocalTime; */
    public static Object access$getMAX$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalTime.MAX;
        return o0;
    }

    /** access$getMIN$cp()Lkotlinx/datetime/LocalTime; */
    public static Object access$getMIN$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalTime.MIN;
        return o0;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.LocalTime.class);
        iA1 = ((api.kotlinx.datetime.LocalTime) self).compareTo(arg1);
        return iA1;
    }

    /** compareTo(Lkotlinx/datetime/LocalTime;)I */
    public static int compareTo2(Object self, Object other) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(other, o0);
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        other = ((api.kotlinx.datetime.LocalTime) other).value;
        iA1 = ((api.java.time.LocalTime) o0).compareTo(other);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == other) { block = 5; continue; }
                case 1:
                    i0 = (other instanceof api.kotlinx.datetime.LocalTime ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.LocalTime) self).value;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.LocalTime.class);
                    other = ((api.kotlinx.datetime.LocalTime) other).value;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** getHour()I */
    public static int getHour(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        i0 = ((api.java.time.LocalTime) o0).getHour();
        return i0;
    }

    /** getMinute()I */
    public static int getMinute(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        i0 = ((api.java.time.LocalTime) o0).getMinute();
        return i0;
    }

    /** getNanosecond()I */
    public static int getNanosecond(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        i0 = ((api.java.time.LocalTime) o0).getNano();
        return i0;
    }

    /** getSecond()I */
    public static int getSecond(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        i0 = ((api.java.time.LocalTime) o0).getSecond();
        return i0;
    }

    /** getValue$kotlinx_datetime()Ljava/time/LocalTime; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        i0 = ((api.java.time.LocalTime) o0).$hashCode();
        return i0;
    }

    /** toMillisecondOfDay()I */
    public static int toMillisecondOfDay(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        l0 = ((api.java.time.LocalTime) o0).toNanoOfDay();
        i2 = 0xf4240;
        l2 = (long) i2;
        l0 = l0 / l2;
        i0 = (int) l0;
        return i0;
    }

    /** toNanosecondOfDay()J */
    public static long toNanosecondOfDay(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        l0 = ((api.java.time.LocalTime) o0).toNanoOfDay();
        return l0;
    }

    /** toSecondOfDay()I */
    public static int toSecondOfDay(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        i0 = ((api.java.time.LocalTime) o0).toSecondOfDay();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.LocalTime) self).value;
        o0 = ((api.java.time.LocalTime) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }
}
