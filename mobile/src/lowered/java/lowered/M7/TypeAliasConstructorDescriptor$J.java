package lowered.M7;

/** TypeAliasConstructorDescriptor.kt (M7.J) */
public final class TypeAliasConstructorDescriptor$J {
    /** LM7/J$a; */
    public static Object P;
    /** [LA7/k; */
    public static Object[] Q;
    /** Lz8/n; */
    public Object L;
    /** LJ7/f0; */
    public Object M;
    /** Lz8/j; */
    public Object N;
    /** LJ7/d; */
    public Object O;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.M7.TypeAliasConstructorDescriptor$J.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "withDispatchReceiver";
        o3 = "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.A7.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.M7.TypeAliasConstructorDescriptor$J.Q = o1;
        o0 = api.M7.TypeAliasConstructorDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M7.TypeAliasConstructorDescriptor$a) o0).$init(o1);
        api.M7.TypeAliasConstructorDescriptor$J.P = o0;
        return;
    }

    /** <init>(Lz8/n;LJ7/f0;LJ7/d;LM7/I;LK7/g;LJ7/b$a;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA2 = 0;
        o4 = api.i8.SpecialNames.i;
        o0 = self;
        o1 = arg2;
        o2 = arg4;
        o3 = arg5;
        o5 = arg6;
        o6 = arg7;
        ((api.M7.FunctionDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.M7.TypeAliasConstructorDescriptor$J) self).L = arg1;
        ((api.M7.TypeAliasConstructorDescriptor$J) self).M = arg2;
        arg2 = ((api.M7.TypeAliasConstructorDescriptor$J) self).l1();
        iA2 = ((api.J7.MemberDescriptor) arg2).y0();
        ((api.M7.FunctionDescriptorImpl) self).S0(iA2);
        arg2 = api.M7.TypeAliasConstructorDescriptor$b.$allocate();
        ((api.M7.TypeAliasConstructorDescriptor$b) arg2).$init(self, arg3);
        arg1 = ((api.z8.StorageManager) arg1).a(arg2);
        ((api.M7.TypeAliasConstructorDescriptor$J) self).N = arg1;
        ((api.M7.TypeAliasConstructorDescriptor$J) self).O = arg3;
        return;
    }

    /** <init>(Lz8/n;LJ7/f0;LJ7/d;LM7/I;LK7/g;LJ7/b$a;LJ7/b0;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.M7.TypeAliasConstructorDescriptor$J) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** A0()LJ7/p; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** C0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/b; */
    public static Object C0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** H0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/y; */
    public static Object H0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).i1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** a()LJ7/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** a()LJ7/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** a()LJ7/y; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** b()LJ7/i; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).j1();
        return o0;
    }

    /** b()LJ7/m; */
    public static Object b$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).j1();
        return o0;
    }

    /** b0()Lz8/n; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).L;
        return o0;
    }

    /** c(LA8/q0;)LJ7/l; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).m1(arg1);
        return arg1;
    }

    /** c(LA8/q0;)LJ7/n; */
    public static Object c$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).m1(arg1);
        return arg1;
    }

    /** c(LA8/q0;)LJ7/y; */
    public static Object c$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).m1(arg1);
        return arg1;
    }

    /** getReturnType()LA8/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).$parent$getReturnType();
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        return o0;
    }

    /** h0()LJ7/d; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).O;
        return o0;
    }

    /** h1(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LM7/I; */
    public static Object h1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "modality";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "visibility";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "kind";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = ((api.M7.FunctionDescriptorImpl) self).s();
        arg1 = ((api.J7.FunctionDescriptor$a) o0).j(arg1);
        arg1 = ((api.J7.FunctionDescriptor$a) arg1).q(arg2);
        arg1 = ((api.J7.FunctionDescriptor$a) arg1).k(arg3);
        arg1 = ((api.J7.FunctionDescriptor$a) arg1).g(arg4);
        arg1 = ((api.J7.FunctionDescriptor$a) arg1).i(arg5);
        arg1 = ((api.J7.FunctionDescriptor$a) arg1).build();
        arg2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.M7.TypeAliasConstructorDescriptor$I.class);
        return arg1;
    }

    /** i1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/J; */
    public static Object i1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "newOwner";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg1 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg1);
                    arg1 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, arg1);
                    o6 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    if (arg3 == o6) { block = 2; continue; }
                case 1:
                    arg1 = api.J7.CallableMemberDescriptor$a.SYNTHESIZED;
                case 2:
                    arg1 = api.M7.TypeAliasConstructorDescriptor$J.$allocate();
                    o1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).L;
                    o2 = ((api.M7.TypeAliasConstructorDescriptor$J) self).l1();
                    o3 = ((api.M7.TypeAliasConstructorDescriptor$J) self).h0();
                    o0 = arg1;
                    o4 = self;
                    o5 = arg5;
                    o7 = arg6;
                    ((api.M7.TypeAliasConstructorDescriptor$J) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** j1()LJ7/f0; */
    public static Object j1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).l1();
        return o0;
    }

    /** k1()LM7/I; */
    public static Object k1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).$parent$a();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.M7.TypeAliasConstructorDescriptor$I.class);
        return o0;
    }

    /** l1()LJ7/f0; */
    public static Object l1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).M;
        return o0;
    }

    /** m1(LA8/q0;)LM7/I; */
    public static Object m1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "substitutor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M7.FunctionDescriptorImpl) self).$parent$c(arg1);
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.M7.TypeAliasConstructorDescriptor$J.class);
                    o0 = ((api.M7.TypeAliasConstructorDescriptor$J) arg1).getReturnType();
                    o0 = api.A8.TypeSubstitutor.f(o0);
                    o1 = "create(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.M7.TypeAliasConstructorDescriptor$J) self).h0();
                    o1 = ((api.J7.ClassConstructorDescriptor) o1).a();
                    o0 = ((api.J7.ClassConstructorDescriptor) o1).c(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    ((api.M7.TypeAliasConstructorDescriptor$J) arg1).O = o0;
                    return arg1;
            }
        }
    }

    /** y()Z */
    public static int y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).h0();
        i0 = ((api.J7.ConstructorDescriptor) o0).y();
        return i0;
    }

    /** z()LJ7/e; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M7.TypeAliasConstructorDescriptor$J) self).h0();
        o0 = ((api.J7.ConstructorDescriptor) o0).z();
        o1 = "getConstructedClass(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }
}
