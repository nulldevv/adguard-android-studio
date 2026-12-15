package lowered.S7;

/** JavaDescriptorVisibilities.java (S7.s) */
public final class JavaDescriptorVisibilities {
    /** LJ7/u; */
    public static Object a;
    /** LJ7/u; */
    public static Object b;
    /** LJ7/u; */
    public static Object c;
    /** Ljava/util/Map; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.S7.JavaDescriptorVisibilities$a.$allocate();
        o1 = api.N7.JavaVisibilities$a.c;
        ((api.S7.JavaDescriptorVisibilities$a) o0).$init(o1);
        api.S7.JavaDescriptorVisibilities.a = o0;
        o1 = api.S7.JavaDescriptorVisibilities$b.$allocate();
        o2 = api.N7.JavaVisibilities$c.c;
        ((api.S7.JavaDescriptorVisibilities$b) o1).$init(o2);
        api.S7.JavaDescriptorVisibilities.b = o1;
        o2 = api.S7.JavaDescriptorVisibilities$c.$allocate();
        o3 = api.N7.JavaVisibilities$b.c;
        ((api.S7.JavaDescriptorVisibilities$c) o2).$init(o3);
        api.S7.JavaDescriptorVisibilities.c = o2;
        o3 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o3).$init();
        api.S7.JavaDescriptorVisibilities.d = o3;
        api.S7.JavaDescriptorVisibilities.f(o0);
        api.S7.JavaDescriptorVisibilities.f(o1);
        api.S7.JavaDescriptorVisibilities.f(o2);
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i1 = 5;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 3;
                    i4 = 2;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i5 = i3;
                    block = 8; continue;
                case 7:
                    i5 = i4;
                case 8:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                    i7 = 0;
                    o7 = null;
                    switch (arg1) {
                        case 1: block = 14; continue;
                        case 2: block = 13; continue;
                        case 3: block = 12; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 10; continue;
                    }
                case 9:
                    o8 = "what";
                    ((Object[]) o5)[i7] = o8;
                    block = 15; continue;
                case 10:
                    ((Object[]) o5)[i7] = o6;
                    block = 15; continue;
                case 11:
                    o8 = "visibility";
                    ((Object[]) o5)[i7] = o8;
                    block = 15; continue;
                case 12:
                    o8 = "second";
                    ((Object[]) o5)[i7] = o8;
                    block = 15; continue;
                case 13:
                    o8 = "first";
                    ((Object[]) o5)[i7] = o8;
                    block = 15; continue;
                case 14:
                    o8 = "from";
                    ((Object[]) o5)[i7] = o8;
                case 15:
                    o7 = "toDescriptorVisibility";
                    i8 = 1;
                    if (arg1 == i1) { block = 18; continue; }
                case 16:
                    if (arg1 == i0) { block = 18; continue; }
                case 17:
                    ((Object[]) o5)[i8] = o6;
                    block = 19; continue;
                case 18:
                    ((Object[]) o5)[i8] = o7;
                case 19:
                    if (arg1 == i4) { block = 26; continue; }
                case 20:
                    if (arg1 == i3) { block = 26; continue; }
                case 21:
                    i3 = 4;
                    if (arg1 == i3) { block = 25; continue; }
                case 22:
                    if (arg1 == i1) { block = 27; continue; }
                case 23:
                    if (arg1 == i0) { block = 27; continue; }
                case 24:
                    o3 = "isVisibleForProtectedAndPackage";
                    ((Object[]) o5)[i4] = o3;
                    block = 27; continue;
                case 25:
                    ((Object[]) o5)[i4] = o7;
                    block = 27; continue;
                case 26:
                    o3 = "areInSamePackage";
                    ((Object[]) o5)[i4] = o3;
                case 27:
                    o2 = api.java.lang.String.format(o2, o5);
                    if (arg1 == i1) { block = 30; continue; }
                case 28:
                    if (arg1 == i0) { block = 30; continue; }
                case 29:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 31; continue;
                case 30:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 31:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(LJ7/m;LJ7/m;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.S7.JavaDescriptorVisibilities.d(arg1, arg2);
        return iA0;
    }

    /** c(Lu8/g;LJ7/q;LJ7/m;)Z */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.S7.JavaDescriptorVisibilities.e(arg1, arg2, arg3);
        return iA0;
    }

    /** d(LJ7/m;LJ7/m;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.S7.JavaDescriptorVisibilities.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    api.S7.JavaDescriptorVisibilities.a(i0);
                case 4:
                    o0 = api.J7.PackageFragmentDescriptor.class;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.m8.DescriptorUtils.r(arg1, o0, i1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.PackageFragmentDescriptor.class);
                    arg2 = api.m8.DescriptorUtils.r(arg2, o0, i1);
                    arg2 = bridge.Runtime.cast(arg2, api.J7.PackageFragmentDescriptor.class);
                    if (arg2 == null) { block = 8; continue; }
                case 5:
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.J7.PackageFragmentDescriptor) arg1).d();
                    arg2 = ((api.J7.PackageFragmentDescriptor) arg2).d();
                    iA0 = ((api.i8.FqName) arg1).$equals(arg2);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    return i1;
            }
        }
    }

    /** e(Lu8/g;LJ7/q;LJ7/m;)Z */
    public static int e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    api.S7.JavaDescriptorVisibilities.a(i0);
                case 2:
                    i1 = 1;
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    api.S7.JavaDescriptorVisibilities.a(i1);
                case 4:
                    o2 = api.m8.DescriptorUtils.M(arg2);
                    i2 = api.S7.JavaDescriptorVisibilities.d(o2, arg3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o1 = api.J7.DescriptorVisibilities.c;
                    iA0 = ((api.J7.DescriptorVisibility$u) o1).e(arg1, arg2, arg3, i0);
                    return iA0;
            }
        }
    }

    /** f(LJ7/u;)V */
    public static void f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.S7.JavaDescriptorVisibilities.d;
        o1 = ((api.J7.DescriptorVisibility$u) arg1).b();
        ((api.java.util.Map) o0).put(o1, arg1);
        return;
    }

    /** g(LJ7/o0;)LJ7/u; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.S7.JavaDescriptorVisibilities.a(i0);
                case 2:
                    o0 = api.S7.JavaDescriptorVisibilities.d;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.J7.DescriptorVisibility$u.class);
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    arg1 = api.J7.DescriptorVisibilities.j(arg1);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    i0 = 5;
                    api.S7.JavaDescriptorVisibilities.a(i0);
                case 5:
                    return arg1;
                case 6:
                    return o0;
            }
        }
    }
}
