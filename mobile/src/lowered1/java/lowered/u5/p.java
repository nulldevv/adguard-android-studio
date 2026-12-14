package lowered.u5;

/** u5.p */
public final class p {
    /** Lu5/p$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u5.p$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u5.p$a) o0).$init(o1);
        api.u5.p.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o7 = arg1;
        i8 = api.i3.f.R;
        i0 = api.i3.j.u5;
        o9 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i0 = api.i3.j.n5;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(o7, i0);
        i0 = api.i3.j.m5;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(o7, i0);
        i1 = api.i3.j.s5;
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = arg1;
        o2 = arg2;
        i0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.o.c(o0, i1, o2, i3, i4, i5, o6));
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
        o12 = arg3;
        o13 = arg4;
        ((api.u5.d) o0).$init(i1, o2, o3, o4, i5, i6, i7, i8, i9, i10, i11, o12, o13);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.u5.p) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** K(I)V */
    public static void K(Object self, int arg1) throws Throwable {
        ((api.u5.d) self).t(arg1);
        return;
    }

    /** L(Landroid/graphics/drawable/Drawable;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        ((api.u5.d) self).u(arg1);
        return;
    }

    /** M(Lt7/a;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.u5.d) self).B(arg1);
        return;
    }

    /** N(Ljava/lang/Boolean;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        ((api.u5.d) self).D(arg1);
        return;
    }

    /** O(I)V */
    public static void O(Object self, int arg1) throws Throwable {
        ((api.u5.d) self).J(arg1);
        return;
    }

    /** P(I)V */
    public static void P(Object self, int arg1) throws Throwable {
        ((api.u5.d) self).H(arg1);
        return;
    }

    /** Q(Ljava/lang/String;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        ((api.u5.d) self).I(arg1);
        return;
    }

    /** b(IZ)V */
    public static void b(Object self, int arg1, int arg2) throws Throwable {
        ((api.u5.d) self).x(arg1, arg2);
        return;
    }

    /** g(Landroid/graphics/drawable/Drawable;Z)V */
    public static void g(Object self, Object arg1, int arg2) throws Throwable {
        ((api.u5.d) self).y(arg1, arg2);
        return;
    }

    /** setStartIconTintByColorStrategy(LX4/a;)V */
    public static void setStartIconTintByColorStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.u5.d) self).F(arg1);
        return;
    }

    /** setStartIconVisibility(I)V */
    public static void setStartIconVisibility(Object self, int arg1) throws Throwable {
        ((api.u5.d) self).G(arg1);
        return;
    }
}
