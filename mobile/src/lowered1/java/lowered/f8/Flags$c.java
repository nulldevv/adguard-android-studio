package lowered.f8;

/** Flags.java (f8.b$c) */
public final class Flags$c {
    /** [Lk8/j$a; */
    public Object[] c;

    /** <init>(I[Lk8/j$a;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.f8.Flags$c.g(arg2);
        i1 = 0;
        o1 = null;
        ((api.f8.Flags$d) self).$init(arg1, i0, o1);
        ((api.f8.Flags$c) self).c = arg2;
        return;
    }

    /** f(I)V */
    public static void f(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        oA0 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField";
        o0 = "bitWidth";
        o1 = "enumEntries";
        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) oA0, (api.java.lang.Object) o0};
        o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
        oA0 = api.java.lang.String.format(o0, oA0);
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** g([Ljava/lang/Object;)I */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.f8.Flags$c.f(i0);
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 1;
                    i0 = i0 - i1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = 31;
                case 5:
                    if (i2 < 0) { block = 9; continue; }
                case 6:
                    i3 = i1 << i2;
                    i3 = i3 & i0;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i2 = i2 + i1;
                    return i2;
                case 8:
                    i2 = i2 + -1;
                    block = 5; continue;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Empty enum: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(I)Ljava/lang/Object; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.f8.Flags$c) self).h(arg1);
        return oA1;
    }

    /** e(Ljava/lang/Object;)I */
    public static int e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.k8.Internal$a.class);
        iA1 = ((api.f8.Flags$c) self).i(arg1);
        return iA1;
    }

    /** h(I)Lk8/j$a; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f8.Flags$d) self).b;
                    i1 = 1;
                    i0 = i1 << i0;
                    i0 = i0 - i1;
                    i1 = ((api.f8.Flags$d) self).a;
                    i0 = i0 << i1;
                    arg1 = arg1 & i0;
                    arg1 = arg1 >> i1;
                    o0 = ((api.f8.Flags$c) self).c;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.k8.Internal$a) o3).getNumber();
                    if (i4 != arg1) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** i(Lk8/j$a;)I */
    public static int i(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.k8.Internal$a) arg1).getNumber();
        i0 = ((api.f8.Flags$d) self).a;
        iA1 = iA1 << i0;
        return iA1;
    }
}
