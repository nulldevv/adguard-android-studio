package lowered.u5;

/** SecondBottomAnimationImageWrapper.kt (u5.o) */
public final class SecondBottomAnimationImageWrapper {
    /** Lu5/o$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u5.SecondBottomAnimationImageWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u5.SecondBottomAnimationImageWrapper$a) o0).$init(o1);
        api.u5.SecondBottomAnimationImageWrapper.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object attrs, Object context, Object findViewById, Object getParentEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        o7 = attrs;
        i0 = api.i3.j.X4;
        o8 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i9 = api.i3.f.Q;
        i0 = api.i3.j.R4;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i0 = api.i3.j.Q4;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(o7, i0);
        i1 = api.i3.j.W4;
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
        i6 = (int) Float.intBitsToFloat(i0);
        i0 = api.i3.j.U4;
        i1 = 0;
        o1 = null;
        i0 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i2 = api.i3.j.T4;
        i12 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.V4;
        i13 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.S4;
        i14 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.P4;
        i15 = ((api.android.content.res.TypedArray) o7).getBoolean(i2, i1);
        o1 = self;
        i2 = i9;
        o3 = o8;
        o4 = o10;
        o5 = o11;
        i7 = i0;
        i8 = i12;
        i9 = i13;
        i10 = i14;
        i11 = i15;
        o12 = findViewById;
        o13 = getParentEnabled;
        ((api.u5.BottomAnimationImageWrapper) o1).$init(i2, o3, o4, o5, i6, i7, i8, i9, i10, i11, o12, o13);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.u5.SecondBottomAnimationImageWrapper) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** i(IZ)V */
    public static void i(Object self, int drawableId, int startAnimation) throws Throwable {
        ((api.u5.BottomAnimationImageWrapper) self).K(drawableId, startAnimation);
        return;
    }
}
