package lowered.s5;

/** s5.a */
public final class a {
    /** Ls5/a; */
    public static Object h;
    /** Ls5/a; */
    public static Object i;
    /** Ls5/a; */
    public static Object j;
    /** Ls5/a; */
    public static Object k;
    /** Ls5/a; */
    public static Object l;
    /** Ls5/a; */
    public static Object m;
    /** Ls5/a; */
    public static Object n;
    /** Ls5/a; */
    public static Object o;
    /** [I */
    public int[] a;
    /** [I */
    public int[] b;
    /** Ls5/b; */
    public Object c;
    /** Ls5/b; */
    public Object d;
    public int e;
    public int f;
    public int g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.s5.a.$allocate();
        i1 = 4201;
        i2 = 4096;
        i3 = 1;
        ((api.s5.a) o0).$init(i1, i2, i3);
        api.s5.a.h = o0;
        o0 = api.s5.a.$allocate();
        i1 = 1033;
        i2 = 1024;
        ((api.s5.a) o0).$init(i1, i2, i3);
        api.s5.a.i = o0;
        o0 = api.s5.a.$allocate();
        i1 = 67;
        i2 = 64;
        ((api.s5.a) o0).$init(i1, i2, i3);
        api.s5.a.j = o0;
        o1 = api.s5.a.$allocate();
        i2 = 19;
        i4 = 16;
        ((api.s5.a) o1).$init(i2, i4, i3);
        api.s5.a.k = o1;
        o1 = api.s5.a.$allocate();
        i2 = 0;
        o2 = null;
        i4 = 285;
        i5 = 256;
        ((api.s5.a) o1).$init(i4, i5, i2);
        api.s5.a.l = o1;
        o1 = api.s5.a.$allocate();
        i2 = 301;
        ((api.s5.a) o1).$init(i2, i5, i3);
        api.s5.a.m = o1;
        api.s5.a.n = o1;
        api.s5.a.o = o0;
        return;
    }

    /** <init>(III)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.s5.a) self).f = arg1;
                    ((api.s5.a) self).e = arg2;
                    ((api.s5.a) self).g = arg3;
                    oA3 = new int[arg2];
                    ((api.s5.a) self).a = oA3;
                    oA3 = new int[arg2];
                    ((api.s5.a) self).b = oA3;
                    arg3 = 1;
                    i0 = 0;
                    o0 = null;
                    i2 = arg3;
                    i1 = i0;
                case 1:
                    if (i1 >= arg2) { block = 5; continue; }
                case 2:
                    o3 = ((api.s5.a) self).a;
                    ((int[]) o3)[i1] = i2;
                    i2 = i2 * 2;
                    if (i2 < arg2) { block = 4; continue; }
                case 3:
                    i2 = i2 ^ arg1;
                    i3 = arg2 + -1;
                    i2 = i2 & i3;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = i0;
                case 6:
                    i1 = arg2 + -1;
                    if (arg1 >= i1) { block = 8; continue; }
                case 7:
                    o1 = ((api.s5.a) self).b;
                    o2 = ((api.s5.a) self).a;
                    i2 = ((int[]) o2)[arg1];
                    ((int[]) o1)[i2] = arg1;
                    arg1 = arg1 + 1;
                    block = 6; continue;
                case 8:
                    oA1 = api.s5.b.$allocate();
                    oA2 = new int[] {i0};
                    ((api.s5.b) oA1).$init(self, oA2);
                    ((api.s5.a) self).c = oA1;
                    oA1 = api.s5.b.$allocate();
                    oA2 = new int[] {arg3};
                    ((api.s5.b) oA1).$init(self, oA2);
                    ((api.s5.a) self).d = oA1;
                    return;
            }
        }
    }

    /** a(II)I */
    public static int a(int arg1, int arg2) throws Throwable {
        arg1 = arg1 ^ arg2;
        return arg1;
    }

    /** b(II)Ls5/b; */
    public static Object b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.s5.a) self).c;
                    return oA1;
                case 3:
                    arg1 = arg1 + 1;
                    oA1 = new int[arg1];
                    i0 = 0;
                    o0 = null;
                    ((int[]) oA1)[i0] = arg2;
                    oA2 = api.s5.b.$allocate();
                    ((api.s5.b) oA2).$init(self, oA1);
                    return oA2;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** c(I)I */
    public static int c(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.s5.a) self).a;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s5.a) self).g;
        return i0;
    }

    /** e()Ls5/b; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s5.a) self).c;
        return o0;
    }

    /** f(I)I */
    public static int f(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.s5.a) self).a;
                    i1 = ((api.s5.a) self).e;
                    o2 = ((api.s5.a) self).b;
                    arg1 = ((int[]) o2)[arg1];
                    i1 = i1 - arg1;
                    i1 = i1 + -1;
                    arg1 = ((int[]) o0)[i1];
                    return arg1;
                case 2:
                    oA1 = api.java.lang.ArithmeticException.$allocate();
                    ((api.java.lang.ArithmeticException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** g(I)I */
    public static int g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.s5.a) self).b;
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** h(II)I */
    public static int h(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.s5.a) self).a;
                    o1 = ((api.s5.a) self).b;
                    arg1 = ((int[]) o1)[arg1];
                    arg2 = ((int[]) o1)[arg2];
                    arg1 = arg1 + arg2;
                    arg2 = ((api.s5.a) self).e;
                    arg2 = arg2 + -1;
                    arg1 = arg1 % arg2;
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "GF(0x";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.s5.a) self).f;
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 44;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = ((api.s5.a) self).e;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
