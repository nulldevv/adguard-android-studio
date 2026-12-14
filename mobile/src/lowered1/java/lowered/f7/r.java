package lowered.f7;

/** f7.r */
public final class r {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.g7.b.class);
        arg1 = ((api.g7.b) arg1).k();
        return arg1;
    }

    /** b([Ljava/lang/Object;Z)[Ljava/lang/Object; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.lang.Object[].class;
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.java.lang.Object) arg1).$getClass();
                    arg2 = api.kotlin.jvm.internal.p.b(oA1, o0);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf(arg1, arg2, o0);
                    oA1 = "copyOf(...)";
                    api.kotlin.jvm.internal.p.f(arg1, oA1);
                case 4:
                    return arg1;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.g7.b.$allocate();
        ((api.g7.b) o0).$init();
        return o0;
    }

    /** d(I)Ljava/util/List; */
    public static Object d(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.g7.b.$allocate();
        ((api.g7.b) o0).$init(arg1);
        return o0;
    }

    /** e(Ljava/lang/Object;)Ljava/util/List; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.util.Collections.singletonList(arg1);
        o0 = "singletonList(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** f(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.f7.A.a1(arg1);
        api.java.util.Collections.shuffle(arg1);
        return arg1;
    }

    /** g(I[Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object g(int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "array";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((Object[]) arg2)[arg1] = o0;
                case 2:
                    return arg2;
            }
        }
    }
}
