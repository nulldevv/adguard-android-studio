package lowered.m6;

/** KotlinVersion.kt (m6.e) */
public final class KotlinVersion$e {
    /** Lm6/e$a; */
    public static Object l;
    /** Lm6/e; */
    public static Object m;
    public int major;
    public int minor;
    public int patch;
    public int version;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m6.KotlinVersion$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m6.KotlinVersion$a) o0).$init(o1);
        api.m6.KotlinVersion$e.l = o0;
        o0 = api.m6.KotlinVersion$f.a();
        api.m6.KotlinVersion$e.m = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int major, int minor) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.m6.KotlinVersion$e) self).$init(major, minor, i0);
        return;
    }

    /** <init>(III)V */
    public static void initialize$2(Object self, int major, int minor, int patch) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.m6.KotlinVersion$e) self).major = major;
        ((api.m6.KotlinVersion$e) self).minor = minor;
        ((api.m6.KotlinVersion$e) self).patch = patch;
        major = ((api.m6.KotlinVersion$e) self).e(major, minor, patch);
        ((api.m6.KotlinVersion$e) self).version = major;
        return;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.m6.KotlinVersion$e.class);
        iA1 = ((api.m6.KotlinVersion$e) self).d(arg1);
        return iA1;
    }

    /** d(Lm6/e;)I */
    public static int d(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(other, o0);
        i0 = ((api.m6.KotlinVersion$e) self).version;
        iA1 = ((api.m6.KotlinVersion$e) other).version;
        i0 = i0 - iA1;
        return i0;
    }

    /** e(III)I */
    public static int e(Object self, int major, int minor, int patch) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    i1 = 0;
                    o1 = null;
                    i2 = 255;
                    ((api.H6.PrimitiveRanges$h) o0).$init(i1, i2);
                    i0 = ((api.H6.PrimitiveRanges$h) o0).h(major);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    ((api.H6.PrimitiveRanges$h) o0).$init(i1, i2);
                    i0 = ((api.H6.PrimitiveRanges$h) o0).h(minor);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    ((api.H6.PrimitiveRanges$h) o0).$init(i1, i2);
                    i0 = ((api.H6.PrimitiveRanges$h) o0).h(patch);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    major = major << 16;
                    minor = minor << 8;
                    major = major + minor;
                    major = major + patch;
                    return major;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Version components are out of range: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(major);
                    major = 46;
                    ((api.java.lang.StringBuilder) o0).append$2(major);
                    ((api.java.lang.StringBuilder) o0).append(minor);
                    ((api.java.lang.StringBuilder) o0).append$2(major);
                    ((api.java.lang.StringBuilder) o0).append(patch);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.m6.KotlinVersion$e ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    other = bridge.Runtime.cast(other, api.m6.KotlinVersion$e.class);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    i1 = 0;
                    o1 = null;
                    if (other != null) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i2 = ((api.m6.KotlinVersion$e) self).version;
                    iA1 = ((api.m6.KotlinVersion$e) other).version;
                    if (i2 != iA1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m6.KotlinVersion$e) self).version;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = ((api.m6.KotlinVersion$e) self).major;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 46;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i2 = ((api.m6.KotlinVersion$e) self).minor;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = ((api.m6.KotlinVersion$e) self).patch;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
