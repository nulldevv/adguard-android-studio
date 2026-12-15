package lowered.p4;

/** StartAnimationImageWrapper.kt (p4.p) */
public final class StartAnimationImageWrapper {
    /** Lp4/p$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p4.StartAnimationImageWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p4.StartAnimationImageWrapper$a) o0).$init(o1);
        api.p4.StartAnimationImageWrapper.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void initialize(Object self, Object attrs, Object context, Object findViewById, Object getParentEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o7 = attrs;
        i8 = api.l2.e.T;
        i0 = api.l2.i.h5;
        o9 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i0 = api.l2.i.a5;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i0 = api.l2.i.Z4;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i1 = api.l2.i.f5;
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = attrs;
        o2 = context;
        i0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o0, i1, o2, i3, i4, i5, o6));
        i5 = (int) Float.intBitsToFloat(i0);
        i0 = api.l2.i.g5;
        i1 = 0;
        o1 = null;
        i6 = ((api.android.content.res.TypedArray) o7).getInt(i0, i1);
        i0 = api.l2.i.d5;
        i12 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.c5;
        i13 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.e5;
        i14 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.b5;
        i15 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.l2.i.Y4;
        i16 = ((api.android.content.res.TypedArray) o7).getBoolean(i0, i1);
        o0 = self;
        i1 = i8;
        o2 = o9;
        o3 = o10;
        o4 = o11;
        i7 = i12;
        i8 = i13;
        i9 = i14;
        i10 = i15;
        i11 = i16;
        o12 = findViewById;
        o13 = getParentEnabled;
        ((api.p4.AnimationImageWrapper) o0).$init(i1, o2, o3, o4, i5, i6, i7, i8, i9, i10, i11, o12, o13);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.p4.StartAnimationImageWrapper) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** E(I)V */
    public static void E(Object self, int drawableId) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).n(drawableId);
        return;
    }

    /** F(Landroid/graphics/drawable/Drawable;)V */
    public static void F(Object self, Object iconBackground) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).o(iconBackground);
        return;
    }

    /** G(LB6/a;)V */
    public static void G(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        ((api.p4.AnimationImageWrapper) self).v(listener);
        return;
    }

    /** H(Ljava/lang/Boolean;)V */
    public static void H(Object self, Object enabled) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).x(enabled);
        return;
    }

    /** I(I)V */
    public static void I(Object self, int size) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).D(size);
        return;
    }

    /** J(I)V */
    public static void J(Object self, int resId) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).B(resId);
        return;
    }

    /** K(Ljava/lang/String;)V */
    public static void K(Object self, Object text) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).C(text);
        return;
    }

    /** L(LU3/a;)V */
    public static void L(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.f(colorStrategy, o0);
        ((api.p4.AnimationImageWrapper) self).z(colorStrategy);
        return;
    }

    /** M(I)V */
    public static void M(Object self, int visibility) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).A(visibility);
        return;
    }

    /** a(IZ)V */
    public static void a(Object self, int drawableId, int startAnimation) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).r(drawableId, startAnimation);
        return;
    }

    /** b(Landroid/graphics/drawable/Drawable;Z)V */
    public static void b(Object self, Object icon, int startAnimation) throws Throwable {
        ((api.p4.AnimationImageWrapper) self).s(icon, startAnimation);
        return;
    }
}
