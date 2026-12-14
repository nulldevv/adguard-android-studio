package lowered.p4;

/** p4.g */
public final class g {
    /** Lp4/g$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p4.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p4.g$a) o0).$init(o1);
        api.p4.g.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        o7 = arg1;
        o0 = "attrs";
        api.kotlin.jvm.internal.p.f(o7, o0);
        o0 = "context";
        o2 = arg2;
        api.kotlin.jvm.internal.p.f(o2, o0);
        o0 = "findViewById";
        o13 = arg3;
        api.kotlin.jvm.internal.p.f(o13, o0);
        o0 = "getParentEnabled";
        o14 = arg4;
        api.kotlin.jvm.internal.p.f(o14, o0);
        i8 = api.l2.e.k;
        i0 = api.l2.i.b1;
        o9 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i0 = api.l2.i.V0;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.p.d(o7, i0);
        i0 = api.l2.i.U0;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.p.d(o7, i0);
        i1 = api.l2.i.a1;
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = arg1;
        i0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.p.c(o0, i1, o2, i3, i4, i5, o6));
        i6 = (int) Float.intBitsToFloat(i0);
        i0 = api.l2.i.c1;
        i1 = 0;
        o1 = null;
        i0 = ((api.android.content.res.TypedArray) o7).getInt(i0, i1);
        i2 = api.l2.i.Y0;
        i12 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.l2.i.X0;
        i15 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.l2.i.Z0;
        i16 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.l2.i.W0;
        i17 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.l2.i.Y4;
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
        ((api.p4.d) o1).$init(i2, o3, o4, o5, i6, i7, i8, i9, i10, i11, i12, o13, o14);
        return;
    }

    /** E(LB6/a;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        api.p4.g.I(arg1, arg2);
        return;
    }

    /** I(LB6/a;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        arg2 = "$listener";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.B6.a) arg1).invoke();
        return;
    }

    /** F(I)V */
    public static void F(Object self, int arg1) throws Throwable {
        ((api.p4.d) self).n(arg1);
        return;
    }

    /** G(Landroid/graphics/drawable/Drawable;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        ((api.p4.d) self).o(arg1);
        return;
    }

    /** H(LB6/a;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.p4.d) self).k();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.p4.f.$allocate();
                    ((api.p4.f) o1).$init(arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    return;
            }
        }
    }

    /** J(Ljava/lang/Boolean;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        ((api.p4.d) self).x(arg1);
        return;
    }

    /** K(Z)V */
    public static void K(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p4.d) self).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setFocusable(arg1);
                case 3:
                    return;
            }
        }
    }

    /** L(Z)V */
    public static void L(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p4.d) self).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setFocusableInTouchMode(arg1);
                case 3:
                    return;
            }
        }
    }

    /** M(LU3/a;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.p4.d) self).z(arg1);
        return;
    }

    /** N(I)V */
    public static void N(Object self, int arg1) throws Throwable {
        ((api.p4.d) self).A(arg1);
        return;
    }

    /** O(I)V */
    public static void O(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p4.d) self).k();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) o1).getString(arg1);
                    ((api.android.view.View) o0).setContentDescription(oA1);
                case 2:
                    return;
            }
        }
    }

    /** P(Ljava/lang/String;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p4.d) self).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 3:
                    return;
            }
        }
    }

    /** d(Landroid/graphics/drawable/Drawable;Z)V */
    public static void d(Object self, Object arg1, int arg2) throws Throwable {
        ((api.p4.d) self).s(arg1, arg2);
        return;
    }

    /** e(IZ)V */
    public static void e(Object self, int arg1, int arg2) throws Throwable {
        ((api.p4.d) self).r(arg1, arg2);
        return;
    }
}
