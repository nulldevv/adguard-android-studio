package lowered.kotlinx.datetime;

/** kotlinx.datetime.Instant */
public final class Instant {
    /** Lkotlinx/datetime/Instant$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/Instant; */
    public static Object DISTANT_FUTURE;
    /** Lkotlinx/datetime/Instant; */
    public static Object DISTANT_PAST;
    /** Lkotlinx/datetime/Instant; */
    public static Object MAX;
    /** Lkotlinx/datetime/Instant; */
    public static Object MIN;
    /** Ljava/time/Instant; */
    public Object value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        o0 = api.kotlinx.datetime.Instant$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.Instant$Companion) o0).$init(o1);
        api.kotlinx.datetime.Instant.Companion = o0;
        o0 = api.kotlinx.datetime.Instant.$allocate();
        l1 = -3217862419201L;
        l3 = 999999999L;
        o1 = api.java.time.Instant.ofEpochSecond(l1, l3);
        o2 = "ofEpochSecond(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.kotlinx.datetime.Instant) o0).$init(o1);
        api.kotlinx.datetime.Instant.DISTANT_PAST = o0;
        o0 = api.kotlinx.datetime.Instant.$allocate();
        l3 = 3093527980800L;
        l5 = 0L;
        o1 = api.java.time.Instant.ofEpochSecond(l3, l5);
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.kotlinx.datetime.Instant) o0).$init(o1);
        api.kotlinx.datetime.Instant.DISTANT_FUTURE = o0;
        o0 = api.kotlinx.datetime.Instant.$allocate();
        o1 = api.java.time.Instant.MIN;
        o2 = "MIN";
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.kotlinx.datetime.Instant) o0).$init(o1);
        api.kotlinx.datetime.Instant.MIN = o0;
        o0 = api.kotlinx.datetime.Instant.$allocate();
        o1 = api.java.time.Instant.MAX;
        o2 = "MAX";
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.kotlinx.datetime.Instant) o0).$init(o1);
        api.kotlinx.datetime.Instant.MAX = o0;
        return;
    }

    /** <init>(Ljava/time/Instant;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.Instant) self).value = arg1;
        return;
    }

    /** access$getDISTANT_FUTURE$cp()Lkotlinx/datetime/Instant; */
    public static Object access$getDISTANT_FUTURE$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.DISTANT_FUTURE;
        return o0;
    }

    /** access$getDISTANT_PAST$cp()Lkotlinx/datetime/Instant; */
    public static Object access$getDISTANT_PAST$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.DISTANT_PAST;
        return o0;
    }

    /** access$getMAX$cp()Lkotlinx/datetime/Instant; */
    public static Object access$getMAX$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.MAX;
        return o0;
    }

    /** access$getMIN$cp()Lkotlinx/datetime/Instant; */
    public static Object access$getMIN$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.MIN;
        return o0;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.Instant.class);
        iA1 = ((api.kotlinx.datetime.Instant) self).compareTo(arg1);
        return iA1;
    }

    /** compareTo(Lkotlinx/datetime/Instant;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlinx.datetime.Instant) self).value;
        arg1 = ((api.kotlinx.datetime.Instant) arg1).value;
        iA1 = ((api.java.time.Instant) o0).compareTo(arg1);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == arg1) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.kotlinx.datetime.Instant ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.Instant) self).value;
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.Instant.class);
                    arg1 = ((api.kotlinx.datetime.Instant) arg1).value;
                    iA1 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** getEpochSeconds()J */
    public static long getEpochSeconds(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.kotlinx.datetime.Instant) self).value;
        l0 = ((api.java.time.Instant) o0).getEpochSecond();
        return l0;
    }

    /** getNanosecondsOfSecond()I */
    public static int getNanosecondsOfSecond(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.Instant) self).value;
        i0 = ((api.java.time.Instant) o0).getNano();
        return i0;
    }

    /** getValue$kotlinx_datetime()Ljava/time/Instant; */
    public static Object getValue$kotlinx_datetime(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.Instant) self).value;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.Instant) self).value;
        i0 = ((api.java.time.Instant) o0).$hashCode();
        return i0;
    }

    /** minus-5sfh64U(Lkotlinx/datetime/Instant;)J */
    public static long minus$u002d5sfh64U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = "other";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.W7.b.e;
        o0 = ((api.kotlinx.datetime.Instant) self).value;
        l0 = ((api.java.time.Instant) o0).getEpochSecond();
        o2 = ((api.kotlinx.datetime.Instant) arg1).value;
        l2 = ((api.java.time.Instant) o2).getEpochSecond();
        l0 = l0 - l2;
        o2 = api.W7.e.SECONDS;
        l0 = api.W7.d.q(l0, o2);
        o2 = ((api.kotlinx.datetime.Instant) self).value;
        i2 = ((api.java.time.Instant) o2).getNano();
        arg1 = ((api.kotlinx.datetime.Instant) arg1).value;
        iA1 = ((api.java.time.Instant) arg1).getNano();
        i2 = i2 - iA1;
        arg1 = api.W7.e.NANOSECONDS;
        l2 = api.W7.d.p(i2, arg1);
        l0 = api.W7.b.u(l0, l2);
        return l0;
    }

    /** minus-LRDsOJo(J)Lkotlinx/datetime/Instant; */
    public static Object minus$u002dLRDsOJo(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        arg1 = api.W7.b.z(arg1);
        oA1 = ((api.kotlinx.datetime.Instant) self).plus$u002dLRDsOJo(arg1);
        return oA1;
    }

    /** plus-LRDsOJo(J)Lkotlinx/datetime/Instant; */
    public static Object plus$u002dLRDsOJo(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.W7.b.k(arg1);
                    i2 = api.W7.b.l(arg1);
                case 1:
                    try {
                        o3 = api.kotlinx.datetime.Instant.$allocate();
                        o4 = ((api.kotlinx.datetime.Instant) self).value;
                        o0 = ((api.java.time.Instant) o4).plusSeconds(l0);
                        l1 = (long) i2;
                        o0 = ((api.java.time.Instant) o0).plusNanos(l1);
                        o1 = "plusNanos(...)";
                        api.kotlin.jvm.internal.p.e(o0, o1);
                        ((api.kotlinx.datetime.Instant) o3).$init(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = caughtError;
                    i1 = (o0 instanceof api.java.lang.ArithmeticException ? 1 : 0);
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    i1 = (o0 instanceof api.java.time.DateTimeException ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    throw (Throwable) o0;
                case 7:
                    iA1 = api.W7.b.t(arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    oA1 = api.kotlinx.datetime.Instant.MAX;
                case 9:
                    o3 = oA1;
                    block = 11; continue;
                case 10:
                    oA1 = api.kotlinx.datetime.Instant.MIN;
                    block = 9; continue;
                case 11:
                    return o3;
            }
        }
    }

    /** toEpochMilliseconds()J */
    public static long toEpochMilliseconds(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.kotlinx.datetime.Instant) self).value;
                        l0 = ((api.java.time.Instant) o0).toEpochMilli();
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = ((api.kotlinx.datetime.Instant) self).value;
                    o1 = api.java.time.Instant.EPOCH;
                    i0 = ((api.java.time.Instant) o0).isAfter(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    l0 = 9223372036854775807L;
                    block = 5; continue;
                case 4:
                    l0 = -9223372036854775808L;
                case 5:
                    return l0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.Instant) self).value;
        o0 = ((api.java.time.Instant) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }
}
