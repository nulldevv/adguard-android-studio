package lowered.I7;

/** TypeWithEnhancement.kt (I7.C) */
public final class TypeWithEnhancement$C {
    /** LI7/A; */
    public Object k;
    /** LI7/G; */
    public Object l;

    /** <init>(LI7/A;LI7/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "origin";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "enhancement";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.I7.KotlinType$A) arg1).R0();
        o1 = ((api.I7.KotlinType$A) arg1).S0();
        ((api.I7.KotlinType$A) self).$init(o0, o1);
        ((api.I7.TypeWithEnhancement$C) self).k = arg1;
        ((api.I7.TypeWithEnhancement$C) self).l = arg2;
        return;
    }

    /** E()LI7/G; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.TypeWithEnhancement$C) self).l;
        return o0;
    }

    /** L0(LJ7/g;)LI7/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I7.TypeWithEnhancement$C) self).V0(arg1);
        return arg1;
    }

    /** N0(Z)LI7/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I7.TypeWithEnhancement$C) self).U0();
        o0 = ((api.I7.KotlinType$w0) o0).N0(arg1);
        o1 = ((api.I7.TypeWithEnhancement$C) self).E();
        o1 = ((api.I7.KotlinType$G) o1).M0();
        oA1 = ((api.I7.KotlinType$w0) o1).N0(arg1);
        oA1 = api.I7.TypeWithEnhancement$v0.d(o0, oA1);
        return oA1;
    }

    /** O0(LJ7/g;)LI7/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I7.TypeWithEnhancement$C) self).V0(arg1);
        return arg1;
    }

    /** P0(LI7/d0;)LI7/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.I7.TypeWithEnhancement$C) self).U0();
        arg1 = ((api.I7.KotlinType$w0) o0).P0(arg1);
        o0 = ((api.I7.TypeWithEnhancement$C) self).E();
        arg1 = api.I7.TypeWithEnhancement$v0.d(arg1, o0);
        return arg1;
    }

    /** Q0()LI7/O; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.TypeWithEnhancement$C) self).U0();
        o0 = ((api.I7.KotlinType$A) o0).Q0();
        return o0;
    }

    /** T0(Lt7/c;Lt7/f;)Ljava/lang/String; */
    public static Object T0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "renderer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.t7.DescriptorRenderer$f) arg2).f();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I7.TypeWithEnhancement$C) self).E();
                    arg1 = ((api.t7.c) arg1).w(arg2);
                    return arg1;
                case 2:
                    o0 = ((api.I7.TypeWithEnhancement$C) self).U0();
                    arg1 = ((api.I7.KotlinType$A) o0).T0(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** U0()LI7/A; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.TypeWithEnhancement$C) self).k;
        return o0;
    }

    /** V0(LJ7/g;)LI7/C; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.I7.TypeWithEnhancement$C.$allocate();
        o1 = ((api.I7.TypeWithEnhancement$C) self).U0();
        o1 = ((api.J7.KotlinTypeRefiner$g) arg1).h(o1);
        o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType";
        api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$A.class);
        o2 = ((api.I7.TypeWithEnhancement$C) self).E();
        arg1 = ((api.J7.KotlinTypeRefiner$g) arg1).h(o2);
        ((api.I7.TypeWithEnhancement$C) o0).$init(o1, arg1);
        return o0;
    }

    /** getOrigin()LI7/w0; */
    public static Object getOrigin(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.TypeWithEnhancement$C) self).U0();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[@EnhancedForWarnings(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.I7.TypeWithEnhancement$C) self).E();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")] ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.I7.TypeWithEnhancement$C) self).U0();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
