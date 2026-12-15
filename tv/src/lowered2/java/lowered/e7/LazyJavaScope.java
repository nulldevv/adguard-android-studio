package lowered.e7;

/** LazyJavaScope.kt (e7.j) */
public abstract class LazyJavaScope {
    /** [LI6/k; */
    public static Object[] m;
    /** Ld7/g; */
    public Object b;
    /** Le7/j; */
    public Object c;
    /** LH7/i; */
    public Object d;
    /** LH7/i; */
    public Object e;
    /** LH7/g; */
    public Object f;
    /** LH7/h; */
    public Object g;
    /** LH7/g; */
    public Object h;
    /** LH7/i; */
    public Object i;
    /** LH7/i; */
    public Object j;
    /** LH7/i; */
    public Object k;
    /** LH7/g; */
    public Object l;

    /** C()LR6/m; */
    public abstract Object C();

    /** H(Lh7/r;Ljava/util/List;LI7/G;Ljava/util/List;)Le7/j$a; */
    public abstract Object H(Object arg1, Object arg2, Object arg3, Object arg4);

    /** l(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public abstract Object l(Object arg1, Object arg2);

    /** n(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public abstract Object n(Object arg1, Object arg2);

    /** p()Le7/b; */
    public abstract Object p();

    /** r(Ljava/util/Collection;Lq7/f;)V */
    public abstract void r(Object arg1, Object arg2);

    /** s(Lq7/f;Ljava/util/Collection;)V */
    public abstract void s(Object arg1, Object arg2);

    /** t(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public abstract Object t(Object arg1, Object arg2);

    /** z()LR6/Y; */
    public abstract Object z();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.e7.LazyJavaScope.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "functionNamesLazy";
        o4 = "getFunctionNamesLazy()Ljava/util/Set;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o3 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "propertyNamesLazy";
        o5 = "getPropertyNamesLazy()Ljava/util/Set;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o3, o4, o5);
        o2 = api.kotlin.jvm.internal.Reflection.h(o2);
        o3 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o4 = "classNamesLazy";
        o5 = "getClassNamesLazy()Ljava/util/Set;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o3).$init(o1, o4, o5);
        o1 = api.kotlin.jvm.internal.Reflection.h(o3);
        i3 = 3;
        o3 = new api.I6.KProperty$k[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o0;
        i0 = 1;
        ((Object[]) o3)[i0] = o2;
        i0 = 2;
        ((Object[]) o3)[i0] = o1;
        api.e7.LazyJavaScope.m = o3;
        return;
    }

    /** <init>(Ld7/g;Le7/j;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.B7.MemberScopeImpl) self).$init();
        ((api.e7.LazyJavaScope) self).b = arg1;
        ((api.e7.LazyJavaScope) self).c = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$c.$allocate();
        ((api.e7.LazyJavaScope$c) o0).$init(self);
        o1 = api.n6.q.m();
        arg2 = ((api.H7.StorageManager) arg2).f(o0, o1);
        ((api.e7.LazyJavaScope) self).d = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$g.$allocate();
        ((api.e7.LazyJavaScope$g) o0).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).a(o0);
        ((api.e7.LazyJavaScope) self).e = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$f.$allocate();
        ((api.e7.LazyJavaScope$f) o0).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).g(o0);
        ((api.e7.LazyJavaScope) self).f = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$e.$allocate();
        ((api.e7.LazyJavaScope$e) o0).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).i(o0);
        ((api.e7.LazyJavaScope) self).g = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$i.$allocate();
        ((api.e7.LazyJavaScope$i) o0).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).g(o0);
        ((api.e7.LazyJavaScope) self).h = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$h.$allocate();
        ((api.e7.LazyJavaScope$h) o0).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).a(o0);
        ((api.e7.LazyJavaScope) self).i = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$k.$allocate();
        ((api.e7.LazyJavaScope$k) o0).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).a(o0);
        ((api.e7.LazyJavaScope) self).j = arg2;
        arg2 = ((api.d7.g) arg1).e();
        o0 = api.e7.LazyJavaScope$d.$allocate();
        ((api.e7.LazyJavaScope$d) o0).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).a(o0);
        ((api.e7.LazyJavaScope) self).k = arg2;
        arg1 = ((api.d7.g) arg1).e();
        arg2 = api.e7.LazyJavaScope$j.$allocate();
        ((api.e7.LazyJavaScope$j) arg2).$init(self);
        arg1 = ((api.H7.StorageManager) arg1).g(arg2);
        ((api.e7.LazyJavaScope) self).l = arg1;
        return;
    }

    /** <init>(Ld7/g;Le7/j;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.e7.LazyJavaScope) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** h(Le7/j;)LH7/h; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaScope) arg1).g;
        return arg1;
    }

    /** i(Le7/j;)LH7/g; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaScope) arg1).f;
        return arg1;
    }

    /** j(Le7/j;Lh7/n;)LR6/V; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.e7.LazyJavaScope) arg1).J(arg2);
        return arg1;
    }

    /** k(Le7/j;Ljava/util/Set;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.e7.LazyJavaScope) arg1).L(arg2);
        return;
    }

    /** A()Ljava/util/Set; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.e7.LazyJavaScope) self).i;
        o1 = api.e7.LazyJavaScope.m;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** B()Le7/j; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).c;
        return o0;
    }

    /** D()Ljava/util/Set; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.e7.LazyJavaScope) self).j;
        o1 = api.e7.LazyJavaScope.m;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** E(Lh7/n;)LI7/G; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaScope) self).b;
                    o0 = ((api.d7.g) o0).g();
                    o1 = ((api.h7.n) arg1).getType();
                    o2 = api.I7.TypeUsage.COMMON;
                    i6 = 7;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = api.f7.JavaTypeAttributes$b.b(o2, i3, i4, o5, i6, o7);
                    o0 = ((api.f7.JavaTypeResolver$d) o0).o(o1, o2);
                    i1 = api.O6.KotlinBuiltIns.s0(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i1 = api.O6.KotlinBuiltIns.v0(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.e7.LazyJavaScope) self).F(arg1);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.h7.n) arg1).O();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.I7.TypeUtils.n(o0);
                    o0 = "makeNotNullable(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    return arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** F(Lh7/n;)Z */
    public static int F(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h7.s) arg1).isFinal();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.h7.s) arg1).l();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** G(Lc7/e;)Z */
    public static int G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA1 = 1;
        return iA1;
    }

    /** I(Lh7/r;)Lc7/e; */
    public static Object I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o7 = arg1;
                    o1 = "method";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o1);
                    o1 = ((api.e7.LazyJavaScope) o0).b;
                    o1 = api.d7.LazyJavaAnnotations$e.a(o1, o7);
                    o2 = ((api.e7.LazyJavaScope) self).C();
                    o3 = ((api.h7.t) arg1).getName();
                    o4 = ((api.e7.LazyJavaScope) o0).b;
                    o4 = ((api.d7.g) o4).a();
                    o4 = ((api.d7.b) o4).t();
                    o4 = ((api.g7.JavaSourceElementFactory$b) o4).a(o7);
                    o5 = ((api.e7.LazyJavaScope) o0).e;
                    o5 = ((api.B6.Functions$a) o5).invoke();
                    o5 = bridge.Runtime.cast(o5, api.e7.DeclaredMemberIndex$b.class);
                    o6 = ((api.h7.t) arg1).getName();
                    o5 = ((api.e7.DeclaredMemberIndex$b) o5).d(o6);
                    i8 = 0;
                    o8 = null;
                    i9 = 1;
                    if (o5 == null) { block = 3; continue; }
                case 1:
                    o5 = ((api.h7.r) arg1).i();
                    i5 = ((api.java.util.List) o5).isEmpty();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    i5 = i9;
                    block = 4; continue;
                case 3:
                    i5 = i8;
                case 4:
                    o15 = api.c7.JavaMethodDescriptor.m1(o2, o1, o3, o4, i5);
                    o1 = "createJavaMethod(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o15, o1);
                    o1 = ((api.e7.LazyJavaScope) o0).b;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o15;
                    o3 = arg1;
                    o1 = api.d7.a.f(o1, o2, o3, i4, i5, o6);
                    o2 = ((api.h7.z) arg1).getTypeParameters();
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.h7.y.class);
                    o5 = ((api.d7.g) o1).f();
                    o4 = ((api.d7.k) o5).a(o4);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 7:
                    o2 = ((api.h7.r) arg1).i();
                    o2 = ((api.e7.LazyJavaScope) o0).K(o1, o15, o2);
                    o4 = ((api.e7.LazyJavaScope) o0).q(o7, o1);
                    o5 = ((api.e7.LazyJavaScope$b) o2).a();
                    o3 = ((api.e7.LazyJavaScope) o0).H(o7, o3, o4, o5);
                    o4 = ((api.e7.LazyJavaScope$a) o3).c();
                    if (o4 == null) { block = 10; continue; }
                case 8:
                    o5 = api.S6.Annotations$g.b;
                    o5 = ((api.S6.Annotations$a$g$a) o5).b();
                    o4 = api.u7.DescriptorFactory.i(o15, o4, o5);
                case 9:
                    o11 = o4;
                    block = 11; continue;
                case 10:
                    i4 = 0;
                    o4 = null;
                    block = 9; continue;
                case 11:
                    o12 = ((api.e7.LazyJavaScope) self).z();
                    o13 = api.n6.q.m();
                    o14 = ((api.e7.LazyJavaScope$a) o3).e();
                    o4 = ((api.e7.LazyJavaScope$a) o3).f();
                    o16 = ((api.e7.LazyJavaScope$a) o3).d();
                    o5 = api.R6.Modality.Companion;
                    i6 = ((api.h7.s) arg1).isAbstract();
                    i10 = ((api.h7.s) arg1).isFinal();
                    i10 = i10 ^ i9;
                    o17 = ((api.R6.Modality$a) o5).a(i8, i6, i10);
                    o5 = ((api.h7.s) arg1).getVisibility();
                    o18 = api.a7.J.d(o5);
                    o5 = ((api.e7.LazyJavaScope$a) o3).c();
                    if (o5 == null) { block = 14; continue; }
                case 12:
                    o5 = api.c7.JavaMethodDescriptor.N;
                    o6 = ((api.e7.LazyJavaScope$b) o2).a();
                    o6 = api.n6.q.m0(o6);
                    o5 = api.m6.Tuples$t.a(o5, o6);
                    o5 = api.n6.L.e(o5);
                case 13:
                    o19 = o5;
                    block = 15; continue;
                case 14:
                    o5 = api.n6.L.h();
                    block = 13; continue;
                case 15:
                    o10 = o15;
                    o5 = o15;
                    o15 = o4;
                    ((api.c7.JavaMethodDescriptor) o10).l1(o11, o12, o13, o14, o15, o16, o17, o18, o19);
                    i4 = ((api.e7.LazyJavaScope$a) o3).b();
                    i2 = ((api.e7.LazyJavaScope$b) o2).b();
                    ((api.c7.JavaMethodDescriptor) o5).p1(i4, i2);
                    o2 = ((api.e7.LazyJavaScope$a) o3).a();
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    i2 = i2 ^ i9;
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o1 = ((api.d7.g) o1).a();
                    o1 = ((api.d7.b) o1).s();
                    o2 = ((api.e7.LazyJavaScope$a) o3).a();
                    ((api.b7.SignaturePropagator) o1).a(o5, o2);
                case 17:
                    return o5;
            }
        }
    }

    /** J(Lh7/n;)LR6/V; */
    public static Object J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o0).$init();
                    o1 = ((api.e7.LazyJavaScope) self).u(arg1);
                    ((api.kotlin.jvm.internal.Ref$F) o0).e = o1;
                    i2 = 0;
                    o2 = null;
                    ((api.U6.PropertyDescriptorImpl) o1).S0(o2, o2, o2, o2);
                    o4 = ((api.e7.LazyJavaScope) self).E(arg1);
                    o1 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.U6.PropertyDescriptorImpl.class);
                    o5 = api.n6.q.m();
                    o6 = ((api.e7.LazyJavaScope) self).z();
                    i7 = 0;
                    o7 = null;
                    o8 = api.n6.q.m();
                    ((api.U6.PropertyDescriptorImpl) o3).Y0(o4, o5, o6, o7, o8);
                    o1 = ((api.e7.LazyJavaScope) self).C();
                    i3 = (o1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.ClassDescriptor.class);
                case 2:
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.e7.LazyJavaScope) self).b;
                    o3 = ((api.d7.g) o1).a();
                    o3 = ((api.d7.b) o3).w();
                    o4 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    o4 = bridge.Runtime.cast(o4, api.U6.PropertyDescriptorImpl.class);
                    o1 = ((api.z7.SyntheticJavaPartsProvider$f) o3).a(o1, o2, o4);
                    ((api.kotlin.jvm.internal.Ref$F) o0).e = o1;
                case 4:
                    o1 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.VariableDescriptor.class);
                    o1 = bridge.Runtime.cast(o1, api.U6.PropertyDescriptorImpl.class);
                    o1 = ((api.U6.VariableDescriptorImpl) o1).getType();
                    i1 = api.u7.DescriptorUtils.K(o2, o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    o1 = bridge.Runtime.cast(o1, api.U6.PropertyDescriptorImpl.class);
                    o2 = api.e7.LazyJavaScope$l.$allocate();
                    ((api.e7.LazyJavaScope$l) o2).$init(self, arg1, o0);
                    ((api.U6.VariableDescriptorWithInitializerImpl) o1).I0(o2);
                case 6:
                    o1 = ((api.e7.LazyJavaScope) self).b;
                    o1 = ((api.d7.g) o1).a();
                    o1 = ((api.d7.b) o1).h();
                    o2 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    o2 = bridge.Runtime.cast(o2, api.R6.PropertyDescriptor.class);
                    ((api.b7.JavaResolverCache) o1).b(arg1, o2);
                    arg1 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PropertyDescriptor.class);
                    return arg1;
            }
        }
    }

    /** K(Ld7/g;LR6/y;Ljava/util/List;)Le7/j$b; */
    public static Object K(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null, o19 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i16 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "c";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "function";
                    o14 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o1);
                    o1 = "jValueParameters";
                    o15 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o1);
                    o1 = api.n6.q.g1(arg3);
                    o13 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o1, i2);
                    ((api.java.util.ArrayList) o13).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.n6.IndexedValue.class);
                    i5 = ((api.n6.IndexedValue) o3).a();
                    o3 = ((api.n6.IndexedValue) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.h7.B.class);
                    o6 = api.d7.LazyJavaAnnotations$e.a(o0, o3);
                    o7 = api.I7.TypeUsage.COMMON;
                    i11 = 7;
                    i12 = 0;
                    o12 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o4 = api.f7.JavaTypeAttributes$b.b(o7, i8, i9, o10, i11, o12);
                    i7 = ((api.h7.B) o3).h();
                    i8 = 0;
                    o8 = null;
                    i9 = 1;
                    if (i7 == 0) { block = 8; continue; }
                case 3:
                    o7 = ((api.h7.B) o3).getType();
                    i10 = (o7 instanceof api.h7.f ? 1 : 0);
                    if (i10 == 0) { block = 5; continue; }
                case 4:
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.h7.f.class);
                case 5:
                    if (o8 == null) { block = 7; continue; }
                case 6:
                    o7 = ((api.d7.g) arg1).g();
                    o4 = ((api.f7.JavaTypeResolver$d) o7).k(o8, o4, i9);
                    o7 = ((api.d7.g) arg1).d();
                    o7 = ((api.R6.ModuleDescriptor) o7).n();
                    o7 = ((api.O6.KotlinBuiltIns) o7).k(o4);
                    o4 = api.m6.Tuples$t.a(o4, o7);
                    block = 9; continue;
                case 7:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Vararg parameter should be an array: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o7 = ((api.d7.g) arg1).g();
                    o10 = ((api.h7.B) o3).getType();
                    o4 = ((api.f7.JavaTypeResolver$d) o7).o(o10, o4);
                    o4 = api.m6.Tuples$t.a(o4, o8);
                case 9:
                    o7 = ((api.m6.Tuples$n) o4).a();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.I7.KotlinType$G.class);
                    o4 = ((api.m6.Tuples$n) o4).b();
                    o12 = o4;
                    o12 = bridge.Runtime.cast(o12, api.I7.KotlinType$G.class);
                    o4 = ((api.R6.Named) arg2).getName();
                    o4 = ((api.q7.Name) o4).e();
                    o7 = "equals";
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o7);
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    i4 = ((api.java.util.List) arg3).size();
                    if (i4 != i9) { block = 14; continue; }
                case 11:
                    o4 = ((api.d7.g) arg1).d();
                    o4 = ((api.R6.ModuleDescriptor) o4).n();
                    o4 = ((api.O6.KotlinBuiltIns) o4).I();
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o8);
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    o4 = "other";
                    o4 = api.q7.Name.j(o4);
                case 13:
                    i16 = i2;
                    o7 = o4;
                    block = 18; continue;
                case 14:
                    o4 = ((api.h7.B) o3).getName();
                    if (o4 != null) { block = 16; continue; }
                case 15:
                    i2 = i9;
                case 16:
                    if (o4 != null) { block = 13; continue; }
                case 17:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    i7 = 112;
                    ((api.java.lang.StringBuilder) o4).append$2(i7);
                    ((api.java.lang.StringBuilder) o4).append(i5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o4 = api.q7.Name.j(o4);
                    o7 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o7);
                    block = 13; continue;
                case 18:
                    api.kotlin.jvm.internal.Intrinsics.c(o7);
                    o11 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    o2 = ((api.d7.g) arg1).a();
                    o2 = ((api.d7.b) o2).t();
                    o17 = ((api.g7.JavaSourceElementFactory$b) o2).a(o3);
                    i4 = 0;
                    o4 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i18 = 0;
                    o18 = null;
                    o2 = o11;
                    o3 = arg2;
                    o19 = o11;
                    i11 = i18;
                    o0 = o13;
                    o13 = o17;
                    ((api.U6.ValueParameterDescriptorImpl) o2).$init(o3, o4, i5, o6, o7, o8, i9, i10, i11, o12, o13);
                    o2 = o19;
                    ((api.java.util.Collection) o0).add(o2);
                    o13 = o0;
                    i2 = i16;
                    o0 = arg1;
                    block = 1; continue;
                case 19:
                    o0 = o13;
                    o0 = api.n6.q.Z0(o0);
                    o1 = api.e7.LazyJavaScope$b.$allocate();
                    ((api.e7.LazyJavaScope$b) o1).$init(o0, i2);
                    return o1;
            }
        }
    }

    /** L(Ljava/util/Set;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.R6.SimpleFunctionDescriptor.class);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = api.j7.y.c(o3, i6, i6, i4, o5);
                    o4 = ((api.java.util.Map) o0).get(o3);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.java.util.Map) o0).put(o3, o4);
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    ((api.java.util.List) o4).add(o2);
                    block = 1; continue;
                case 5:
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    i2 = ((api.java.util.List) o1).size();
                    i3 = 1;
                    if (i2 == i3) { block = 6; continue; }
                case 8:
                    o2 = api.e7.LazyJavaScope$m.e;
                    o2 = api.u7.n.a(o1, o2);
                    ((api.java.util.Set) arg1).removeAll(o1);
                    ((api.java.util.Set) arg1).addAll(o2);
                    block = 6; continue;
                case 9:
                    return;
            }
        }
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = ((api.e7.LazyJavaScope) self).b();
                    iA2 = ((api.java.util.Set) arg2).contains(arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    arg2 = ((api.e7.LazyJavaScope) self).h;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).A();
        return o0;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = ((api.e7.LazyJavaScope) self).d();
                    iA2 = ((api.java.util.Set) arg2).contains(arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    arg2 = ((api.e7.LazyJavaScope) self).l;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
            }
        }
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).D();
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).x();
        return o0;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = ((api.e7.LazyJavaScope) self).d;
        arg1 = ((api.B6.Functions$a) arg1).invoke();
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        return arg1;
    }

    /** m(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.Z6.LookupLocation$d.WHEN_GET_ALL_DESCRIPTORS;
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o2 = api.B7.MemberScope$d.c;
                    i2 = ((api.B7.MemberScope$a$d$a) o2).c();
                    i2 = ((api.B7.MemberScope$d) arg1).a(i2);
                    if (i2 == 0) { block = 5; continue; }
                case 1:
                    o2 = ((api.e7.LazyJavaScope) self).l(arg1, arg2);
                    o2 = ((api.java.util.Set) o2).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.q7.Name.class);
                    o4 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Boolean.class);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    if (i4 == 0) { block = 2; continue; }
                case 4:
                    o3 = ((api.B7.MemberScopeImpl) self).e(o3, o0);
                    api.S7.a.a(o1, o3);
                    block = 2; continue;
                case 5:
                    o2 = api.B7.MemberScope$d.c;
                    i2 = ((api.B7.MemberScope$a$d$a) o2).d();
                    i2 = ((api.B7.MemberScope$d) arg1).a(i2);
                    if (i2 == 0) { block = 11; continue; }
                case 6:
                    o2 = ((api.B7.MemberScope$d) arg1).l();
                    o3 = api.B7.MemberScope$a$c$a.a;
                    i2 = ((api.java.util.List) o2).contains(o3);
                    if (i2 != 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.e7.LazyJavaScope) self).n(arg1, arg2);
                    o2 = ((api.java.util.Set) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.q7.Name.class);
                    o4 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Boolean.class);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    if (i4 == 0) { block = 8; continue; }
                case 10:
                    o3 = ((api.e7.LazyJavaScope) self).a(o3, o0);
                    ((api.java.util.AbstractCollection) o1).addAll(o3);
                    block = 8; continue;
                case 11:
                    o2 = api.B7.MemberScope$d.c;
                    i2 = ((api.B7.MemberScope$a$d$a) o2).i();
                    i2 = ((api.B7.MemberScope$d) arg1).a(i2);
                    if (i2 == 0) { block = 17; continue; }
                case 12:
                    o2 = ((api.B7.MemberScope$d) arg1).l();
                    o3 = api.B7.MemberScope$a$c$a.a;
                    i2 = ((api.java.util.List) o2).contains(o3);
                    if (i2 != 0) { block = 17; continue; }
                case 13:
                    arg1 = ((api.e7.LazyJavaScope) self).t(arg1, arg2);
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.q7.Name.class);
                    o3 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 14; continue; }
                case 16:
                    o2 = ((api.e7.LazyJavaScope) self).c(o2, o0);
                    ((api.java.util.AbstractCollection) o1).addAll(o2);
                    block = 14; continue;
                case 17:
                    arg1 = api.n6.q.Z0(o1);
                    return arg1;
            }
        }
    }

    /** o(Ljava/util/Collection;Lq7/f;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "result";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        return;
    }

    /** q(Lh7/r;Ld7/g;)LI7/G; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "method";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.h7.q) arg1).P();
        i2 = ((api.h7.g) o0).t();
        o1 = api.I7.TypeUsage.COMMON;
        i5 = 6;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = api.f7.JavaTypeAttributes$b.b(o1, i2, i3, o4, i5, o6);
        arg2 = ((api.d7.g) arg2).g();
        arg1 = ((api.h7.r) arg1).getReturnType();
        arg1 = ((api.f7.JavaTypeResolver$d) arg2).o(arg1, o0);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Lazy scope for ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.e7.LazyJavaScope) self).C();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u(Lh7/n;)LU6/C; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i5 = 0, i8 = 0;
        i0 = ((api.h7.s) arg1).isFinal();
        i5 = i0 ^ 1;
        o0 = ((api.e7.LazyJavaScope) self).b;
        o2 = api.d7.LazyJavaAnnotations$e.a(o0, arg1);
        o1 = ((api.e7.LazyJavaScope) self).C();
        o3 = api.R6.Modality.FINAL;
        o0 = ((api.h7.s) arg1).getVisibility();
        o4 = api.a7.J.d(o0);
        o6 = ((api.h7.t) arg1).getName();
        o0 = ((api.e7.LazyJavaScope) self).b;
        o0 = ((api.d7.g) o0).a();
        o0 = ((api.d7.b) o0).t();
        o7 = ((api.g7.JavaSourceElementFactory$b) o0).a(arg1);
        i8 = ((api.e7.LazyJavaScope) self).F(arg1);
        arg1 = api.c7.JavaPropertyDescriptor.c1(o1, o2, o3, o4, i5, o6, o7, i8);
        o0 = "create(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** v()LH7/i; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).d;
        return o0;
    }

    /** w()Ld7/g; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).b;
        return o0;
    }

    /** x()Ljava/util/Set; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.e7.LazyJavaScope) self).k;
        o1 = api.e7.LazyJavaScope.m;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** y()LH7/i; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).e;
        return o0;
    }
}
