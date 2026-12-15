package lowered.n4;

/** FirstBottomButtonWrapper.kt (n4.b) */
public final class FirstBottomButtonWrapper {
    /** Ln4/b$a; */
    public static Object u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n4.FirstBottomButtonWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n4.FirstBottomButtonWrapper$a) o0).$init(o1);
        api.n4.FirstBottomButtonWrapper.u = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void initialize(Object self, Object attrs, Object context, Object findViewById, Object getParentEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o19 = null, o26 = null, o27 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0;
        o7 = attrs;
        o8 = self;
        o9 = context;
        o26 = findViewById;
        o27 = getParentEnabled;
        i10 = api.l2.e.r;
        i0 = api.l2.i.v2;
        o11 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i0 = api.l2.i.x2;
        o12 = ((api.android.content.res.TypedArray) o7).getColorStateList(i0);
        i1 = api.l2.i.y2;
        i3 = api.l2.b.T;
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o0 = attrs;
        o2 = context;
        i13 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o0, i1, o2, i3, i4, i5, o6));
        i0 = api.l2.i.w2;
        i1 = 0;
        o1 = null;
        i14 = ((api.android.content.res.TypedArray) o7).getBoolean(i0, i1);
        i0 = api.l2.i.k2;
        o19 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i0 = api.l2.i.q2;
        i20 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.p2;
        i21 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.n2;
        i15 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.o2;
        i16 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.m2;
        i17 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.l2;
        i18 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.t2;
        i22 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.u2;
        i23 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.s2;
        i24 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.r2;
        i25 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        ((api.n4.ButtonWrapper) o8).$init(o9, i10, o11, o12, Float.intBitsToFloat(i13), i14, i15, i16, i17, i18, o19, i20, i21, i22, i23, i24, i25, o26, o27);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.n4.FirstBottomButtonWrapper) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** n(I)V */
    public static void n(Object self, int backgroundRes) throws Throwable {
        ((api.n4.ButtonWrapper) self).b(backgroundRes);
        return;
    }

    /** o(Landroid/view/View$OnClickListener;)V */
    public static void o(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        ((api.n4.ButtonWrapper) self).c(listener);
        return;
    }

    /** p(Ljava/lang/Boolean;)V */
    public static void p(Object self, Object enabled) throws Throwable {
        ((api.n4.ButtonWrapper) self).m(enabled);
        return;
    }

    /** q(I)V */
    public static void q(Object self, int minHeight) throws Throwable {
        ((api.n4.ButtonWrapper) self).e(minHeight);
        return;
    }

    /** r(I)V */
    public static void r(Object self, int minWidth) throws Throwable {
        ((api.n4.ButtonWrapper) self).f(minWidth);
        return;
    }

    /** s(Ljava/lang/CharSequence;)V */
    public static void s(Object self, Object text) throws Throwable {
        Object o0 = null;
        o0 = "text";
        api.kotlin.jvm.internal.Intrinsics.f(text, o0);
        ((api.n4.ButtonWrapper) self).h(text);
        return;
    }
}
