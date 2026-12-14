package lowered.H2;

/** H2.a */
public final class a {

    /** <init>(Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, float arg3, float arg4, int arg5, int arg6, int arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o4 = null, o5 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "findTextViewById";
        o15 = arg12;
        api.kotlin.jvm.internal.p.g(o15, o0);
        o0 = "getParentEnabled";
        o14 = arg13;
        api.kotlin.jvm.internal.p.g(o14, o0);
        i2 = api.e.f.v3;
        i3 = api.e.f.u3;
        o1 = self;
        o4 = arg1;
        o5 = arg2;
        i6 = bits3;
        i7 = bits4;
        i8 = arg5;
        i9 = arg6;
        i10 = arg7;
        o11 = arg8;
        o12 = arg9;
        o13 = arg10;
        o14 = arg11;
        o16 = arg13;
        ((api.H2.l) o1).$init(i2, i3, o4, o5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8, i9, i10, o11, o12, o13, o14, o15, o16);
        return;
    }

    /** n(Ljava/lang/CharSequence;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "summary";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.H2.l) self).i(arg1);
        return;
    }

    /** o(Ljava/lang/Boolean;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.H2.l) self).j(arg1);
        return;
    }

    /** p(Ljava/lang/CharSequence;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "title";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.H2.l) self).k(arg1);
        return;
    }

    /** q(Ljava/lang/Boolean;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.H2.l) self).l(arg1);
        return;
    }
}
