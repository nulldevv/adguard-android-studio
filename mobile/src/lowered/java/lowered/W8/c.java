package lowered.W8;

/** W8.c */
public final class c {
    /** LW8/c; */
    public static Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.W8.c.$allocate();
        ((api.W8.c) o0).$init();
        api.W8.c.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        i1 = api.W8.l.c;
        i2 = api.W8.l.d;
        l3 = api.W8.l.e;
        o5 = api.W8.l.a;
        o0 = self;
        ((api.W8.f) o0).$init(i1, i2, l3, o5);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Dispatchers.Default cannot be closed";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** limitedParallelism(I)LP8/D; */
    public static Object limitedParallelism(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.U8.n.a(arg1);
                    i0 = api.W8.l.c;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    oA1 = ((api.P8.D) self).$parent$limitedParallelism(arg1);
                    return oA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Dispatchers.Default";
        return o0;
    }
}
