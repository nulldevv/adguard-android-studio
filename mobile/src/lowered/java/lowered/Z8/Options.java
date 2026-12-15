package lowered.Z8;

/** Options.kt (Z8.j) */
public final class Options {
    /** LZ8/j$a; */
    public static Object k;
    /** [LZ8/e; */
    public Object[] byteStrings;
    /** [I */
    public int[] trie;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z8.Options$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z8.Options$a) o0).$init(o1);
        api.Z8.Options.k = o0;
        return;
    }

    /** <init>([LZ8/e;[I)V */
    public static void initialize(Object self, Object byteStrings, Object trie) throws Throwable {
        ((api.f7.AbstractList) self).$init();
        ((api.Z8.Options) self).byteStrings = byteStrings;
        ((api.Z8.Options) self).trie = trie;
        return;
    }

    /** <init>([LZ8/e;[ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.Z8.Options) self).$init(arg1, arg2);
        return;
    }

    /** j([LZ8/e;)LZ8/j; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z8.Options.k;
        arg1 = ((api.Z8.Options$a) o0).d(arg1);
        return arg1;
    }

    /** a()I */
    public static int getSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.Z8.Options) self).byteStrings;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** b(LZ8/e;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f7.AbstractCollection) self).contains2(arg1);
        return iA1;
    }

    /** c(I)LZ8/e; */
    public static Object c(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Z8.Options) self).byteStrings;
        oA1 = ((Object[]) o0)[index];
        return oA1;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z8.ByteString ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.Z8.ByteString.class);
                    iA1 = ((api.Z8.Options) self).b(arg1);
                    return iA1;
            }
        }
    }

    /** d()[LZ8/e; */
    public static Object getByteStrings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.Options) self).byteStrings;
        return o0;
    }

    /** e()[I */
    public static Object getTrie(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.Options) self).trie;
        return o0;
    }

    /** g(LZ8/e;)I */
    public static int g(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f7.AbstractList) self).indexOf(arg1);
        return iA1;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Z8.Options) self).c(arg1);
        return oA1;
    }

    /** h(LZ8/e;)I */
    public static int h(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f7.AbstractList) self).lastIndexOf(arg1);
        return iA1;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z8.ByteString ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.Z8.ByteString.class);
                    iA1 = ((api.Z8.Options) self).g(arg1);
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
                    i0 = (arg1 instanceof api.Z8.ByteString ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.Z8.ByteString.class);
                    iA1 = ((api.Z8.Options) self).h(arg1);
                    return iA1;
            }
        }
    }
}
