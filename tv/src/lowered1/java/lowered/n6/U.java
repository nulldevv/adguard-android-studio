package lowered.n6;

/** n6.U */
public final class U {
    /** [Ljava/lang/Object; */
    public Object[] i;
    public int j;
    public int k;
    public int l;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        oA1 = new api.java.lang.Object[arg1];
        i0 = 0;
        o0 = null;
        ((api.n6.U) self).$init(oA1, i0);
        return;
    }

    /** <init>([Ljava/lang/Object;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "buffer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.n6.c) self).$init();
                    ((api.n6.U) self).i = arg1;
                    if (arg2 < 0) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 > i0) { block = 3; continue; }
                case 2:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.n6.U) self).j = iA1;
                    ((api.n6.U) self).l = arg2;
                    return;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "ring buffer filled size: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = " cannot be larger than the buffer size: ";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ring buffer filled size should not be negative but it is ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** b(Ln6/U;)[Ljava/lang/Object; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.n6.U) arg1).i;
        return arg1;
    }

    /** c(Ln6/U;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.n6.U) arg1).j;
        return iA0;
    }

    /** d(Ln6/U;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.n6.U) arg1).k;
        return iA0;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.n6.U) self).l;
        return i0;
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.U) self).h();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.U) self).i;
                    i1 = ((api.n6.U) self).k;
                    i2 = ((api.n6.a) self).size();
                    i1 = i1 + i2;
                    i2 = api.n6.U.c(self);
                    i1 = i1 % i2;
                    ((Object[]) o0)[i1] = arg1;
                    iA1 = ((api.n6.a) self).size();
                    iA1 = iA1 + 1;
                    ((api.n6.U) self).l = iA1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "ring buffer is full";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(I)Ln6/U; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.U) self).j;
                    i1 = i0 >> 1;
                    i0 = i0 + i1;
                    i0 = i0 + 1;
                    arg1 = api.H6.l.e(i0, arg1);
                    i0 = ((api.n6.U) self).k;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.U) self).i;
                    oA1 = api.java.util.Arrays.copyOf$2(o0, arg1);
                    o0 = "copyOf(...)";
                    api.kotlin.jvm.internal.p.e(oA1, o0);
                    block = 3; continue;
                case 2:
                    oA1 = new api.java.lang.Object[arg1];
                    oA1 = ((api.n6.U) self).toArray(oA1);
                case 3:
                    o0 = api.n6.U.$allocate();
                    i1 = ((api.n6.a) self).size();
                    ((api.n6.U) o0).$init(oA1, i1);
                    return o0;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        o0 = api.n6.c.e;
        i1 = ((api.n6.a) self).size();
        ((api.n6.c$a) o0).b(arg1, i1);
        o0 = ((api.n6.U) self).i;
        i1 = ((api.n6.U) self).k;
        i1 = i1 + arg1;
        arg1 = api.n6.U.c(self);
        i1 = i1 % arg1;
        oA1 = ((Object[]) o0)[i1];
        return oA1;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.a) self).size();
                    i1 = ((api.n6.U) self).j;
                    if (i0 != i1) { block = 2; continue; }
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

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.U$a.$allocate();
        ((api.n6.U$a) o0).$init(self);
        return o0;
    }

    /** j(I)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.n6.a) self).size();
                    if (arg1 > i0) { block = 8; continue; }
                case 2:
                    if (arg1 <= 0) { block = 7; continue; }
                case 3:
                    i0 = ((api.n6.U) self).k;
                    i1 = i0 + arg1;
                    i2 = api.n6.U.c(self);
                    i1 = i1 % i2;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    o3 = ((api.n6.U) self).i;
                    i4 = ((api.n6.U) self).j;
                    api.n6.l.n(o3, o2, i0, i4);
                    o0 = ((api.n6.U) self).i;
                    i3 = 0;
                    o3 = null;
                    api.n6.l.n(o0, o2, i3, i1);
                    block = 6; continue;
                case 5:
                    o3 = ((api.n6.U) self).i;
                    api.n6.l.n(o3, o2, i0, i1);
                case 6:
                    ((api.n6.U) self).k = i1;
                    i0 = ((api.n6.a) self).size();
                    i0 = i0 - arg1;
                    ((api.n6.U) self).l = i0;
                case 7:
                    return;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "n shouldn\'t be greater than the buffer size: n = ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", size = ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    arg1 = ((api.n6.a) self).size();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "n shouldn\'t be negative but it is ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.n6.a) self).size();
        o0 = new api.java.lang.Object[i0];
        o0 = ((api.n6.U) self).toArray(o0);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "array";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.n6.a) self).size();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.n6.a) self).size();
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i0);
                    o0 = "copyOf(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                case 2:
                    i0 = ((api.n6.a) self).size();
                    i1 = ((api.n6.U) self).k;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i0) { block = 6; continue; }
                case 4:
                    i4 = ((api.n6.U) self).j;
                    if (i1 >= i4) { block = 6; continue; }
                case 5:
                    o4 = ((api.n6.U) self).i;
                    o4 = ((Object[]) o4)[i1];
                    ((Object[]) arg1)[i3] = o4;
                    i3 = i3 + 1;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 6:
                    if (i3 >= i0) { block = 8; continue; }
                case 7:
                    o1 = ((api.n6.U) self).i;
                    o1 = ((Object[]) o1)[i2];
                    ((Object[]) arg1)[i3] = o1;
                    i3 = i3 + 1;
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    arg1 = api.n6.q.g(i0, arg1);
                    return arg1;
            }
        }
    }
}
