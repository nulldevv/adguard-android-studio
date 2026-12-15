package lowered.A8;

/** dynamicTypes.kt (A8.v) */
public final class v {
    /** LA8/d0; */
    public Object k;

    /** <init>(LG7/h;LA8/d0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "builtIns";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.G7.KotlinBuiltIns) arg1).H();
        o1 = "getNothingType(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        arg1 = ((api.G7.KotlinBuiltIns) arg1).I();
        o1 = "getNullableAnyType(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        ((api.A8.KotlinType$A) self).$init(o0, arg1);
        ((api.A8.v) self).k = arg2;
        return;
    }

    /** I0()LA8/d0; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.v) self).k;
        return o0;
    }

    /** K0()Z */
    public static int K0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** L0(LB8/g;)LA8/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.v) self).V0(arg1);
        return arg1;
    }

    /** N0(Z)LA8/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.A8.v) self).U0(arg1);
        return oA1;
    }

    /** O0(LB8/g;)LA8/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.v) self).V0(arg1);
        return arg1;
    }

    /** P0(LA8/d0;)LA8/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.v) self).W0(arg1);
        return arg1;
    }

    /** Q0()LA8/O; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.KotlinType$A) self).S0();
        return o0;
    }

    /** T0(Ll8/c;Ll8/f;)Ljava/lang/String; */
    public static Object T0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "renderer";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "dynamic";
        return arg1;
    }

    /** U0(Z)LA8/v; */
    public static Object U0(Object self, int arg1) throws Throwable {
        return self;
    }

    /** V0(LB8/g;)LA8/v; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        return self;
    }

    /** W0(LA8/d0;)LA8/v; */
    public static Object W0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.A8.v.$allocate();
        o1 = ((api.A8.v) self).Q0();
        o1 = api.F8.TypeUtils.i(o1);
        ((api.A8.v) o0).$init(o1, arg1);
        return o0;
    }
}
