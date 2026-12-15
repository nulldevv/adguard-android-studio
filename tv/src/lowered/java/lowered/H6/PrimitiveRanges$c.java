package lowered.H6;

/** PrimitiveRanges.kt (H6.c) */
public final class PrimitiveRanges$c {
    /** LH6/c$a; */
    public static Object l;
    /** LH6/c; */
    public static Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.H6.PrimitiveRanges$a$c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H6.PrimitiveRanges$a$c$a) o0).$init(o1);
        api.H6.PrimitiveRanges$c.l = o0;
        o0 = api.H6.PrimitiveRanges$c.$allocate();
        i1 = 1;
        i2 = 0;
        o2 = null;
        ((api.H6.PrimitiveRanges$c) o0).$init(i1, i2);
        api.H6.PrimitiveRanges$c.m = o0;
        return;
    }

    /** <init>(CC)V */
    public static void initialize(Object self, int start, int endInclusive) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.H6.Progressions$a) self).$init(start, endInclusive, i0);
        return;
    }

    /** e()Ljava/lang/Character; */
    public static Object getEndInclusive2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.H6.Progressions$a) self).c();
        o0 = api.java.lang.Character.valueOf(i0);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.H6.PrimitiveRanges$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.H6.PrimitiveRanges$c) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = other;
                    o0 = bridge.Runtime.cast(o0, api.H6.PrimitiveRanges$c.class);
                    i0 = ((api.H6.PrimitiveRanges$c) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.H6.Progressions$a) self).b();
                    other = bridge.Runtime.cast(other, api.H6.PrimitiveRanges$c.class);
                    i1 = ((api.H6.Progressions$a) other).b();
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    i0 = ((api.H6.Progressions$a) self).c();
                    iA1 = ((api.H6.Progressions$a) other).c();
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
    public static Object getStart2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.H6.Progressions$a) self).b();
        o0 = api.java.lang.Character.valueOf(i0);
        return o0;
    }

    /** getEndInclusive()Ljava/lang/Comparable; */
    public static Object getEndInclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H6.PrimitiveRanges$c) self).getEndInclusive();
        return o0;
    }

    /** getStart()Ljava/lang/Comparable; */
    public static Object getStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H6.PrimitiveRanges$c) self).getStart();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H6.PrimitiveRanges$c) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.H6.Progressions$a) self).b();
                    i0 = i0 * 31;
                    i1 = ((api.H6.Progressions$a) self).c();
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
                    i0 = ((api.H6.Progressions$a) self).b();
                    i1 = ((api.H6.Progressions$a) self).c();
                    i0 = api.kotlin.jvm.internal.Intrinsics.h(i0, i1);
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
        i1 = ((api.H6.Progressions$a) self).b();
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = "..";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.H6.Progressions$a) self).c();
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
