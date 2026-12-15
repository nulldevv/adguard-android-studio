package lowered.A8;

/** TypeWithEnhancement.kt (A8.C) */
public final class TypeWithEnhancement$C {
    /** LA8/A; */
    public Object k;
    /** LA8/G; */
    public Object l;

    /** <init>(LA8/A;LA8/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "origin";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "enhancement";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.A8.KotlinType$A) arg1).R0();
        o1 = ((api.A8.KotlinType$A) arg1).S0();
        ((api.A8.KotlinType$A) self).$init(o0, o1);
        ((api.A8.TypeWithEnhancement$C) self).k = arg1;
        ((api.A8.TypeWithEnhancement$C) self).l = arg2;
        return;
    }

    /** G()LA8/G; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.TypeWithEnhancement$C) self).l;
        return o0;
    }

    /** L0(LB8/g;)LA8/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.TypeWithEnhancement$C) self).V0(arg1);
        return arg1;
    }

    /** N0(Z)LA8/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.A8.TypeWithEnhancement$C) self).U0();
        o0 = ((api.A8.KotlinType$w0) o0).N0(arg1);
        o1 = ((api.A8.TypeWithEnhancement$C) self).G();
        o1 = ((api.A8.KotlinType$G) o1).M0();
        oA1 = ((api.A8.KotlinType$w0) o1).N0(arg1);
        oA1 = api.A8.TypeWithEnhancement$v0.d(o0, oA1);
        return oA1;
    }

    /** O0(LB8/g;)LA8/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.TypeWithEnhancement$C) self).V0(arg1);
        return arg1;
    }

    /** P0(LA8/d0;)LA8/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.A8.TypeWithEnhancement$C) self).U0();
        arg1 = ((api.A8.KotlinType$w0) o0).P0(arg1);
        o0 = ((api.A8.TypeWithEnhancement$C) self).G();
        arg1 = api.A8.TypeWithEnhancement$v0.d(arg1, o0);
        return arg1;
    }

    /** Q0()LA8/O; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.TypeWithEnhancement$C) self).U0();
        o0 = ((api.A8.KotlinType$A) o0).Q0();
        return o0;
    }

    /** T0(Ll8/c;Ll8/f;)Ljava/lang/String; */
    public static Object T0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "renderer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.l8.DescriptorRenderer$f) arg2).f();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.A8.TypeWithEnhancement$C) self).G();
                    arg1 = ((api.l8.c) arg1).w(arg2);
                    return arg1;
                case 2:
                    o0 = ((api.A8.TypeWithEnhancement$C) self).U0();
                    arg1 = ((api.A8.KotlinType$A) o0).T0(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** U0()LA8/A; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.TypeWithEnhancement$C) self).k;
        return o0;
    }

    /** V0(LB8/g;)LA8/C; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.A8.TypeWithEnhancement$C.$allocate();
        o1 = ((api.A8.TypeWithEnhancement$C) self).U0();
        o1 = ((api.B8.KotlinTypeRefiner$g) arg1).h(o1);
        o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$A.class);
        o2 = ((api.A8.TypeWithEnhancement$C) self).G();
        arg1 = ((api.B8.KotlinTypeRefiner$g) arg1).h(o2);
        ((api.A8.TypeWithEnhancement$C) o0).$init(o1, arg1);
        return o0;
    }

    /** getOrigin()LA8/w0; */
    public static Object getOrigin(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.TypeWithEnhancement$C) self).U0();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[@EnhancedForWarnings(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.A8.TypeWithEnhancement$C) self).G();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")] ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.A8.TypeWithEnhancement$C) self).U0();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
