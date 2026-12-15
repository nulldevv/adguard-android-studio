package lowered.H7;

/** FunctionClassDescriptor.kt (H7.b) */
public final class FunctionClassDescriptor {
    /** LH7/b$a; */
    public static Object u;
    /** Li8/b; */
    public static Object v;
    /** Li8/b; */
    public static Object w;
    /** Lz8/n; */
    public Object m;
    /** LJ7/L; */
    public Object n;
    /** LH7/f; */
    public Object o;
    public int p;
    /** LH7/b$b; */
    public Object q;
    /** LH7/d; */
    public Object r;
    /** Ljava/util/List; */
    public Object s;
    /** LH7/c; */
    public Object t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.H7.FunctionClassDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H7.FunctionClassDescriptor$a) o0).$init(o1);
        api.H7.FunctionClassDescriptor.u = o0;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.G7.StandardNames.y;
        o2 = "Function";
        o2 = api.i8.Name.j(o2);
        ((api.i8.ClassId) o0).$init(o1, o2);
        api.H7.FunctionClassDescriptor.v = o0;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.G7.StandardNames.v;
        o2 = "KFunction";
        o2 = api.i8.Name.j(o2);
        ((api.i8.ClassId) o0).$init(o1, o2);
        api.H7.FunctionClassDescriptor.w = o0;
        return;
    }

    /** <init>(Lz8/n;LJ7/L;LH7/f;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "storageManager";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "containingDeclaration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "functionTypeKind";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.H7.FunctionTypeKind) arg3).c(arg4);
                    ((api.M7.AbstractClassDescriptor) self).$init(arg1, o0);
                    ((api.H7.FunctionClassDescriptor) self).m = arg1;
                    ((api.H7.FunctionClassDescriptor) self).n = arg2;
                    ((api.H7.FunctionClassDescriptor) self).o = arg3;
                    ((api.H7.FunctionClassDescriptor) self).p = arg4;
                    arg2 = api.H7.FunctionClassDescriptor$b.$allocate();
                    ((api.H7.FunctionClassDescriptor$b) arg2).$init(self);
                    ((api.H7.FunctionClassDescriptor) self).q = arg2;
                    arg2 = api.H7.FunctionClassScope.$allocate();
                    ((api.H7.FunctionClassScope) arg2).$init(arg1, self);
                    ((api.H7.FunctionClassDescriptor) self).r = arg2;
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    arg2 = api.z7.PrimitiveRanges$h.$allocate();
                    iA3 = 1;
                    ((api.z7.PrimitiveRanges$h) arg2).$init(iA3, arg4);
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
                    arg4 = ((api.f7.PrimitiveIterators$I) oA4).nextInt();
                    o0 = api.A8.Variance.IN_VARIANCE;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 80;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    ((api.java.lang.StringBuilder) o1).append(arg4);
                    oA4 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.H7.FunctionClassDescriptor.H0(arg1, self, o0, oA4);
                    oA4 = api.e7.Unit.a;
                    ((api.java.util.Collection) arg3).add(oA4);
                    block = 1; continue;
                case 3:
                    arg2 = api.A8.Variance.OUT_VARIANCE;
                    arg3 = "R";
                    api.H7.FunctionClassDescriptor.H0(arg1, self, arg2, arg3);
                    arg1 = api.f7.q.Z0(arg1);
                    ((api.H7.FunctionClassDescriptor) self).s = arg1;
                    arg1 = api.H7.FunctionClassKind.Companion;
                    arg2 = ((api.H7.FunctionClassDescriptor) self).o;
                    arg1 = ((api.H7.FunctionClassKind$a) arg1).a(arg2);
                    ((api.H7.FunctionClassDescriptor) self).t = arg1;
                    return;
            }
        }
    }

    /** H0(Ljava/util/ArrayList;LH7/b;LA8/x0;Ljava/lang/String;)V */
    public static void H0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i6 = 0;
        o0 = api.K7.Annotations$g.a;
        o2 = ((api.K7.Annotations$a$g$a) o0).b();
        o5 = api.i8.Name.j(arg4);
        i6 = ((api.java.util.ArrayList) arg1).size();
        o7 = ((api.H7.FunctionClassDescriptor) arg2).m;
        i3 = 0;
        o3 = null;
        o1 = arg2;
        o4 = arg3;
        arg2 = api.M7.TypeParameterDescriptorImpl.O0(o1, o2, i3, o4, o5, i6, o7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** I0(LH7/b;)LJ7/L; */
    public static Object I0(Object arg1) throws Throwable {
        arg1 = ((api.H7.FunctionClassDescriptor) arg1).n;
        return arg1;
    }

    /** J0()Li8/b; */
    public static Object J0() throws Throwable {
        Object o0 = null;
        o0 = api.H7.FunctionClassDescriptor.v;
        return o0;
    }

    /** K0()Li8/b; */
    public static Object K0() throws Throwable {
        Object o0 = null;
        o0 = api.H7.FunctionClassDescriptor.w;
        return o0;
    }

    /** L0(LH7/b;)Ljava/util/List; */
    public static Object L0(Object arg1) throws Throwable {
        arg1 = ((api.H7.FunctionClassDescriptor) arg1).s;
        return arg1;
    }

    /** M0(LH7/b;)Lz8/n; */
    public static Object M0(Object arg1) throws Throwable {
        arg1 = ((api.H7.FunctionClassDescriptor) arg1).m;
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
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** N()LJ7/d; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).V0();
        o0 = bridge.Runtime.cast(o0, api.J7.ClassConstructorDescriptor.class);
        return o0;
    }

    /** N0()I */
    public static int N0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.H7.FunctionClassDescriptor) self).p;
        return i0;
    }

    /** O()Lt8/h; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).T0();
        return o0;
    }

    /** O0()Ljava/lang/Void; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** P0()Ljava/util/List; */
    public static Object P0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** Q()LJ7/e; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).O0();
        o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
        return o0;
    }

    /** Q0()LJ7/L; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).n;
        return o0;
    }

    /** R0()LH7/f; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).o;
        return o0;
    }

    /** S0()Ljava/util/List; */
    public static Object S0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** T0()Lt8/h$b; */
    public static Object T0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.t8.MemberScope$b$h$b.b;
        return o0;
    }

    /** U0(LB8/g;)LH7/d; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.H7.FunctionClassDescriptor) self).r;
        return arg1;
    }

    /** V0()Ljava/lang/Void; */
    public static Object V0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** b()LJ7/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).Q0();
        return o0;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).P0();
        return o0;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.K7.Annotations$g.a;
        o0 = ((api.K7.Annotations$a$g$a) o0).b();
        return o0;
    }

    /** getSource()LJ7/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J7.SourceElement.a;
        o1 = "NO_SOURCE";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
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
        o0 = ((api.H7.FunctionClassDescriptor) self).q;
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
        o0 = api.J7.ClassKind.INTERFACE;
        return o0;
    }

    /** k()LJ7/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.J7.Modality.ABSTRACT;
        return o0;
    }

    /** m()Ljava/util/Collection; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).S0();
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H7.FunctionClassDescriptor) self).s;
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
        o0 = ((api.M7.AbstractClassDescriptor) self).getName();
        o0 = ((api.i8.Name) o0).d();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** u0(LB8/g;)Lt8/h; */
    public static Object u0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.H7.FunctionClassDescriptor) self).U0(arg1);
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
