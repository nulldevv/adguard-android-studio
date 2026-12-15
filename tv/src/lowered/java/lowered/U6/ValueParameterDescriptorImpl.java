package lowered.U6;

/** ValueParameterDescriptorImpl.kt (U6.L) */
public final class ValueParameterDescriptorImpl {
    /** LU6/L$a; */
    public static Object s;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    /** LI7/G; */
    public Object q;
    /** LR6/k0; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.U6.ValueParameterDescriptorImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.U6.ValueParameterDescriptorImpl$a) o0).$init(o1);
        api.U6.ValueParameterDescriptorImpl.s = o0;
        return;
    }

    /** <init>(LR6/a;LR6/k0;ILS6/g;Lq7/f;LI7/G;ZZZLI7/G;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o0 = "containingDeclaration";
                    o1 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "annotations";
                    o2 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = "name";
                    o3 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = "outType";
                    o4 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
                    o0 = "source";
                    o5 = arg11;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    o0 = self;
                    ((api.U6.VariableDescriptorImpl) o0).$init(o1, o2, o3, o4, o5);
                    i0 = arg3;
                    ((api.U6.ValueParameterDescriptorImpl) o6).m = i0;
                    i0 = arg7;
                    ((api.U6.ValueParameterDescriptorImpl) o6).n = i0;
                    i0 = arg8;
                    ((api.U6.ValueParameterDescriptorImpl) o6).o = i0;
                    i0 = arg9;
                    ((api.U6.ValueParameterDescriptorImpl) o6).p = i0;
                    o0 = arg10;
                    ((api.U6.ValueParameterDescriptorImpl) o6).q = o0;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = o6;
                    block = 3; continue;
                case 2:
                    o0 = arg2;
                case 3:
                    ((api.U6.ValueParameterDescriptorImpl) o6).r = o0;
                    return;
            }
        }
    }

    /** H0(LR6/a;LR6/k0;ILS6/g;Lq7/f;LI7/G;ZZZLI7/G;LR6/b0;LB6/a;)LU6/L; */
    public static Object H0(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null;
        int i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.U6.ValueParameterDescriptorImpl.s;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        i7 = arg7;
        i8 = arg8;
        i9 = arg9;
        o10 = arg10;
        o11 = arg11;
        o12 = arg12;
        o0 = ((api.U6.ValueParameterDescriptorImpl$a) o0).a(o1, o2, i3, o4, o5, o6, i7, i8, i9, o10, o11, o12);
        return o0;
    }

    /** I0()Ljava/lang/Void; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** J0(LI7/q0;)LR6/k0; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "substitutor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    iA1 = ((api.I7.TypeSubstitutor) arg1).k();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "visitor";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).k(self, arg2);
        return arg1;
    }

    /** U()Lw7/g; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ValueParameterDescriptorImpl) self).I0();
        o0 = bridge.Runtime.cast(o0, api.w7.g.class);
        return o0;
    }

    /** V()Z */
    public static int V(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.ValueParameterDescriptorImpl) self).p;
        return i0;
    }

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.ValueParameterDescriptorImpl) self).o;
        return i0;
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ValueParameterDescriptorImpl) self).a();
        return o0;
    }

    /** a()LR6/k0; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ValueParameterDescriptorImpl) self).r;
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.R6.ValueParameterDescriptor) o0).a();
                case 3:
                    return o0;
            }
        }
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ValueParameterDescriptorImpl) self).a();
        return o0;
    }

    /** b()LR6/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U6.DeclarationDescriptorNonRootImpl) self).$parent$b();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor";
        api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.R6.CallableDescriptor.class);
        return o0;
    }

    /** b()LR6/m; */
    public static Object b$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ValueParameterDescriptorImpl) self).b();
        return o0;
    }

    /** c(LI7/q0;)LR6/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.ValueParameterDescriptorImpl) self).J0(arg1);
        return arg1;
    }

    /** c0(LR6/a;Lq7/f;I)LR6/k0; */
    public static Object c0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null;
        int i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "newOwner";
        o2 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "newName";
        o6 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.U6.ValueParameterDescriptorImpl.$allocate();
        o5 = ((api.S6.AnnotatedImpl) self).getAnnotations();
        o1 = "<get-annotations>(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o5, o1);
        o7 = ((api.U6.VariableDescriptorImpl) self).getType();
        o1 = "getType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o7, o1);
        i8 = ((api.U6.ValueParameterDescriptorImpl) self).q0();
        i9 = ((api.U6.ValueParameterDescriptorImpl) self).Y();
        i10 = ((api.U6.ValueParameterDescriptorImpl) self).V();
        o11 = ((api.U6.ValueParameterDescriptorImpl) self).g0();
        o12 = api.R6.SourceElement.a;
        o1 = "NO_SOURCE";
        api.kotlin.jvm.internal.Intrinsics.e(o12, o1);
        i3 = 0;
        o3 = null;
        o1 = o0;
        i4 = arg3;
        ((api.U6.ValueParameterDescriptorImpl) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12);
        return o0;
    }

    /** e()Ljava/util/Collection; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ValueParameterDescriptorImpl) self).b();
                    o0 = ((api.R6.CallableDescriptor) o0).e();
                    o1 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.CallableDescriptor.class);
                    o2 = ((api.R6.CallableDescriptor) o2).i();
                    i3 = ((api.U6.ValueParameterDescriptorImpl) self).f();
                    o2 = ((api.java.util.List) o2).get(i3);
                    o2 = bridge.Runtime.cast(o2, api.R6.ValueParameterDescriptor.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.ValueParameterDescriptorImpl) self).m;
        return i0;
    }

    /** f0()Z */
    public static int f0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** g0()LI7/G; */
    public static Object g0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ValueParameterDescriptorImpl) self).q;
        return o0;
    }

    /** getVisibility()LR6/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.R6.DescriptorVisibilities.f;
        o1 = "LOCAL";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** q0()Z */
    public static int q0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U6.ValueParameterDescriptorImpl) self).n;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.U6.ValueParameterDescriptorImpl) self).b();
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.R6.CallableMemberDescriptor.class);
                    o0 = ((api.R6.CallableMemberDescriptor) o0).j();
                    i0 = ((api.R6.CallableMemberDescriptor$a) o0).isReal();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ValueParameterDescriptorImpl) self).a();
        return o0;
    }
}
