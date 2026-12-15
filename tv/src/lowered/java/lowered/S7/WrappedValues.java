package lowered.S7;

/** WrappedValues.java (S7.h) */
public final class WrappedValues {
    /** Ljava/lang/Object; */
    public static Object a;
    public static volatile boolean b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.S7.WrappedValues$a.$allocate();
        ((api.S7.WrappedValues$a) o0).$init();
        api.S7.WrappedValues.a = o0;
        i0 = 0;
        o0 = null;
        api.S7.WrappedValues.b = i0;
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 2;
                    if (arg1 == i0) { block = 3; continue; }
                case 1:
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 3;
                    if (arg1 == i0) { block = 7; continue; }
                case 5:
                    if (arg1 == i1) { block = 7; continue; }
                case 6:
                    i4 = i3;
                    block = 8; continue;
                case 7:
                    i4 = i1;
                case 8:
                    o4 = new api.java.lang.Object[i4];
                    o5 = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
                    i6 = 0;
                    o6 = null;
                    if (arg1 == i0) { block = 13; continue; }
                case 9:
                    if (arg1 == i1) { block = 13; continue; }
                case 10:
                    if (arg1 == i3) { block = 12; continue; }
                case 11:
                    o7 = "value";
                    ((Object[]) o4)[i6] = o7;
                    block = 14; continue;
                case 12:
                    o7 = "throwable";
                    ((Object[]) o4)[i6] = o7;
                    block = 14; continue;
                case 13:
                    ((Object[]) o4)[i6] = o5;
                case 14:
                    if (arg1 == i0) { block = 17; continue; }
                case 15:
                    if (arg1 == i1) { block = 17; continue; }
                case 16:
                    ((Object[]) o4)[i0] = o5;
                    block = 18; continue;
                case 17:
                    o5 = "escapeNull";
                    ((Object[]) o4)[i0] = o5;
                case 18:
                    if (arg1 == i0) { block = 25; continue; }
                case 19:
                    if (arg1 == i1) { block = 25; continue; }
                case 20:
                    if (arg1 == i3) { block = 24; continue; }
                case 21:
                    i3 = 4;
                    if (arg1 == i3) { block = 23; continue; }
                case 22:
                    o3 = "unescapeNull";
                    ((Object[]) o4)[i1] = o3;
                    block = 25; continue;
                case 23:
                    o3 = "unescapeExceptionOrNull";
                    ((Object[]) o4)[i1] = o3;
                    block = 25; continue;
                case 24:
                    o3 = "escapeThrowable";
                    ((Object[]) o4)[i1] = o3;
                case 25:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i0) { block = 28; continue; }
                case 26:
                    if (arg1 == i1) { block = 28; continue; }
                case 27:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 29; continue;
                case 28:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 29:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    arg1 = api.S7.WrappedValues.a;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    api.S7.WrappedValues.a(i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Throwable;)Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.S7.WrappedValues.a(i0);
                case 2:
                    o0 = api.S7.WrappedValues$b.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.S7.WrappedValues$b) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.S7.WrappedValues.a(i0);
                case 2:
                    arg1 = api.S7.WrappedValues.f(arg1);
                    arg1 = api.S7.WrappedValues.e(arg1);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.S7.WrappedValues.a(i0);
                case 2:
                    o0 = api.S7.WrappedValues.a;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.S7.WrappedValues$b ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.S7.WrappedValues$b.class);
                    arg1 = ((api.S7.WrappedValues$b) arg1).b();
                    i0 = api.S7.WrappedValues.b;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = api.S7.d.a(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.S7.WrappedValues$c.$allocate();
                    ((api.S7.WrappedValues$c) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.S7.d.b(arg1);
                    throw (Throwable) arg1;
                case 5:
                    return arg1;
            }
        }
    }
}
