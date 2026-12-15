package lowered.u5;

/** MiddleAnimationImageWrapper.kt (u5.n) */
public final class MiddleAnimationImageWrapper {
    /** Lu5/n$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u5.MiddleAnimationImageWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u5.MiddleAnimationImageWrapper$a) o0).$init(o1);
        api.u5.MiddleAnimationImageWrapper.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object attrs, Object context, Object findViewById, Object getParentEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        o7 = attrs;
        o0 = "attrs";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "context";
        o2 = context;
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "findViewById";
        o13 = findViewById;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "getParentEnabled";
        o14 = getParentEnabled;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        i8 = api.i3.f.F;
        i0 = api.i3.j.D3;
        o9 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i0 = api.i3.j.x3;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i0 = api.i3.j.w3;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i1 = api.i3.j.C3;
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = attrs;
        i0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o0, i1, o2, i3, i4, i5, o6));
        i6 = (int) Float.intBitsToFloat(i0);
        i0 = api.i3.j.E3;
        i1 = 0;
        o1 = null;
        i0 = ((api.android.content.res.TypedArray) o7).getInt(i0, i1);
        i2 = api.i3.j.A3;
        i12 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.z3;
        i15 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.B3;
        i16 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.y3;
        i17 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.v3;
        i18 = ((api.android.content.res.TypedArray) o7).getBoolean(i2, i1);
        o1 = self;
        i2 = i8;
        o3 = o9;
        o4 = o10;
        o5 = o11;
        i7 = i0;
        i8 = i12;
        i9 = i15;
        i10 = i16;
        i11 = i17;
        i12 = i18;
        ((api.u5.AnimationImageWrapper) o1).$init(i2, o3, o4, o5, i6, i7, i8, i9, i10, i11, i12, o13, o14);
        return;
    }

    /** K(I)V */
    public static void K(Object self, int drawableId) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).t(drawableId);
        return;
    }

    /** L(Landroid/graphics/drawable/Drawable;)V */
    public static void L(Object self, Object iconBackground) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).u(iconBackground);
        return;
    }

    /** M(Lt7/a;)V */
    public static void M(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.u5.AnimationImageWrapper) self).B(listener);
        return;
    }

    /** N(Ljava/lang/Boolean;)V */
    public static void N(Object self, Object enabled) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).D(enabled);
        return;
    }

    /** O(I)V */
    public static void O(Object self, int resId) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).H(resId);
        return;
    }

    /** P(Ljava/lang/String;)V */
    public static void P(Object self, Object text) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).I(text);
        return;
    }

    /** Q(I)V */
    public static void Q(Object self, int visibility) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).G(visibility);
        return;
    }

    /** f(IZ)V */
    public static void f(Object self, int drawableId, int startAnimation) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).x(drawableId, startAnimation);
        return;
    }
}
