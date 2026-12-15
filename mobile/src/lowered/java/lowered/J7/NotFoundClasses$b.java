package lowered.J7;

/** NotFoundClasses.kt (J7.K$b) */
public final class NotFoundClasses$b {
    public boolean p;
    /** Ljava/util/List; */
    public Object q;
    /** LA8/l; */
    public Object r;

    /** <init>(Lz8/n;LJ7/m;Li8/f;ZI)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA4 = null;
        int i2 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "storageManager";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o5 = api.J7.SourceElement.a;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.M7.ClassDescriptorBase) o1).$init(o2, o3, o4, o5, i6);
                    ((api.J7.NotFoundClasses$b) self).p = arg4;
                    iA2 = 0;
                    arg2 = null;
                    arg2 = api.z7.l.q(iA2, arg5);
                    arg3 = api.java.util.ArrayList.$allocate();
                    arg4 = 10;
                    arg4 = api.f7.q.x(arg2, arg4);
                    ((api.java.util.ArrayList) arg3).$init(arg4);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    arg4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    oA4 = arg2;
                    oA4 = bridge.Runtime.cast(oA4, api.f7.PrimitiveIterators$I.class);
                    i5 = ((api.f7.PrimitiveIterators$I) oA4).nextInt();
                    oA4 = api.K7.Annotations$g.a;
                    o1 = ((api.K7.Annotations$a$g$a) oA4).b();
                    o3 = api.A8.Variance.INVARIANT;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    arg5 = 84;
                    ((api.java.lang.StringBuilder) oA4).append$3(arg5);
                    ((api.java.lang.StringBuilder) oA4).append(i5);
                    oA4 = ((api.java.lang.StringBuilder) oA4).$toString();
                    o4 = api.i8.Name.j(oA4);
                    i2 = 0;
                    o2 = null;
                    o0 = self;
                    o6 = arg1;
                    oA4 = api.M7.TypeParameterDescriptorImpl.O0(o0, o1, i2, o3, o4, i5, o6);
                    ((api.java.util.Collection) arg3).add(oA4);
                    block = 1; continue;
                case 3:
                    ((api.J7.NotFoundClasses$b) self).q = arg3;
                    arg2 = api.A8.ClassTypeConstructorImpl.$allocate();
                    arg3 = api.J7.h0.d(self);
                    oA4 = api.q8.DescriptorUtils.p(self);
                    oA4 = ((api.J7.ModuleDescriptor) oA4).o();
                    oA4 = ((api.G7.KotlinBuiltIns) oA4).i();
                    oA4 = api.f7.V.c(oA4);
                    ((api.A8.ClassTypeConstructorImpl) arg2).$init(self, arg3, oA4, arg1);
                    ((api.J7.NotFoundClasses$b) self).r = arg2;
                    return;
            }
        }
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

    /** H0()Lt8/h$b; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.t8.MemberScope$b$h$b.b;
        return o0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** I0()LA8/l; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.NotFoundClasses$b) self).r;
        return o0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** J0(LB8/g;)Lt8/h$b; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.t8.MemberScope$b$h$b.b;
        return arg1;
    }

    /** K()Z */
    public static int K(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.J7.NotFoundClasses$b) self).p;
        return i0;
    }

    /** N()LJ7/d; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** O()Lt8/h; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.NotFoundClasses$b) self).H0();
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

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.V.d();
        return o0;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.K7.Annotations$g.a;
        o0 = ((api.K7.Annotations$a$g$a) o0).b();
        return o0;
    }

    /** getVisibility()LJ7/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J7.DescriptorVisibilities.e;
        o1 = "PUBLIC";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** h()LA8/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.NotFoundClasses$b) self).I0();
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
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
        o0 = api.J7.ClassKind.CLASS;
        return o0;
    }

    /** k()LJ7/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.J7.Modality.FINAL;
        return o0;
    }

    /** m()Ljava/util/Collection; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.NotFoundClasses$b) self).q;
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
        o1 = "class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.AbstractClassDescriptor) self).getName();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " (not found)";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u0(LB8/g;)Lt8/h; */
    public static Object u0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.J7.NotFoundClasses$b) self).J0(arg1);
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

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
