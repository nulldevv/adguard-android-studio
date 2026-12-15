package lowered.U6;

/** TypeAliasConstructorDescriptor.kt (U6.J) */
public final class TypeAliasConstructorDescriptor$J {
    /** LU6/J$a; */
    public static Object P;
    /** [LI6/k; */
    public static Object[] Q;
    /** LH7/n; */
    public Object L;
    /** LR6/f0; */
    public Object M;
    /** LH7/j; */
    public Object N;
    /** LR6/d; */
    public Object O;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.U6.TypeAliasConstructorDescriptor$J.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "withDispatchReceiver";
        o3 = "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.I6.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.U6.TypeAliasConstructorDescriptor$J.Q = o1;
        o0 = api.U6.TypeAliasConstructorDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.U6.TypeAliasConstructorDescriptor$a) o0).$init(o1);
        api.U6.TypeAliasConstructorDescriptor$J.P = o0;
        return;
    }

    /** <init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA2 = 0;
        o4 = api.q7.SpecialNames.i;
        o0 = self;
        o1 = arg2;
        o2 = arg4;
        o3 = arg5;
        o5 = arg6;
        o6 = arg7;
        ((api.U6.FunctionDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.U6.TypeAliasConstructorDescriptor$J) self).L = arg1;
        ((api.U6.TypeAliasConstructorDescriptor$J) self).M = arg2;
        arg2 = ((api.U6.TypeAliasConstructorDescriptor$J) self).l1();
        iA2 = ((api.R6.MemberDescriptor) arg2).C0();
        ((api.U6.FunctionDescriptorImpl) self).S0(iA2);
        arg2 = api.U6.TypeAliasConstructorDescriptor$b.$allocate();
        ((api.U6.TypeAliasConstructorDescriptor$b) arg2).$init(self, arg3);
        arg1 = ((api.H7.StorageManager) arg1).d(arg2);
        ((api.U6.TypeAliasConstructorDescriptor$J) self).N = arg1;
        ((api.U6.TypeAliasConstructorDescriptor$J) self).O = arg3;
        return;
    }

    /** <init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.U6.TypeAliasConstructorDescriptor$J) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** H0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/y; */
    public static Object H0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** I0(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).i1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** a()LR6/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** a()LR6/y; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }

    /** b()LR6/i; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).j1();
        return o0;
    }

    /** b()LR6/m; */
    public static Object b$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).j1();
        return o0;
    }

    /** c(LI7/q0;)LR6/l; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).m1(arg1);
        return arg1;
    }

    /** c(LI7/q0;)LR6/n; */
    public static Object c$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).m1(arg1);
        return arg1;
    }

    /** c(LI7/q0;)LR6/y; */
    public static Object c$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).m1(arg1);
        return arg1;
    }

    /** e0()LH7/n; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).L;
        return o0;
    }

    /** getReturnType()LI7/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl) self).$parent$getReturnType();
        api.kotlin.jvm.internal.Intrinsics.c(o0);
        return o0;
    }

    /** h1(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LU6/I; */
    public static Object h1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "modality";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "visibility";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "kind";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = ((api.U6.FunctionDescriptorImpl) self).s();
        arg1 = ((api.R6.FunctionDescriptor$a) o0).m(arg1);
        arg1 = ((api.R6.FunctionDescriptor$a) arg1).e(arg2);
        arg1 = ((api.R6.FunctionDescriptor$a) arg1).c(arg3);
        arg1 = ((api.R6.FunctionDescriptor$a) arg1).r(arg4);
        arg1 = ((api.R6.FunctionDescriptor$a) arg1).l(arg5);
        arg1 = ((api.R6.FunctionDescriptor$a) arg1).build();
        arg2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor";
        api.kotlin.jvm.internal.Intrinsics.d(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.U6.TypeAliasConstructorDescriptor$I.class);
        return arg1;
    }

    /** i1(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/J; */
    public static Object i1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "newOwner";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
                    arg1 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, arg1);
                    arg1 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(arg6, arg1);
                    o6 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    if (arg3 == o6) { block = 2; continue; }
                case 1:
                    arg1 = api.R6.CallableMemberDescriptor$a.SYNTHESIZED;
                case 2:
                    arg1 = api.U6.TypeAliasConstructorDescriptor$J.$allocate();
                    o1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).L;
                    o2 = ((api.U6.TypeAliasConstructorDescriptor$J) self).l1();
                    o3 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k0();
                    o0 = arg1;
                    o4 = self;
                    o5 = arg5;
                    o7 = arg6;
                    ((api.U6.TypeAliasConstructorDescriptor$J) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** j1()LR6/f0; */
    public static Object j1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).l1();
        return o0;
    }

    /** k0()LR6/d; */
    public static Object k0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).O;
        return o0;
    }

    /** k1()LU6/I; */
    public static Object k1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U6.FunctionDescriptorImpl) self).$parent$a();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor";
        api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.U6.TypeAliasConstructorDescriptor$I.class);
        return o0;
    }

    /** l1()LR6/f0; */
    public static Object l1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).M;
        return o0;
    }

    /** m1(LI7/q0;)LU6/I; */
    public static Object m1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "substitutor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.U6.FunctionDescriptorImpl) self).$parent$c(arg1);
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.U6.TypeAliasConstructorDescriptor$J.class);
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$J) arg1).getReturnType();
                    o0 = api.I7.TypeSubstitutor.f(o0);
                    o1 = "create(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k0();
                    o1 = ((api.R6.ClassConstructorDescriptor) o1).a();
                    o0 = ((api.R6.ClassConstructorDescriptor) o1).c(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    ((api.U6.TypeAliasConstructorDescriptor$J) arg1).O = o0;
                    return arg1;
            }
        }
    }

    /** t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b; */
    public static Object t0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.U6.TypeAliasConstructorDescriptor$J) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** x()Z */
    public static int x(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k0();
        i0 = ((api.R6.ConstructorDescriptor) o0).x();
        return i0;
    }

    /** y()LR6/e; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k0();
        o0 = ((api.R6.ConstructorDescriptor) o0).y();
        o1 = "getConstructedClass(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$J) self).k1();
        return o0;
    }
}
