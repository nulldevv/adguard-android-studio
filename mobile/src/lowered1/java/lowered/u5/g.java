package lowered.u5;

/** u5.g */
public final class g {
    /** Lu5/g$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u5.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u5.g$a) o0).$init(o1);
        api.u5.g.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        o7 = arg1;
        o0 = "attrs";
        api.kotlin.jvm.internal.p.g(o7, o0);
        o0 = "context";
        o2 = arg2;
        api.kotlin.jvm.internal.p.g(o2, o0);
        o0 = "findViewById";
        o13 = arg3;
        api.kotlin.jvm.internal.p.g(o13, o0);
        o0 = "getParentEnabled";
        o14 = arg4;
        api.kotlin.jvm.internal.p.g(o14, o0);
        i8 = api.i3.f.j;
        i0 = api.i3.j.o1;
        o9 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i0 = api.i3.j.i1;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(o7, i0);
        i0 = api.i3.j.h1;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(o7, i0);
        i1 = api.i3.j.n1;
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = arg1;
        i0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.o.c(o0, i1, o2, i3, i4, i5, o6));
        i6 = (int) Float.intBitsToFloat(i0);
        i0 = api.i3.j.p1;
        i1 = 0;
        o1 = null;
        i0 = ((api.android.content.res.TypedArray) o7).getInt(i0, i1);
        i2 = api.i3.j.l1;
        i12 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.k1;
        i15 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.m1;
        i16 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.j1;
        i17 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.l5;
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
        ((api.u5.d) o1).$init(i2, o3, o4, o5, i6, i7, i8, i9, i10, i11, i12, o13, o14);
        return;
    }

    /** K(Lt7/a;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        api.u5.g.O(arg1, arg2);
        return;
    }

    /** O(Lt7/a;Landroid/view/View;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        arg2 = "$listener";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.t7.a) arg1).invoke();
        return;
    }

    /** L(I)V */
    public static void L(Object self, int arg1) throws Throwable {
        ((api.u5.d) self).t(arg1);
        return;
    }

    /** M(Landroid/graphics/drawable/Drawable;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        ((api.u5.d) self).u(arg1);
        return;
    }

    /** N(Lt7/a;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.u5.d) self).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.u5.f.$allocate();
                    ((api.u5.f) o1).$init(arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    return;
            }
        }
    }

    /** P(Ljava/lang/Boolean;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        ((api.u5.d) self).D(arg1);
        return;
    }

    /** Q(Z)V */
    public static void Q(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).q();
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

    /** R(Z)V */
    public static void R(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).q();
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

    /** S(LX4/a;)V */
    public static void S(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.u5.d) self).F(arg1);
        return;
    }

    /** T(I)V */
    public static void T(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).q();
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

    /** U(Ljava/lang/String;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).q();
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

    /** h(Landroid/graphics/drawable/Drawable;Z)V */
    public static void h(Object self, Object arg1, int arg2) throws Throwable {
        ((api.u5.d) self).y(arg1, arg2);
        return;
    }

    /** j(IZ)V */
    public static void j(Object self, int arg1, int arg2) throws Throwable {
        ((api.u5.d) self).x(arg1, arg2);
        return;
    }

    /** setEndIconVisibility(I)V */
    public static void setEndIconVisibility(Object self, int arg1) throws Throwable {
        ((api.u5.d) self).G(arg1);
        return;
    }
}
