package lowered.W7;

/** LazyJavaClassDescriptor.kt (W7.f) */
public final class LazyJavaClassDescriptor {
    /** LW7/f$a; */
    public static Object F;
    /** Ljava/util/Set; */
    public static Object G;
    /** LJ7/Z; */
    public Object A;
    /** Lt8/f; */
    public Object B;
    /** LW7/l; */
    public Object C;
    /** LK7/g; */
    public Object D;
    /** Lz8/i; */
    public Object E;
    /** LV7/g; */
    public Object p;
    /** LZ7/g; */
    public Object q;
    /** LJ7/e; */
    public Object r;
    /** LV7/g; */
    public Object s;
    /** Le7/g; */
    public Object t;
    /** LJ7/f; */
    public Object u;
    /** LJ7/E; */
    public Object v;
    /** LJ7/o0; */
    public Object w;
    public boolean x;
    /** LW7/f$b; */
    public Object y;
    /** LW7/g; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        o0 = api.W7.LazyJavaClassDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W7.LazyJavaClassDescriptor$a) o0).$init(o1);
        api.W7.LazyJavaClassDescriptor.F = o0;
        o7 = "notifyAll";
        o8 = "toString";
        o2 = "equals";
        o3 = "hashCode";
        o4 = "getClass";
        o5 = "wait";
        o6 = "notify";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        o0 = api.f7.V.i(o0);
        api.W7.LazyJavaClassDescriptor.G = o0;
        return;
    }

    /** <init>(LV7/g;LJ7/m;LZ7/g;LJ7/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o6 = arg1;
                    o9 = arg3;
                    o7 = arg4;
                    o0 = "outerContext";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "containingDeclaration";
                    o2 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "jClass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o1 = ((api.V7.g) arg1).e();
                    o3 = ((api.Z7.t) arg3).getName();
                    o0 = ((api.V7.g) arg1).a();
                    o0 = ((api.V7.b) o0).t();
                    o4 = ((api.Y7.JavaSourceElementFactory$b) o0).a(arg3);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    ((api.M7.ClassDescriptorBase) o0).$init(o1, o2, o3, o4, i5);
                    ((api.W7.LazyJavaClassDescriptor) o8).p = o6;
                    ((api.W7.LazyJavaClassDescriptor) o8).q = o9;
                    ((api.W7.LazyJavaClassDescriptor) o8).r = o7;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o1 = self;
                    o2 = arg3;
                    o10 = api.V7.a.d(o0, o1, o2, i3, i4, o5);
                    ((api.W7.LazyJavaClassDescriptor) o8).s = o10;
                    o0 = ((api.V7.g) o10).a();
                    o0 = ((api.V7.b) o0).h();
                    ((api.T7.JavaResolverCache) o0).c(arg3, self);
                    ((api.Z7.g) arg3).I();
                    o0 = api.W7.LazyJavaClassDescriptor$e.$allocate();
                    ((api.W7.LazyJavaClassDescriptor$e) o0).$init(self);
                    o0 = api.e7.h.b(o0);
                    ((api.W7.LazyJavaClassDescriptor) o8).t = o0;
                    i0 = ((api.Z7.g) arg3).t();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.J7.ClassKind.ANNOTATION_CLASS;
                    block = 7; continue;
                case 2:
                    i0 = ((api.Z7.g) arg3).H();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.J7.ClassKind.INTERFACE;
                    block = 7; continue;
                case 4:
                    i0 = ((api.Z7.g) arg3).C();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.J7.ClassKind.ENUM_CLASS;
                    block = 7; continue;
                case 6:
                    o0 = api.J7.ClassKind.CLASS;
                case 7:
                    ((api.W7.LazyJavaClassDescriptor) o8).u = o0;
                    i0 = ((api.Z7.g) arg3).t();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 17; continue; }
                case 8:
                    i0 = ((api.Z7.g) arg3).C();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 17; continue;
                case 10:
                    o0 = api.J7.Modality.Companion;
                    i3 = ((api.Z7.g) arg3).c();
                    i4 = ((api.Z7.g) arg3).c();
                    if (i4 != 0) { block = 15; continue; }
                case 11:
                    i4 = ((api.Z7.s) arg3).isAbstract();
                    if (i4 != 0) { block = 15; continue; }
                case 12:
                    i4 = ((api.Z7.g) arg3).H();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i4 = i1;
                    block = 16; continue;
                case 15:
                    i4 = i2;
                case 16:
                    i5 = ((api.Z7.s) arg3).isFinal();
                    i5 = i5 ^ i2;
                    o0 = ((api.J7.Modality$a) o0).a(i3, i4, i5);
                    block = 18; continue;
                case 17:
                    o0 = api.J7.Modality.FINAL;
                case 18:
                    ((api.W7.LazyJavaClassDescriptor) o8).v = o0;
                    o0 = ((api.Z7.s) arg3).getVisibility();
                    ((api.W7.LazyJavaClassDescriptor) o8).w = o0;
                    o0 = ((api.Z7.g) arg3).m();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    i0 = ((api.Z7.s) arg3).l();
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    i0 = i2;
                    block = 22; continue;
                case 21:
                    i0 = i1;
                case 22:
                    ((api.W7.LazyJavaClassDescriptor) o8).x = i0;
                    o0 = api.W7.LazyJavaClassDescriptor$b.$allocate();
                    ((api.W7.LazyJavaClassDescriptor$b) o0).$init(self);
                    ((api.W7.LazyJavaClassDescriptor) o8).y = o0;
                    o11 = api.W7.LazyJavaClassMemberScope.$allocate();
                    if (o7 == null) { block = 24; continue; }
                case 23:
                    i4 = i2;
                    block = 25; continue;
                case 24:
                    i4 = i1;
                case 25:
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = o11;
                    o1 = o10;
                    o2 = self;
                    o3 = arg3;
                    ((api.W7.LazyJavaClassMemberScope) o0).$init(o1, o2, o3, i4, o5, i6, o7);
                    ((api.W7.LazyJavaClassDescriptor) o8).z = o11;
                    o0 = api.J7.ScopesHolderForClass.e;
                    o1 = ((api.V7.g) o10).e();
                    o2 = ((api.V7.g) o10).a();
                    o2 = ((api.V7.b) o2).k();
                    o2 = ((api.B8.NewKotlinTypeChecker$l) o2).d();
                    o3 = api.W7.LazyJavaClassDescriptor$f.$allocate();
                    ((api.W7.LazyJavaClassDescriptor$f) o3).$init(self);
                    o0 = ((api.J7.ScopesHolderForClass$a) o0).a(self, o1, o2, o3);
                    ((api.W7.LazyJavaClassDescriptor) o8).A = o0;
                    o0 = api.t8.InnerClassesScopeWrapper.$allocate();
                    ((api.t8.InnerClassesScopeWrapper) o0).$init(o11);
                    ((api.W7.LazyJavaClassDescriptor) o8).B = o0;
                    o0 = api.W7.LazyJavaStaticClassScope.$allocate();
                    ((api.W7.LazyJavaStaticClassScope) o0).$init(o10, arg3, self);
                    ((api.W7.LazyJavaClassDescriptor) o8).C = o0;
                    o0 = api.V7.LazyJavaAnnotations$e.a(o10, arg3);
                    ((api.W7.LazyJavaClassDescriptor) o8).D = o0;
                    o0 = ((api.V7.g) o10).e();
                    o1 = api.W7.LazyJavaClassDescriptor$c.$allocate();
                    ((api.W7.LazyJavaClassDescriptor$c) o1).$init(self);
                    o0 = ((api.z8.StorageManager) o0).f(o1);
                    ((api.W7.LazyJavaClassDescriptor) o8).E = o0;
                    return;
            }
        }
    }

    /** <init>(LV7/g;LJ7/m;LZ7/g;LJ7/e;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg4 = null;
                case 2:
                    ((api.W7.LazyJavaClassDescriptor) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** H0(LW7/f;)LJ7/e; */
    public static Object H0(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaClassDescriptor) arg1).r;
        return arg1;
    }

    /** I0(LW7/f;)LV7/g; */
    public static Object I0(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaClassDescriptor) arg1).s;
        return arg1;
    }

    /** J0(LW7/f;)LW7/g; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaClassDescriptor) arg1).z;
        return arg1;
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** E0()Z */
    public static int E0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** K()Z */
    public static int K(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.W7.LazyJavaClassDescriptor) self).x;
        return i0;
    }

    /** K0(LT7/g;LJ7/e;)LW7/f; */
    public static Object K0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "javaResolverCache";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.W7.LazyJavaClassDescriptor.$allocate();
        o1 = ((api.W7.LazyJavaClassDescriptor) self).s;
        o2 = ((api.V7.g) o1).a();
        arg1 = ((api.V7.b) o2).x(arg1);
        arg1 = api.V7.a.i(o1, arg1);
        o1 = ((api.M7.ClassDescriptorBase) self).b();
        o2 = "getContainingDeclaration(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = ((api.W7.LazyJavaClassDescriptor) self).q;
        ((api.W7.LazyJavaClassDescriptor) o0).$init(arg1, o1, o2, arg2);
        return o0;
    }

    /** L0()Ljava/util/List; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).z;
        o0 = ((api.W7.LazyJavaClassMemberScope) o0).x0();
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** M0()LZ7/g; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).q;
        return o0;
    }

    /** N()LJ7/d; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** N0()Ljava/util/List; */
    public static Object N0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).t;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** O()Lt8/h; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).C;
        return o0;
    }

    /** O0()LV7/g; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).p;
        return o0;
    }

    /** P0()LW7/g; */
    public static Object P0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M7.AbstractClassDescriptor) self).$parent$x0();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.W7.LazyJavaClassMemberScope.class);
        return o0;
    }

    /** Q()LJ7/e; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** Q0(LB8/g;)LW7/g; */
    public static Object Q0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.W7.LazyJavaClassDescriptor) self).A;
        arg1 = ((api.J7.ScopesHolderForClass) o0).c(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.W7.LazyJavaClassMemberScope.class);
        return arg1;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).L0();
        return o0;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).D;
        return o0;
    }

    /** getVisibility()LJ7/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.LazyJavaClassDescriptor) self).w;
                    o1 = api.J7.DescriptorVisibilities.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.W7.LazyJavaClassDescriptor) self).q;
                    o0 = ((api.Z7.g) o0).m();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.S7.JavaDescriptorVisibilities.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    block = 4; continue;
                case 3:
                    o0 = ((api.W7.LazyJavaClassDescriptor) self).w;
                    o0 = api.S7.J.d(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** h()LA8/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).y;
        return o0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** j()LJ7/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).u;
        return o0;
    }

    /** k()LJ7/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).v;
        return o0;
    }

    /** m()Ljava/util/Collection; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.LazyJavaClassDescriptor) self).v;
                    o1 = api.J7.Modality.SEALED;
                    if (o0 != o1) { block = 9; continue; }
                case 1:
                    o2 = api.A8.TypeUsage.COMMON;
                    i6 = 7;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = api.X7.JavaTypeAttributes$b.b(o2, i3, i4, o5, i6, o7);
                    o1 = ((api.W7.LazyJavaClassDescriptor) self).q;
                    o1 = ((api.Z7.g) o1).N();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.Z7.j.class);
                    o4 = ((api.W7.LazyJavaClassDescriptor) self).s;
                    o4 = ((api.V7.g) o4).g();
                    o3 = ((api.X7.JavaTypeResolver$d) o4).o(o3, o0);
                    o3 = ((api.A8.KotlinType$G) o3).J0();
                    o3 = ((api.A8.TypeConstructor) o3).r();
                    i4 = (o3 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.J7.ClassDescriptor.class);
                    block = 6; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (o3 == null) { block = 2; continue; }
                case 7:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 2; continue;
                case 8:
                    o0 = api.W7.Comparisons$d.$allocate();
                    ((api.W7.Comparisons$d) o0).$init();
                    o0 = api.f7.q.S0(o2, o0);
                    block = 10; continue;
                case 9:
                    o0 = api.f7.q.m();
                case 10:
                    return o0;
            }
        }
    }

    /** s0()Lt8/h; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).B;
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).E;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** t0()LJ7/i0; */
    public static Object t0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Lazy Java class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.q8.DescriptorUtils.m(self);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u0(LB8/g;)Lt8/h; */
    public static Object u0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaClassDescriptor) self).Q0(arg1);
        return arg1;
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** x0()Lt8/h; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor) self).P0();
        return o0;
    }

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
