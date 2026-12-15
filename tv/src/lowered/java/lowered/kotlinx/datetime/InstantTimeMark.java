package lowered.kotlinx.datetime;

/** Clock.kt (kotlinx.datetime.InstantTimeMark) */
public final class InstantTimeMark {
    /** Lkotlinx/datetime/Clock; */
    public Object clock;
    /** Lkotlinx/datetime/Instant; */
    public Object instant;

    /** <init>(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Clock;)V */
    public static void initialize(Object self, Object instant, Object clock) throws Throwable {
        Object o0 = null;
        o0 = "instant";
        api.kotlin.jvm.internal.Intrinsics.f(instant, o0);
        o0 = "clock";
        api.kotlin.jvm.internal.Intrinsics.f(clock, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.InstantTimeMark) self).instant = instant;
        ((api.kotlinx.datetime.InstantTimeMark) self).clock = clock;
        return;
    }

    /** isSaturated(Lkotlinx/datetime/Instant;)Z */
    public static int isSaturated(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlinx.datetime.Instant.Companion;
                    o1 = ((api.kotlinx.datetime.Instant$Companion) o0).getMAX();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o1);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.Instant$Companion) o0).getMIN();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** saturatingAdd-HG0u8IE(Lkotlinx/datetime/Instant;J)Lkotlinx/datetime/Instant; */
    public static Object saturatingAdd(Object self, Object arg1, long arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlinx.datetime.InstantTimeMark) self).isSaturated(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = api.W7.Duration$b.r(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    iA2 = api.W7.Duration$b.t(arg2);
                    iA3 = api.kotlinx.datetime.InstantKt.isDistantFuture(arg1);
                    if (iA2 != iA3) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Summing infinities of different signs";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 5:
                    return arg1;
                case 6:
                    arg1 = ((api.kotlinx.datetime.Instant) arg1).plus(arg2);
                    return arg1;
            }
        }
    }

    /** saturatingDiff-3nIYWDw(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;)J */
    public static long saturatingDiff(Object self, Object instant1, Object instant2) throws Throwable {
        int i0 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(instant1, instant2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    instant1 = api.W7.Duration$b.e;
                    lA1 = ((api.W7.Duration$a) instant1).a();
                    block = 7; continue;
                case 2:
                    i0 = ((api.kotlinx.datetime.InstantTimeMark) self).isSaturated(instant1);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.kotlinx.datetime.InstantTimeMark) self).isSaturated(instant2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    lA1 = ((api.kotlinx.datetime.Instant) instant1).minus(instant2);
                    block = 7; continue;
                case 6:
                    lA1 = ((api.kotlinx.datetime.Instant) instant1).minus(instant2);
                    l0 = 9218868437227405312L;
                    lA1 = api.W7.Duration$b.v(lA1, Double.longBitsToDouble(l0));
                case 7:
                    return lA1;
            }
        }
    }

    /** compareTo(LW7/a;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.W7.TimeSource$a$a$a.a(self, arg1);
        return iA1;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.W7.TimeSource$a.class);
        iA1 = ((api.kotlinx.datetime.InstantTimeMark) self).compareTo(arg1);
        return iA1;
    }

    /** elapsedNow-UwyO8pc()J */
    public static long elapsedNow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.kotlinx.datetime.InstantTimeMark) self).clock;
        o0 = ((api.kotlinx.datetime.Clock) o0).now();
        o1 = ((api.kotlinx.datetime.InstantTimeMark) self).instant;
        l0 = ((api.kotlinx.datetime.InstantTimeMark) self).saturatingDiff(o0, o1);
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.InstantTimeMark ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.InstantTimeMark) self).clock;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.InstantTimeMark.class);
                    o1 = ((api.kotlinx.datetime.InstantTimeMark) other).clock;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.InstantTimeMark) self).instant;
                    other = ((api.kotlinx.datetime.InstantTimeMark) other).instant;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** hasNotPassedNow()Z */
    public static int hasNotPassedNow(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.W7.TimeSource$a$a$a.b(self);
        return i0;
    }

    /** hasPassedNow()Z */
    public static int hasPassedNow(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.W7.TimeSource$a$a$a.c(self);
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.InstantTimeMark) self).instant;
        i0 = ((api.kotlinx.datetime.Instant) o0).$hashCode();
        return i0;
    }

    /** minus-5sfh64U(LW7/a;)J */
    public static long minus(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(other, o0);
                    i0 = (other instanceof api.kotlinx.datetime.InstantTimeMark ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = other;
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.InstantTimeMark.class);
                    o1 = ((api.kotlinx.datetime.InstantTimeMark) o0).clock;
                    o2 = ((api.kotlinx.datetime.InstantTimeMark) self).clock;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    other = ((api.kotlinx.datetime.InstantTimeMark) self).instant;
                    o0 = ((api.kotlinx.datetime.InstantTimeMark) o0).instant;
                    l0 = ((api.kotlinx.datetime.InstantTimeMark) self).saturatingDiff(other, o0);
                    return l0;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Subtracting or comparing time marks from different time sources is not possible: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " and ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(other);
                    other = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(other);
                    throw (Throwable) o0;
            }
        }
    }

    /** minus-LRDsOJo(J)LW7/a; */
    public static Object minus2(Object self, long duration) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        o0 = api.kotlinx.datetime.InstantTimeMark.$allocate();
        o1 = ((api.kotlinx.datetime.InstantTimeMark) self).instant;
        duration = api.W7.Duration$b.z(duration);
        oA1 = ((api.kotlinx.datetime.InstantTimeMark) self).saturatingAdd(o1, duration);
        oA2 = ((api.kotlinx.datetime.InstantTimeMark) self).clock;
        ((api.kotlinx.datetime.InstantTimeMark) o0).$init(oA1, oA2);
        return o0;
    }

    /** minus-LRDsOJo(J)LW7/g; */
    public static Object minus$u002dLRDsOJo$2(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.kotlinx.datetime.InstantTimeMark) self).minus(arg1);
        return oA1;
    }

    /** minus-UwyO8pc(LW7/a;)J */
    public static long minus$u002dUwyO8pc(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.kotlinx.datetime.InstantTimeMark) self).minus2(arg1);
        return l0;
    }

    /** plus-LRDsOJo(J)LW7/a; */
    public static Object plus(Object self, long duration) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        o0 = api.kotlinx.datetime.InstantTimeMark.$allocate();
        o1 = ((api.kotlinx.datetime.InstantTimeMark) self).instant;
        oA1 = ((api.kotlinx.datetime.InstantTimeMark) self).saturatingAdd(o1, duration);
        oA2 = ((api.kotlinx.datetime.InstantTimeMark) self).clock;
        ((api.kotlinx.datetime.InstantTimeMark) o0).$init(oA1, oA2);
        return o0;
    }

    /** plus-LRDsOJo(J)LW7/g; */
    public static Object plus$u002dLRDsOJo$2(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.kotlinx.datetime.InstantTimeMark) self).plus(arg1);
        return oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "InstantTimeMark(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.InstantTimeMark) self).instant;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.InstantTimeMark) self).clock;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
