package lowered.J7;

/** DescriptorVisibilities.java (J7.t) */
public final class DescriptorVisibilities {
    /** LJ7/u; */
    public static Object a;
    /** LJ7/u; */
    public static Object b;
    /** LJ7/u; */
    public static Object c;
    /** LJ7/u; */
    public static Object d;
    /** LJ7/u; */
    public static Object e;
    /** LJ7/u; */
    public static Object f;
    /** LJ7/u; */
    public static Object g;
    /** LJ7/u; */
    public static Object h;
    /** LJ7/u; */
    public static Object i;
    /** Ljava/util/Set; */
    public static Object j;
    /** Ljava/util/Map; */
    public static Object k;
    /** LJ7/u; */
    public static Object l;
    /** Lu8/g; */
    public static Object m;
    /** Lu8/g; */
    public static Object n;
    /** Lu8/g; */
    public static Object o;
    /** LH8/l; */
    public static Object p;
    /** Ljava/util/Map; */
    public static Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J7.DescriptorVisibilities$d.$allocate();
                    o1 = api.J7.Visibilities$e.c;
                    ((api.J7.DescriptorVisibilities$d) o0).$init(o1);
                    api.J7.DescriptorVisibilities.a = o0;
                    o1 = api.J7.DescriptorVisibilities$e.$allocate();
                    o2 = api.J7.Visibilities$f.c;
                    ((api.J7.DescriptorVisibilities$e) o1).$init(o2);
                    api.J7.DescriptorVisibilities.b = o1;
                    o2 = api.J7.DescriptorVisibilities$f.$allocate();
                    o3 = api.J7.Visibilities$g.c;
                    ((api.J7.DescriptorVisibilities$f) o2).$init(o3);
                    api.J7.DescriptorVisibilities.c = o2;
                    o3 = api.J7.DescriptorVisibilities$g.$allocate();
                    o4 = api.J7.Visibilities$b.c;
                    ((api.J7.DescriptorVisibilities$g) o3).$init(o4);
                    api.J7.DescriptorVisibilities.d = o3;
                    o4 = api.J7.DescriptorVisibilities$h.$allocate();
                    o5 = api.J7.Visibilities$h.c;
                    ((api.J7.DescriptorVisibilities$h) o4).$init(o5);
                    api.J7.DescriptorVisibilities.e = o4;
                    o5 = api.J7.DescriptorVisibilities$i.$allocate();
                    o6 = api.J7.Visibilities$d.c;
                    ((api.J7.DescriptorVisibilities$i) o5).$init(o6);
                    api.J7.DescriptorVisibilities.f = o5;
                    o6 = api.J7.DescriptorVisibilities$j.$allocate();
                    o7 = api.J7.Visibilities$a.c;
                    ((api.J7.DescriptorVisibilities$j) o6).$init(o7);
                    api.J7.DescriptorVisibilities.g = o6;
                    o7 = api.J7.DescriptorVisibilities$k.$allocate();
                    o8 = api.J7.Visibilities$c.c;
                    ((api.J7.DescriptorVisibilities$k) o7).$init(o8);
                    api.J7.DescriptorVisibilities.h = o7;
                    o8 = api.J7.DescriptorVisibilities$l.$allocate();
                    o9 = api.J7.Visibilities$i.c;
                    ((api.J7.DescriptorVisibilities$l) o8).$init(o9);
                    api.J7.DescriptorVisibilities.i = o8;
                    i9 = 4;
                    o10 = new api.J7.DescriptorVisibility$u[i9];
                    i11 = 0;
                    o11 = null;
                    ((Object[]) o10)[i11] = o0;
                    i12 = 1;
                    ((Object[]) o10)[i12] = o1;
                    i13 = 2;
                    ((Object[]) o10)[i13] = o3;
                    i14 = 3;
                    ((Object[]) o10)[i14] = o5;
                    o10 = api.f7.V.i(o10);
                    o10 = api.java.util.Collections.unmodifiableSet(o10);
                    api.J7.DescriptorVisibilities.j = o10;
                    o9 = api.K8.a.e(i9);
                    o10 = api.java.lang.Integer.valueOf(i11);
                    ((api.java.util.Map) o9).put(o1, o10);
                    ((api.java.util.Map) o9).put(o0, o10);
                    o10 = api.java.lang.Integer.valueOf(i12);
                    ((api.java.util.Map) o9).put(o3, o10);
                    ((api.java.util.Map) o9).put(o2, o10);
                    o10 = api.java.lang.Integer.valueOf(i13);
                    ((api.java.util.Map) o9).put(o4, o10);
                    o9 = api.java.util.Collections.unmodifiableMap(o9);
                    api.J7.DescriptorVisibilities.k = o9;
                    api.J7.DescriptorVisibilities.l = o4;
                    o9 = api.J7.DescriptorVisibilities$a.$allocate();
                    ((api.J7.DescriptorVisibilities$a) o9).$init();
                    api.J7.DescriptorVisibilities.m = o9;
                    o9 = api.J7.DescriptorVisibilities$b.$allocate();
                    ((api.J7.DescriptorVisibilities$b) o9).$init();
                    api.J7.DescriptorVisibilities.n = o9;
                    o9 = api.J7.DescriptorVisibilities$c.$allocate();
                    ((api.J7.DescriptorVisibilities$c) o9).$init();
                    api.J7.DescriptorVisibilities.o = o9;
                    o9 = api.H8.ModuleVisibilityHelper.class;
                    o10 = ((api.java.lang.Class) o9).getClassLoader();
                    o9 = api.java.util.ServiceLoader.load(o9, o10);
                    o9 = ((api.java.util.ServiceLoader) o9).iterator();
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 2; continue; }
                case 1:
                    o9 = ((api.java.util.Iterator) o9).next();
                    o9 = bridge.Runtime.cast(o9, api.H8.ModuleVisibilityHelper.class);
                    block = 3; continue;
                case 2:
                    o9 = api.H8.ModuleVisibilityHelper$a.a;
                case 3:
                    api.J7.DescriptorVisibilities.p = o9;
                    o9 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o9).$init();
                    api.J7.DescriptorVisibilities.q = o9;
                    api.J7.DescriptorVisibilities.i(o0);
                    api.J7.DescriptorVisibilities.i(o1);
                    api.J7.DescriptorVisibilities.i(o2);
                    api.J7.DescriptorVisibilities.i(o3);
                    api.J7.DescriptorVisibilities.i(o4);
                    api.J7.DescriptorVisibilities.i(o5);
                    api.J7.DescriptorVisibilities.i(o6);
                    api.J7.DescriptorVisibilities.i(o7);
                    api.J7.DescriptorVisibilities.i(o8);
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    i2 = 3;
                    i3 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i4 = i2;
                    block = 6; continue;
                case 5:
                    i4 = i3;
                case 6:
                    o4 = new api.java.lang.Object[i4];
                    o5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (arg1 == i6) { block = 16; continue; }
                case 7:
                    if (arg1 == i2) { block = 16; continue; }
                case 8:
                    i2 = 5;
                    if (arg1 == i2) { block = 16; continue; }
                case 9:
                    i2 = 7;
                    if (arg1 == i2) { block = 16; continue; }
                case 10:
                    switch (arg1) {
                        case 9: block = 16; continue;
                        case 10: block = 15; continue;
                        case 11: block = 14; continue;
                        case 12: block = 15; continue;
                        case 13: block = 14; continue;
                        case 14: block = 13; continue;
                        case 15: block = 13; continue;
                        case 16: block = 12; continue;
                    }
                case 11:
                    o2 = "what";
                    ((Object[]) o4)[i7] = o2;
                    block = 17; continue;
                case 12:
                    ((Object[]) o4)[i7] = o5;
                    block = 17; continue;
                case 13:
                    o2 = "visibility";
                    ((Object[]) o4)[i7] = o2;
                    block = 17; continue;
                case 14:
                    o2 = "second";
                    ((Object[]) o4)[i7] = o2;
                    block = 17; continue;
                case 15:
                    o2 = "first";
                    ((Object[]) o4)[i7] = o2;
                    block = 17; continue;
                case 16:
                    o2 = "from";
                    ((Object[]) o4)[i7] = o2;
                case 17:
                    o2 = "toDescriptorVisibility";
                    if (arg1 == i0) { block = 19; continue; }
                case 18:
                    ((Object[]) o4)[i6] = o5;
                    block = 20; continue;
                case 19:
                    ((Object[]) o4)[i6] = o2;
                case 20:
                    switch (arg1) {
                        case 2: block = 29; continue;
                        case 3: block = 29; continue;
                        case 4: block = 28; continue;
                        case 5: block = 28; continue;
                        case 6: block = 27; continue;
                        case 7: block = 27; continue;
                        case 8: block = 26; continue;
                        case 9: block = 26; continue;
                        case 10: block = 25; continue;
                        case 11: block = 25; continue;
                        case 12: block = 24; continue;
                        case 13: block = 24; continue;
                        case 14: block = 23; continue;
                        case 15: block = 22; continue;
                        case 16: block = 30; continue;
                    }
                case 21:
                    o2 = "isVisible";
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 22:
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 23:
                    o2 = "isPrivate";
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 24:
                    o2 = "compare";
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 25:
                    o2 = "compareLocal";
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 26:
                    o2 = "findInvisibleMember";
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 27:
                    o2 = "inSameFile";
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 28:
                    o2 = "isVisibleWithAnyReceiver";
                    ((Object[]) o4)[i3] = o2;
                    block = 30; continue;
                case 29:
                    o2 = "isVisibleIgnoringReceiver";
                    ((Object[]) o4)[i3] = o2;
                case 30:
                    o1 = api.java.lang.String.format(o1, o4);
                    if (arg1 == i0) { block = 32; continue; }
                case 31:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 33; continue;
                case 32:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 33:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b()Lu8/g; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.J7.DescriptorVisibilities.m;
        return o0;
    }

    /** c()LH8/l; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.J7.DescriptorVisibilities.p;
        return o0;
    }

    /** d(LJ7/u;LJ7/u;)Ljava/lang/Integer; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.J7.DescriptorVisibilities.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    api.J7.DescriptorVisibilities.a(i0);
                case 4:
                    o0 = ((api.J7.DescriptorVisibility$u) arg1).a(arg2);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = ((api.J7.DescriptorVisibility$u) arg2).a(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    iA0 = -iA0;
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    return arg1;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e(Lu8/g;LJ7/q;LJ7/m;Z)LJ7/q; */
    public static Object e(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.J7.DescriptorVisibilities.a(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 9;
                    api.J7.DescriptorVisibilities.a(i0);
                case 4:
                    o0 = ((api.J7.DeclarationDescriptor) arg2).a();
                    o0 = bridge.Runtime.cast(o0, api.J7.DeclarationDescriptorWithVisibility.class);
                case 5:
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    o1 = ((api.J7.DeclarationDescriptorWithVisibility) o0).getVisibility();
                    o2 = api.J7.DescriptorVisibilities.f;
                    if (o1 == o2) { block = 10; continue; }
                case 7:
                    o1 = ((api.J7.DeclarationDescriptorWithVisibility) o0).getVisibility();
                    i1 = ((api.J7.DescriptorVisibility$u) o1).e(arg1, o0, arg3, arg4);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    o1 = api.J7.DeclarationDescriptorWithVisibility.class;
                    o0 = api.m8.DescriptorUtils.q(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.J7.DeclarationDescriptorWithVisibility.class);
                    block = 5; continue;
                case 10:
                    i0 = (arg2 instanceof api.M7.TypeAliasConstructorDescriptor$I ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.M7.TypeAliasConstructorDescriptor$I.class);
                    arg2 = ((api.M7.TypeAliasConstructorDescriptor$I) arg2).h0();
                    arg1 = api.J7.DescriptorVisibilities.e(arg1, arg2, arg3, arg4);
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    return arg1;
                case 13:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(LJ7/m;LJ7/m;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.J7.DescriptorVisibilities.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 7;
                    api.J7.DescriptorVisibilities.a(i0);
                case 4:
                    arg2 = api.m8.DescriptorUtils.j(arg2);
                    o0 = api.J7.c0.a;
                    if (arg2 == o0) { block = 6; continue; }
                case 5:
                    arg1 = api.m8.DescriptorUtils.j(arg1);
                    iA0 = ((api.java.lang.Object) arg2).$equals(arg1);
                    return iA0;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** g(LJ7/u;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.J7.DescriptorVisibilities.a(i0);
                case 2:
                    o0 = api.J7.DescriptorVisibilities.a;
                    if (arg1 == o0) { block = 6; continue; }
                case 3:
                    o0 = api.J7.DescriptorVisibilities.b;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA0 = 1;
                case 7:
                    return iA0;
            }
        }
    }

    /** h(LJ7/q;LJ7/m;Z)Z */
    public static int h(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.J7.DescriptorVisibilities.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    api.J7.DescriptorVisibilities.a(i0);
                case 4:
                    o0 = api.J7.DescriptorVisibilities.n;
                    arg1 = api.J7.DescriptorVisibilities.e(o0, arg1, arg2, arg3);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                case 7:
                    return iA0;
            }
        }
    }

    /** i(LJ7/u;)V */
    public static void i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J7.DescriptorVisibilities.q;
        o1 = ((api.J7.DescriptorVisibility$u) arg1).b();
        ((api.java.util.Map) o0).put(o1, arg1);
        return;
    }

    /** j(LJ7/o0;)LJ7/u; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 15;
                    api.J7.DescriptorVisibilities.a(i0);
                case 2:
                    o0 = api.J7.DescriptorVisibilities.q;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.J7.DescriptorVisibility$u.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inapplicable visibility: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
