package lowered.m6;

/** m6.e */
public final class e {
    /** Lm6/e$a; */
    public static Object l;
    /** Lm6/e; */
    public static Object m;
    public int e;
    public int i;
    public int j;
    public int k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m6.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m6.e$a) o0).$init(o1);
        api.m6.e.l = o0;
        o0 = api.m6.f.a();
        api.m6.e.m = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.m6.e) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(III)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.m6.e) self).e = arg1;
        ((api.m6.e) self).i = arg2;
        ((api.m6.e) self).j = arg3;
        arg1 = ((api.m6.e) self).e(arg1, arg2, arg3);
        ((api.m6.e) self).k = arg1;
        return;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.m6.e.class);
        iA1 = ((api.m6.e) self).d(arg1);
        return iA1;
    }

    /** d(Lm6/e;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = ((api.m6.e) self).k;
        iA1 = ((api.m6.e) arg1).k;
        i0 = i0 - iA1;
        return i0;
    }

    /** e(III)I */
    public static int e(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H6.h.$allocate();
                    i1 = 0;
                    o1 = null;
                    i2 = 255;
                    ((api.H6.h) o0).$init(i1, i2);
                    i0 = ((api.H6.h) o0).h(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.H6.h.$allocate();
                    ((api.H6.h) o0).$init(i1, i2);
                    i0 = ((api.H6.h) o0).h(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.H6.h.$allocate();
                    ((api.H6.h) o0).$init(i1, i2);
                    i0 = ((api.H6.h) o0).h(arg3);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = arg1 << 16;
                    arg2 = arg2 << 8;
                    arg1 = arg1 + arg2;
                    arg1 = arg1 + arg3;
                    return arg1;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Version components are out of range: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.m6.e ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.m6.e.class);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i2 = ((api.m6.e) self).k;
                    iA1 = ((api.m6.e) arg1).k;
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
        i0 = ((api.m6.e) self).k;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = ((api.m6.e) self).e;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 46;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i2 = ((api.m6.e) self).i;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = ((api.m6.e) self).j;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
