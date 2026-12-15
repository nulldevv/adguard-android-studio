package lowered.P7;

/** ArrayMap.kt (P7.d) */
public final class ArrayMap$d {
    /** LP7/d$a; */
    public static Object j;
    /** [Ljava/lang/Object; */
    public Object[] e;
    public int i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P7.ArrayMap$a$d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P7.ArrayMap$a$d$a) o0).$init(o1);
        api.P7.ArrayMap$d.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 20;
        o0 = new api.java.lang.Object[i0];
        i1 = 0;
        o1 = null;
        ((api.P7.ArrayMap$d) self).$init(o0, i1);
        return;
    }

    /** <init>([Ljava/lang/Object;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.P7.ArrayMap$c) self).$init(o0);
        ((api.P7.ArrayMap$d) self).e = arg1;
        ((api.P7.ArrayMap$d) self).i = arg2;
        return;
    }

    /** c(LP7/d;)[Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.P7.ArrayMap$d) arg1).e;
        return arg1;
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ArrayMap$d) self).e;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    i0 = i0 * 2;
                    if (i0 <= arg1) { block = 3; continue; }
                case 4:
                    oA1 = ((api.P7.ArrayMap$d) self).e;
                    oA1 = api.java.util.Arrays.copyOf$2(oA1, i0);
                    o0 = "copyOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(oA1, o0);
                    ((api.P7.ArrayMap$d) self).e = oA1;
                    return;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P7.ArrayMap$d) self).i;
        return i0;
    }

    /** b(ILjava/lang/Object;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.P7.ArrayMap$d) self).d(arg1);
                    o0 = ((api.P7.ArrayMap$d) self).e;
                    o0 = ((Object[]) o0)[arg1];
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = ((api.P7.ArrayMap$d) self).a();
                    i0 = i0 + 1;
                    ((api.P7.ArrayMap$d) self).i = i0;
                case 2:
                    o0 = ((api.P7.ArrayMap$d) self).e;
                    ((Object[]) o0)[arg1] = arg2;
                    return;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.P7.ArrayMap$d) self).e;
        oA1 = api.n6.i.O(o0, arg1);
        return oA1;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P7.ArrayMap$b.$allocate();
        ((api.P7.ArrayMap$b) o0).$init(self);
        return o0;
    }
}
