package lowered.e7;

/** LazyJavaClassDescriptor.kt (e7.f) */
public final class LazyJavaClassDescriptor {
    /** Le7/f$a; */
    public static Object F;
    /** Ljava/util/Set; */
    public static Object G;
    /** LR6/Z; */
    public Object A;
    /** LB7/f; */
    public Object B;
    /** Le7/l; */
    public Object C;
    /** LS6/g; */
    public Object D;
    /** LH7/i; */
    public Object E;
    /** Ld7/g; */
    public Object p;
    /** Lh7/g; */
    public Object q;
    /** LR6/e; */
    public Object r;
    /** Ld7/g; */
    public Object s;
    /** Lm6/g; */
    public Object t;
    /** LR6/f; */
    public Object u;
    /** LR6/E; */
    public Object v;
    /** LR6/o0; */
    public Object w;
    public boolean x;
    /** Le7/f$b; */
    public Object y;
    /** Le7/g; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        o0 = api.e7.LazyJavaClassDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e7.LazyJavaClassDescriptor$a) o0).$init(o1);
        api.e7.LazyJavaClassDescriptor.F = o0;
        o7 = "notifyAll";
        o8 = "toString";
        o2 = "equals";
        o3 = "hashCode";
        o4 = "getClass";
        o5 = "wait";
        o6 = "notify";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        o0 = api.n6.V.i(o0);
        api.e7.LazyJavaClassDescriptor.G = o0;
        return;
    }

    /** <init>(Ld7/g;LR6/m;Lh7/g;LR6/e;)V */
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
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "containingDeclaration";
                    o2 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "jClass";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o1 = ((api.d7.g) arg1).e();
                    o3 = ((api.h7.t) arg3).getName();
                    o0 = ((api.d7.g) arg1).a();
                    o0 = ((api.d7.b) o0).t();
                    o4 = ((api.g7.JavaSourceElementFactory$b) o0).a(arg3);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    ((api.U6.ClassDescriptorBase) o0).$init(o1, o2, o3, o4, i5);
                    ((api.e7.LazyJavaClassDescriptor) o8).p = o6;
                    ((api.e7.LazyJavaClassDescriptor) o8).q = o9;
                    ((api.e7.LazyJavaClassDescriptor) o8).r = o7;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o1 = self;
                    o2 = arg3;
                    o10 = api.d7.a.d(o0, o1, o2, i3, i4, o5);
                    ((api.e7.LazyJavaClassDescriptor) o8).s = o10;
                    o0 = ((api.d7.g) o10).a();
                    o0 = ((api.d7.b) o0).h();
                    ((api.b7.JavaResolverCache) o0).e(arg3, self);
                    ((api.h7.g) arg3).I();
                    o0 = api.e7.LazyJavaClassDescriptor$e.$allocate();
                    ((api.e7.LazyJavaClassDescriptor$e) o0).$init(self);
                    o0 = api.m6.h.a(o0);
                    ((api.e7.LazyJavaClassDescriptor) o8).t = o0;
                    i0 = ((api.h7.g) arg3).t();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.R6.ClassKind.ANNOTATION_CLASS;
                    block = 7; continue;
                case 2:
                    i0 = ((api.h7.g) arg3).H();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.R6.ClassKind.INTERFACE;
                    block = 7; continue;
                case 4:
                    i0 = ((api.h7.g) arg3).C();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.R6.ClassKind.ENUM_CLASS;
                    block = 7; continue;
                case 6:
                    o0 = api.R6.ClassKind.CLASS;
                case 7:
                    ((api.e7.LazyJavaClassDescriptor) o8).u = o0;
                    i0 = ((api.h7.g) arg3).t();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 17; continue; }
                case 8:
                    i0 = ((api.h7.g) arg3).C();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 17; continue;
                case 10:
                    o0 = api.R6.Modality.Companion;
                    i3 = ((api.h7.g) arg3).c();
                    i4 = ((api.h7.g) arg3).c();
                    if (i4 != 0) { block = 15; continue; }
                case 11:
                    i4 = ((api.h7.s) arg3).isAbstract();
                    if (i4 != 0) { block = 15; continue; }
                case 12:
                    i4 = ((api.h7.g) arg3).H();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i4 = i1;
                    block = 16; continue;
                case 15:
                    i4 = i2;
                case 16:
                    i5 = ((api.h7.s) arg3).isFinal();
                    i5 = i5 ^ i2;
                    o0 = ((api.R6.Modality$a) o0).a(i3, i4, i5);
                    block = 18; continue;
                case 17:
                    o0 = api.R6.Modality.FINAL;
                case 18:
                    ((api.e7.LazyJavaClassDescriptor) o8).v = o0;
                    o0 = ((api.h7.s) arg3).getVisibility();
                    ((api.e7.LazyJavaClassDescriptor) o8).w = o0;
                    o0 = ((api.h7.g) arg3).m();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    i0 = ((api.h7.s) arg3).l();
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    i0 = i2;
                    block = 22; continue;
                case 21:
                    i0 = i1;
                case 22:
                    ((api.e7.LazyJavaClassDescriptor) o8).x = i0;
                    o0 = api.e7.LazyJavaClassDescriptor$b.$allocate();
                    ((api.e7.LazyJavaClassDescriptor$b) o0).$init(self);
                    ((api.e7.LazyJavaClassDescriptor) o8).y = o0;
                    o11 = api.e7.LazyJavaClassMemberScope.$allocate();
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
                    ((api.e7.LazyJavaClassMemberScope) o0).$init(o1, o2, o3, i4, o5, i6, o7);
                    ((api.e7.LazyJavaClassDescriptor) o8).z = o11;
                    o0 = api.R6.ScopesHolderForClass.e;
                    o1 = ((api.d7.g) o10).e();
                    o2 = ((api.d7.g) o10).a();
                    o2 = ((api.d7.b) o2).k();
                    o2 = ((api.J7.NewKotlinTypeChecker$l) o2).d();
                    o3 = api.e7.LazyJavaClassDescriptor$f.$allocate();
                    ((api.e7.LazyJavaClassDescriptor$f) o3).$init(self);
                    o0 = ((api.R6.ScopesHolderForClass$a) o0).a(self, o1, o2, o3);
                    ((api.e7.LazyJavaClassDescriptor) o8).A = o0;
                    o0 = api.B7.InnerClassesScopeWrapper.$allocate();
                    ((api.B7.InnerClassesScopeWrapper) o0).$init(o11);
                    ((api.e7.LazyJavaClassDescriptor) o8).B = o0;
                    o0 = api.e7.LazyJavaStaticClassScope.$allocate();
                    ((api.e7.LazyJavaStaticClassScope) o0).$init(o10, arg3, self);
                    ((api.e7.LazyJavaClassDescriptor) o8).C = o0;
                    o0 = api.d7.LazyJavaAnnotations$e.a(o10, arg3);
                    ((api.e7.LazyJavaClassDescriptor) o8).D = o0;
                    o0 = ((api.d7.g) o10).e();
                    o1 = api.e7.LazyJavaClassDescriptor$c.$allocate();
                    ((api.e7.LazyJavaClassDescriptor$c) o1).$init(self);
                    o0 = ((api.H7.StorageManager) o0).a(o1);
                    ((api.e7.LazyJavaClassDescriptor) o8).E = o0;
                    return;
            }
        }
    }

    /** <init>(Ld7/g;LR6/m;Lh7/g;LR6/e;ILkotlin/jvm/internal/h;)V */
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
                    ((api.e7.LazyJavaClassDescriptor) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** H0(Le7/f;)LR6/e; */
    public static Object H0(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassDescriptor) arg1).r;
        return arg1;
    }

    /** I0(Le7/f;)Ld7/g; */
    public static Object I0(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassDescriptor) arg1).s;
        return arg1;
    }

    /** J0(Le7/f;)Le7/g; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassDescriptor) arg1).z;
        return arg1;
    }

    /** B0()LB7/h; */
    public static Object B0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).P0();
        return o0;
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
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

    /** G()Z */
    public static int G(Object self) throws Throwable {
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
        int i0 = 0;
        i0 = ((api.e7.LazyJavaClassDescriptor) self).x;
        return i0;
    }

    /** K0(Lb7/g;LR6/e;)Le7/f; */
    public static Object K0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "javaResolverCache";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.e7.LazyJavaClassDescriptor.$allocate();
        o1 = ((api.e7.LazyJavaClassDescriptor) self).s;
        o2 = ((api.d7.g) o1).a();
        arg1 = ((api.d7.b) o2).x(arg1);
        arg1 = api.d7.a.i(o1, arg1);
        o1 = ((api.U6.ClassDescriptorBase) self).b();
        o2 = "getContainingDeclaration(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = ((api.e7.LazyJavaClassDescriptor) self).q;
        ((api.e7.LazyJavaClassDescriptor) o0).$init(arg1, o1, o2, arg2);
        return o0;
    }

    /** L0()Ljava/util/List; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).z;
        o0 = ((api.e7.LazyJavaClassMemberScope) o0).x0();
        o0 = ((api.B6.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** M0()Lh7/g; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).q;
        return o0;
    }

    /** N0()Ljava/util/List; */
    public static Object N0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).t;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** O()LR6/d; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** O0()Ld7/g; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).p;
        return o0;
    }

    /** P()LB7/h; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).C;
        return o0;
    }

    /** P0()Le7/g; */
    public static Object P0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U6.AbstractClassDescriptor) self).$parent$B0();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope";
        api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.e7.LazyJavaClassMemberScope.class);
        return o0;
    }

    /** Q0(LJ7/g;)Le7/g; */
    public static Object Q0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.e7.LazyJavaClassDescriptor) self).A;
        arg1 = ((api.R6.ScopesHolderForClass) o0).c(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.e7.LazyJavaClassMemberScope.class);
        return arg1;
    }

    /** R()LR6/e; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).L0();
        return o0;
    }

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).D;
        return o0;
    }

    /** getVisibility()LR6/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassDescriptor) self).w;
                    o1 = api.R6.DescriptorVisibilities.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.e7.LazyJavaClassDescriptor) self).q;
                    o0 = ((api.h7.g) o0).m();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.a7.JavaDescriptorVisibilities.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    block = 4; continue;
                case 3:
                    o0 = ((api.e7.LazyJavaClassDescriptor) self).w;
                    o0 = api.a7.J.d(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** h()LI7/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).y;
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

    /** j()LR6/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).u;
        return o0;
    }

    /** k()LR6/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).v;
        return o0;
    }

    /** l()Ljava/util/Collection; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassDescriptor) self).v;
                    o1 = api.R6.Modality.SEALED;
                    if (o0 != o1) { block = 9; continue; }
                case 1:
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
                    o0 = api.f7.JavaTypeAttributes$b.b(o2, i3, i4, o5, i6, o7);
                    o1 = ((api.e7.LazyJavaClassDescriptor) self).q;
                    o1 = ((api.h7.g) o1).N();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.h7.j.class);
                    o4 = ((api.e7.LazyJavaClassDescriptor) self).s;
                    o4 = ((api.d7.g) o4).g();
                    o3 = ((api.f7.JavaTypeResolver$d) o4).o(o3, o0);
                    o3 = ((api.I7.KotlinType$G) o3).J0();
                    o3 = ((api.I7.TypeConstructor) o3).q();
                    i4 = (o3 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.R6.ClassDescriptor.class);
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
                    o0 = api.e7.Comparisons$d.$allocate();
                    ((api.e7.Comparisons$d) o0).$init();
                    o0 = api.n6.q.S0(o2, o0);
                    block = 10; continue;
                case 9:
                    o0 = api.n6.q.m();
                case 10:
                    return o0;
            }
        }
    }

    /** n0(LJ7/g;)LB7/h; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassDescriptor) self).Q0(arg1);
        return arg1;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).E;
        o0 = ((api.B6.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Lazy Java class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.y7.DescriptorUtils.m(self);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** w0()LB7/h; */
    public static Object w0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassDescriptor) self).B;
        return o0;
    }

    /** x0()LR6/i0; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
