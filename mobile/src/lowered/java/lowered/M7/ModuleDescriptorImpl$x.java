package lowered.M7;

/** ModuleDescriptorImpl.kt (M7.x) */
public final class ModuleDescriptorImpl$x {
    /** Lz8/n; */
    public Object j;
    /** LG7/h; */
    public Object k;
    /** Li8/f; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** LM7/A; */
    public Object n;
    /** LM7/v; */
    public Object o;
    /** LJ7/M; */
    public Object p;
    public boolean q;
    /** Lz8/g; */
    public Object r;
    /** Le7/g; */
    public Object s;

    /** <init>(Li8/f;Lz8/n;LG7/h;Lj8/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "moduleName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "builtIns";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i8 = 48;
        i9 = 0;
        o9 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.M7.ModuleDescriptorImpl$x) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
        return;
    }

    /** <init>(Li8/f;Lz8/n;LG7/h;Lj8/a;Ljava/util/Map;Li8/f;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "moduleName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "storageManager";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    arg4 = "capabilities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg4);
                    arg4 = api.K7.Annotations$g.a;
                    arg4 = ((api.K7.Annotations$a$g$a) arg4).b();
                    ((api.M7.DeclarationDescriptorImpl) self).$init(arg4, arg1);
                    ((api.M7.ModuleDescriptorImpl$x) self).j = arg2;
                    ((api.M7.ModuleDescriptorImpl$x) self).k = arg3;
                    ((api.M7.ModuleDescriptorImpl$x) self).l = arg6;
                    iA3 = ((api.i8.Name) arg1).k();
                    if (iA3 == 0) { block = 4; continue; }
                case 1:
                    ((api.M7.ModuleDescriptorImpl$x) self).m = arg5;
                    arg1 = api.M7.PackageViewDescriptorFactory.a;
                    arg1 = ((api.M7.PackageViewDescriptorFactory$a) arg1).a();
                    arg1 = ((api.M7.ModuleDescriptorImpl$x) self).A(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.M7.PackageViewDescriptorFactory.class);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.M7.PackageViewDescriptorFactory$b.b;
                case 3:
                    ((api.M7.ModuleDescriptorImpl$x) self).n = arg1;
                    iA1 = 1;
                    ((api.M7.ModuleDescriptorImpl$x) self).q = iA1;
                    arg1 = api.M7.ModuleDescriptorImpl$b.$allocate();
                    ((api.M7.ModuleDescriptorImpl$b) arg1).$init(self);
                    arg1 = ((api.z8.StorageManager) arg2).h(arg1);
                    ((api.M7.ModuleDescriptorImpl$x) self).r = arg1;
                    arg1 = api.M7.ModuleDescriptorImpl$a.$allocate();
                    ((api.M7.ModuleDescriptorImpl$a) arg1).$init(self);
                    arg1 = api.e7.h.b(arg1);
                    ((api.M7.ModuleDescriptorImpl$x) self).s = arg1;
                    return;
                case 4:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Module name must be special: ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** <init>(Li8/f;Lz8/n;LG7/h;Lj8/a;Ljava/util/Map;Li8/f;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 8;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    o6 = arg4;
                case 3:
                    i0 = arg7 & 16;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.f7.L.h();
                    o7 = o0;
                    block = 6; continue;
                case 5:
                    o7 = arg5;
                case 6:
                    i0 = arg7 & 32;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o8 = o1;
                    block = 9; continue;
                case 8:
                    o8 = arg6;
                case 9:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    ((api.M7.ModuleDescriptorImpl$x) o2).$init(o3, o4, o5, o6, o7, o8);
                    return;
            }
        }
    }

    /** A0(LM7/x;)LM7/v; */
    public static Object A0(Object arg1) throws Throwable {
        arg1 = ((api.M7.ModuleDescriptorImpl$x) arg1).o;
        return arg1;
    }

    /** G0(LM7/x;)Ljava/lang/String; */
    public static Object G0(Object arg1) throws Throwable {
        arg1 = ((api.M7.ModuleDescriptorImpl$x) arg1).M0();
        return arg1;
    }

    /** H0(LM7/x;)LJ7/M; */
    public static Object H0(Object arg1) throws Throwable {
        arg1 = ((api.M7.ModuleDescriptorImpl$x) arg1).p;
        return arg1;
    }

    /** I0(LM7/x;)LM7/A; */
    public static Object I0(Object arg1) throws Throwable {
        arg1 = ((api.M7.ModuleDescriptorImpl$x) arg1).n;
        return arg1;
    }

    /** J0(LM7/x;)Lz8/n; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.M7.ModuleDescriptorImpl$x) arg1).j;
        return arg1;
    }

    /** K0(LM7/x;)Z */
    public static int K0(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.M7.ModuleDescriptorImpl$x) arg1).Q0();
        return iA0;
    }

    /** Q0()Z */
    public static int Q0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.ModuleDescriptorImpl$x) self).p;
                    if (o0 == null) { block = 2; continue; }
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

    /** A(LJ7/G;)Ljava/lang/Object; */
    public static Object A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "capability";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.M7.ModuleDescriptorImpl$x) self).m;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    return arg1;
            }
        }
    }

    /** L0()V */
    public static void L0(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M7.ModuleDescriptorImpl$x) self).R0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    api.J7.InvalidModuleException$B.a(self);
                case 2:
                    return;
            }
        }
    }

    /** M0()Ljava/lang/String; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M7.DeclarationDescriptorImpl) self).getName();
        o0 = ((api.i8.Name) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** N0()LJ7/M; */
    public static Object N0(Object self) throws Throwable {
        Object o0 = null;
        ((api.M7.ModuleDescriptorImpl$x) self).L0();
        o0 = ((api.M7.ModuleDescriptorImpl$x) self).O0();
        return o0;
    }

    /** O0()LM7/i; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.ModuleDescriptorImpl$x) self).s;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M7.CompositePackageFragmentProvider.class);
        return o0;
    }

    /** P0(LJ7/M;)V */
    public static void P0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "providerForModuleContent";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.M7.ModuleDescriptorImpl$x) self).Q0();
        ((api.M7.ModuleDescriptorImpl$x) self).p = arg1;
        return;
    }

    /** R0()Z */
    public static int R0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.ModuleDescriptorImpl$x) self).q;
        return i0;
    }

    /** S0(LM7/v;)V */
    public static void S0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "dependencies";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.M7.ModuleDescriptorImpl$x) self).o = arg1;
        return;
    }

    /** T0(Ljava/util/List;)V */
    public static void T0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "descriptors";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.f7.V.d();
        ((api.M7.ModuleDescriptorImpl$x) self).U0(arg1, o0);
        return;
    }

    /** U0(Ljava/util/List;Ljava/util/Set;)V */
    public static void U0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "descriptors";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "friends";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.M7.ModuleDescriptorImpl$w.$allocate();
        o1 = api.f7.q.m();
        o2 = api.f7.V.d();
        ((api.M7.ModuleDescriptorImpl$w) o0).$init(arg1, arg2, o1, o2);
        ((api.M7.ModuleDescriptorImpl$x) self).S0(o0);
        return;
    }

    /** V0([LM7/x;)V */
    public static void V0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "descriptors";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.f7.i.y0(arg1);
        ((api.M7.ModuleDescriptorImpl$x) self).T0(arg1);
        return;
    }

    /** b()LJ7/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.J7.ModuleDescriptor$a.b(self);
        return o0;
    }

    /** l(Li8/c;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.M7.ModuleDescriptorImpl$x) self).L0();
        o0 = ((api.M7.ModuleDescriptorImpl$x) self).N0();
        arg1 = ((api.J7.PackageFragmentProvider$M) o0).l(arg1, arg2);
        return arg1;
    }

    /** l0()Ljava/util/List; */
    public static Object l0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.ModuleDescriptorImpl$x) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M7.ModuleDescriptorImpl$v) o0).c();
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Dependencies of module ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.M7.ModuleDescriptorImpl$x) self).M0();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " were not set";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** n0(Li8/c;)LJ7/Q; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.M7.ModuleDescriptorImpl$x) self).L0();
        o0 = ((api.M7.ModuleDescriptorImpl$x) self).r;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.J7.PackageViewDescriptor.class);
        return arg1;
    }

    /** o()LG7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.ModuleDescriptorImpl$x) self).k;
        return o0;
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.J7.ModuleDescriptor$a.a(self, arg1, arg2);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.M7.DeclarationDescriptorImpl) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.M7.ModuleDescriptorImpl$x) self).R0();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = " !isValid";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    o1 = " packageFragmentProvider: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.M7.ModuleDescriptorImpl$x) self).p;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }

    /** z0(LJ7/H;)Z */
    public static int z0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "targetModule";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(self, arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.M7.ModuleDescriptorImpl$x) self).o;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.M7.ModuleDescriptorImpl$v) o0).b();
                    i0 = api.f7.q.b0(o0, arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.M7.ModuleDescriptorImpl$x) self).l0();
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = ((api.J7.ModuleDescriptor) arg1).l0();
                    iA1 = ((api.java.util.List) arg1).contains(self);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
