package lowered.z7;

/** PrimitiveRanges.kt (z7.c) */
public final class PrimitiveRanges$c {
    /** Lz7/c$a; */
    public static Object l;
    /** Lz7/c; */
    public static Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.z7.PrimitiveRanges$a$c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z7.PrimitiveRanges$a$c$a) o0).$init(o1);
        api.z7.PrimitiveRanges$c.l = o0;
        o0 = api.z7.PrimitiveRanges$c.$allocate();
        i1 = 1;
        i2 = 0;
        o2 = null;
        ((api.z7.PrimitiveRanges$c) o0).$init(i1, i2);
        api.z7.PrimitiveRanges$c.m = o0;
        return;
    }

    /** <init>(CC)V */
    public static void initialize(Object self, int start, int endInclusive) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.z7.Progressions$a) self).$init(start, endInclusive, i0);
        return;
    }

    /** contains(Ljava/lang/Comparable;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
        iA1 = ((api.java.lang.Character) arg1).charValue();
        iA1 = ((api.z7.PrimitiveRanges$c) self).e(iA1);
        return iA1;
    }

    /** e(C)Z */
    public static int e(Object self, int value) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z7.Progressions$a) self).b();
                    i0 = api.kotlin.jvm.internal.Intrinsics.i(i0, value);
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.z7.Progressions$a) self).c();
                    value = api.kotlin.jvm.internal.Intrinsics.i(value, i0);
                    if (value > 0) { block = 3; continue; }
                case 2:
                    value = 1;
                    block = 4; continue;
                case 3:
                    value = 0;
                    oA1 = null;
                case 4:
                    return value;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.z7.PrimitiveRanges$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.z7.PrimitiveRanges$c) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = other;
                    o0 = bridge.Runtime.cast(o0, api.z7.PrimitiveRanges$c.class);
                    i0 = ((api.z7.PrimitiveRanges$c) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.z7.Progressions$a) self).b();
                    other = bridge.Runtime.cast(other, api.z7.PrimitiveRanges$c.class);
                    i1 = ((api.z7.Progressions$a) other).b();
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    i0 = ((api.z7.Progressions$a) self).c();
                    iA1 = ((api.z7.Progressions$a) other).c();
                    if (i0 != iA1) { block = 6; continue; }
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

    /** g()Ljava/lang/Character; */
    public static Object getEndInclusive2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.z7.Progressions$a) self).c();
        o0 = api.java.lang.Character.valueOf(i0);
        return o0;
    }

    /** getEndInclusive()Ljava/lang/Comparable; */
    public static Object getEndInclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z7.PrimitiveRanges$c) self).getEndInclusive();
        return o0;
    }

    /** getStart()Ljava/lang/Comparable; */
    public static Object getStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z7.PrimitiveRanges$c) self).getStart();
        return o0;
    }

    /** h()Ljava/lang/Character; */
    public static Object getStart2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.z7.Progressions$a) self).b();
        o0 = api.java.lang.Character.valueOf(i0);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z7.PrimitiveRanges$c) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.z7.Progressions$a) self).b();
                    i0 = i0 * 31;
                    i1 = ((api.z7.Progressions$a) self).c();
                    i0 = i0 + i1;
                case 3:
                    return i0;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z7.Progressions$a) self).b();
                    i1 = ((api.z7.Progressions$a) self).c();
                    i0 = api.kotlin.jvm.internal.Intrinsics.i(i0, i1);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = ((api.z7.Progressions$a) self).b();
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = "..";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.z7.Progressions$a) self).c();
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
