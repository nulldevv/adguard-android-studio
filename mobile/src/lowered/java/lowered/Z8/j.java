package lowered.Z8;

/** Z8.j */
public final class j {
    /** LZ8/j$a; */
    public static Object k;
    /** [LZ8/e; */
    public Object[] i;
    /** [I */
    public int[] j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z8.j$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z8.j$a) o0).$init(o1);
        api.Z8.j.k = o0;
        return;
    }

    /** <init>([LZ8/e;[I)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.f7.c) self).$init();
        ((api.Z8.j) self).i = arg1;
        ((api.Z8.j) self).j = arg2;
        return;
    }

    /** <init>([LZ8/e;[ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.Z8.j) self).$init(arg1, arg2);
        return;
    }

    /** j([LZ8/e;)LZ8/j; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z8.j.k;
        arg1 = ((api.Z8.j$a) o0).d(arg1);
        return arg1;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.Z8.j) self).i;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** b(LZ8/e;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f7.a) self).$parent$contains(arg1);
        return iA1;
    }

    /** c(I)LZ8/e; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Z8.j) self).i;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z8.e ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.Z8.e.class);
                    iA1 = ((api.Z8.j) self).b(arg1);
                    return iA1;
            }
        }
    }

    /** d()[LZ8/e; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.j) self).i;
        return o0;
    }

    /** e()[I */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.j) self).j;
        return o0;
    }

    /** g(LZ8/e;)I */
    public static int g(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f7.c) self).$parent$indexOf(arg1);
        return iA1;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Z8.j) self).c(arg1);
        return oA1;
    }

    /** h(LZ8/e;)I */
    public static int h(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f7.c) self).$parent$lastIndexOf(arg1);
        return iA1;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z8.e ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.Z8.e.class);
                    iA1 = ((api.Z8.j) self).g(arg1);
                    return iA1;
            }
        }
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z8.e ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.Z8.e.class);
                    iA1 = ((api.Z8.j) self).h(arg1);
                    return iA1;
            }
        }
    }
}
