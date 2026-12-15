package lowered.u5;

/** StartAnimationImageWrapper.kt (u5.p) */
public final class StartAnimationImageWrapper {
    /** Lu5/p$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u5.StartAnimationImageWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u5.StartAnimationImageWrapper$a) o0).$init(o1);
        api.u5.StartAnimationImageWrapper.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object attrs, Object context, Object findViewById, Object getParentEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o7 = attrs;
        i8 = api.i3.f.R;
        i0 = api.i3.j.u5;
        o9 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i0 = api.i3.j.n5;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i0 = api.i3.j.m5;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i1 = api.i3.j.s5;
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
        i0 = api.i3.j.t5;
        i1 = 0;
        o1 = null;
        i6 = ((api.android.content.res.TypedArray) o7).getInt(i0, i1);
        i0 = api.i3.j.q5;
        i12 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.i3.j.p5;
        i13 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.i3.j.r5;
        i14 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.i3.j.o5;
        i15 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i0 = api.i3.j.l5;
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
        ((api.u5.AnimationImageWrapper) o0).$init(i1, o2, o3, o4, i5, i6, i7, i8, i9, i10, i11, o12, o13);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.u5.StartAnimationImageWrapper) self).$init(arg1, arg2, arg3, arg4);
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
    public static void O(Object self, int size) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).J(size);
        return;
    }

    /** P(I)V */
    public static void P(Object self, int resId) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).H(resId);
        return;
    }

    /** Q(Ljava/lang/String;)V */
    public static void Q(Object self, Object text) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).I(text);
        return;
    }

    /** b(IZ)V */
    public static void b(Object self, int drawableId, int startAnimation) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).x(drawableId, startAnimation);
        return;
    }

    /** g(Landroid/graphics/drawable/Drawable;Z)V */
    public static void g(Object self, Object icon, int startAnimation) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).y(icon, startAnimation);
        return;
    }

    /** setStartIconTintByColorStrategy(LX4/a;)V */
    public static void setStartIconTintByColorStrategy(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
        ((api.u5.AnimationImageWrapper) self).F(colorStrategy);
        return;
    }

    /** setStartIconVisibility(I)V */
    public static void setStartIconVisibility(Object self, int visibility) throws Throwable {
        ((api.u5.AnimationImageWrapper) self).G(visibility);
        return;
    }
}
