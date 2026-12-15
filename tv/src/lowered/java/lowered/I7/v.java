package lowered.I7;

/** dynamicTypes.kt (I7.v) */
public final class v {
    /** LI7/d0; */
    public Object k;

    /** <init>(LO6/h;LI7/d0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "builtIns";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.O6.KotlinBuiltIns) arg1).H();
        o1 = "getNothingType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        arg1 = ((api.O6.KotlinBuiltIns) arg1).I();
        o1 = "getNullableAnyType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
        ((api.I7.KotlinType$A) self).$init(o0, arg1);
        ((api.I7.v) self).k = arg2;
        return;
    }

    /** I0()LI7/d0; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.v) self).k;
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

    /** L0(LJ7/g;)LI7/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I7.v) self).V0(arg1);
        return arg1;
    }

    /** N0(Z)LI7/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.I7.v) self).U0(arg1);
        return oA1;
    }

    /** O0(LJ7/g;)LI7/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I7.v) self).V0(arg1);
        return arg1;
    }

    /** P0(LI7/d0;)LI7/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I7.v) self).W0(arg1);
        return arg1;
    }

    /** Q0()LI7/O; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.KotlinType$A) self).S0();
        return o0;
    }

    /** T0(Lt7/c;Lt7/f;)Ljava/lang/String; */
    public static Object T0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "renderer";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "options";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = "dynamic";
        return arg1;
    }

    /** U0(Z)LI7/v; */
    public static Object U0(Object self, int arg1) throws Throwable {
        return self;
    }

    /** V0(LJ7/g;)LI7/v; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return self;
    }

    /** W0(LI7/d0;)LI7/v; */
    public static Object W0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.I7.v.$allocate();
        o1 = ((api.I7.v) self).Q0();
        o1 = api.N7.TypeUtils.i(o1);
        ((api.I7.v) o0).$init(o1, arg1);
        return o0;
    }
}
