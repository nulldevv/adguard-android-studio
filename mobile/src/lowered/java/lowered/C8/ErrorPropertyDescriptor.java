package lowered.C8;

/** ErrorPropertyDescriptor.kt (C8.e) */
public final class ErrorPropertyDescriptor {
    /** LM7/C; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i5 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i18 = 0, i19 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.C8.ErrorUtils.a;
        o1 = ((api.C8.ErrorUtils) o0).h();
        o2 = api.K7.Annotations$g.a;
        o2 = ((api.K7.Annotations$a$g$a) o2).b();
        o3 = api.J7.Modality.OPEN;
        o4 = api.J7.DescriptorVisibilities.e;
        o5 = api.C8.ErrorEntity.ERROR_PROPERTY;
        o5 = ((api.C8.ErrorEntity) o5).getDebugText();
        o6 = api.i8.Name.m(o5);
        o7 = api.J7.CallableMemberDescriptor$a.DECLARATION;
        o8 = api.J7.SourceElement.a;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i5 = 1;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        o1 = api.M7.PropertyDescriptorImpl.L0(o1, o2, o3, o4, i5, o6, o7, o8, i9, i10, i11, i12, i13, i14);
        o16 = ((api.C8.ErrorUtils) o0).k();
        o17 = api.f7.q.m();
        i19 = 0;
        o19 = null;
        o20 = api.f7.q.m();
        i18 = 0;
        o18 = null;
        o15 = o1;
        ((api.M7.PropertyDescriptorImpl) o15).Y0(o16, o17, o18, o19, o20);
        o0 = self;
        ((api.C8.ErrorPropertyDescriptor) o0).e = o1;
        return;
    }

    /** C0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/b; */
    public static Object C0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        i5 = arg5;
        arg1 = ((api.M7.PropertyDescriptorImpl) o0).K0(o1, o2, o3, o4, i5);
        return arg1;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.VariableDescriptorImpl) o0).E();
        return i0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.PropertyDescriptorImpl) o0).J();
        return i0;
    }

    /** L()Z */
    public static int L(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.PropertyDescriptorImpl) o0).L();
        return i0;
    }

    /** T()Lo8/g; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.VariableDescriptorWithInitializerImpl) o0).T();
        return o0;
    }

    /** Z()LJ7/Y; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).Z();
        return o0;
    }

    /** a()LJ7/V; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).a();
        return o0;
    }

    /** a()LJ7/a; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).a();
        return o0;
    }

    /** a()LJ7/b; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).a();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).a();
        return o0;
    }

    /** b()LJ7/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.DeclarationDescriptorNonRootImpl) o0).b();
        return o0;
    }

    /** c(LA8/q0;)LJ7/V; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "substitutor";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        arg1 = ((api.M7.PropertyDescriptorImpl) o0).c(arg1);
        return arg1;
    }

    /** c(LA8/q0;)LJ7/n; */
    public static Object c$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.C8.ErrorPropertyDescriptor) self).c(arg1);
        return arg1;
    }

    /** c0()Z */
    public static int c0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.VariableDescriptorWithInitializerImpl) o0).c0();
        return i0;
    }

    /** e()Ljava/util/Collection; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).e();
        return o0;
    }

    /** e0()LJ7/Y; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).e0();
        return o0;
    }

    /** f0()LJ7/w; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).f0();
        return o0;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.K7.AnnotatedImpl) o0).getAnnotations();
        o1 = "<get-annotations>(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** getGetter()LJ7/W; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).O0();
        return o0;
    }

    /** getName()Li8/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.DeclarationDescriptorImpl) o0).getName();
        return o0;
    }

    /** getReturnType()LA8/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).getReturnType();
        return o0;
    }

    /** getSetter()LJ7/X; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).getSetter();
        return o0;
    }

    /** getSource()LJ7/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.DeclarationDescriptorNonRootImpl) o0).getSource();
        return o0;
    }

    /** getType()LA8/G; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.VariableDescriptorImpl) o0).getType();
        return o0;
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).getTypeParameters();
        return o0;
    }

    /** getVisibility()LJ7/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).getVisibility();
        return o0;
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.VariableDescriptorImpl) o0).i();
        return o0;
    }

    /** i0()LJ7/w; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).i0();
        return o0;
    }

    /** isConst()Z */
    public static int isConst(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.PropertyDescriptorImpl) o0).isConst();
        return i0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.PropertyDescriptorImpl) o0).isExternal();
        return i0;
    }

    /** j()LJ7/b$a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).j();
        return o0;
    }

    /** j0()Ljava/util/List; */
    public static Object j0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).j0();
        return o0;
    }

    /** k()LJ7/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).k();
        return o0;
    }

    /** k0()Z */
    public static int k0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.PropertyDescriptorImpl) o0).k0();
        return i0;
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        arg1 = ((api.M7.PropertyDescriptorImpl) o0).p0(arg1, arg2);
        return arg1;
    }

    /** r0(Ljava/util/Collection;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "overriddenDescriptors";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        ((api.M7.PropertyDescriptorImpl) o0).r0(arg1);
        return;
    }

    /** u()Ljava/util/List; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        o0 = ((api.M7.PropertyDescriptorImpl) o0).u();
        return o0;
    }

    /** v(LJ7/a$a;)Ljava/lang/Object; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        arg1 = ((api.M7.PropertyDescriptorImpl) o0).v(arg1);
        return arg1;
    }

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C8.ErrorPropertyDescriptor) self).e;
        i0 = ((api.M7.PropertyDescriptorImpl) o0).y0();
        return i0;
    }
}
