package lowered.u5;

/** u5.d */
public final class d {
    public int e;
    public String i;
    /** Landroid/graphics/drawable/Drawable; */
    public Object j;
    /** Landroid/graphics/drawable/Drawable; */
    public Object k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    /** Lt7/a; */
    public Object s;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object t;
    /** Ljava/lang/Boolean; */
    public Object u;
    /** [I */
    public int[] v;
    /** [I */
    public int[] w;

    /** <init>(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIIZLkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12, Object arg13) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        o0 = "findAnimationImageViewById";
        api.kotlin.jvm.internal.p.g(arg12, o0);
        o0 = "getParentEnabled";
        api.kotlin.jvm.internal.p.g(arg13, o0);
        ((api.java.lang.Object) self).$init();
        ((api.u5.d) self).e = arg1;
        ((api.u5.d) self).i = arg2;
        ((api.u5.d) self).j = arg3;
        ((api.u5.d) self).k = arg4;
        ((api.u5.d) self).l = arg5;
        ((api.u5.d) self).m = arg6;
        ((api.u5.d) self).n = arg7;
        ((api.u5.d) self).o = arg8;
        ((api.u5.d) self).p = arg9;
        ((api.u5.d) self).q = arg10;
        ((api.u5.d) self).r = arg11;
        ((api.u5.d) self).s = arg13;
        arg1 = 0x101009c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        iA2 = 0x101009e;
        arg2 = api.java.lang.Integer.valueOf(iA2);
        arg2 = new api.java.lang.Integer[] {(api.java.lang.Integer) oA1, (api.java.lang.Integer) arg2};
        arg2 = api.f7.q.p(arg2);
        arg2 = api.f7.q.Y0(arg2);
        ((api.u5.d) self).v = arg2;
        iA2 = -16842910;
        arg2 = api.java.lang.Integer.valueOf(iA2);
        oA1 = new api.java.lang.Integer[] {(api.java.lang.Integer) oA1, (api.java.lang.Integer) arg2};
        oA1 = api.f7.q.p(oA1);
        oA1 = api.f7.q.Y0(oA1);
        ((api.u5.d) self).w = oA1;
        ((api.u5.d) self).s(arg12);
        return;
    }

    /** C(Lt7/a;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        arg2 = "$listener";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.t7.a) arg1).invoke();
        return;
    }

    /** d(Lt7/a;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.u5.d.C(arg1, arg2);
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = 8;
                    ((api.android.view.View) arg1).setVisibility(iA2);
                    block = 7; continue;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) arg1).e();
                    ((api.androidx.appcompat.widget.AppCompatImageView) arg1).setImageDrawable(arg2);
                    ((api.u5.d) self).j = arg2;
                    iA2 = ((api.android.view.View) arg1).getVisibility();
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    arg2 = null;
                    ((api.android.view.View) arg1).setVisibility(iA2);
                case 5:
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) arg1).d();
                case 7:
                    return;
            }
        }
    }

    /** B(Lt7/a;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.u5.d) self).t;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.u5.c.$allocate();
                    ((api.u5.c) o1).$init(arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    return;
            }
        }
    }

    /** D(Ljava/lang/Boolean;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.u5.d) self).u = arg1;
                    o0 = ((api.u5.d) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.u5.d) self).s;
                    arg1 = ((api.t7.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** E(Landroid/widget/ImageView;[I)V */
    public static void E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).e();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.widget.ImageView) arg1).getDrawable();
                    i1 = (o0 instanceof api.android.graphics.drawable.LayerDrawable ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.LayerDrawable.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.u5.d) self).r(o0, arg2);
                    if (o0 != null) { block = 9; continue; }
                case 7:
                    o0 = ((api.android.widget.ImageView) arg1).getDrawable();
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.u5.d) self).l(o0, arg2);
                case 9:
                    ((api.android.widget.ImageView) arg1).setImageDrawable(o0);
                case 10:
                    return;
            }
        }
    }

    /** F(LX4/a;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.u5.d) self).t;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.X4.b.g(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setVisibility(arg1);
                case 3:
                    return;
            }
        }
    }

    /** H(I)V */
    public static void H(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) o1).getString(arg1);
                    ((api.android.view.View) o0).setContentDescription(oA1);
                    return;
            }
        }
    }

    /** I(Ljava/lang/String;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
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

    /** J(I)V */
    public static void J(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    ((api.android.view.ViewGroup$LayoutParams) o1).height = arg1;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    ((api.android.view.ViewGroup$LayoutParams) o0).width = arg1;
                case 2:
                    return;
            }
        }
    }

    /** k(ZZ)V */
    public static void k(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).u;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.Boolean) o0).booleanValue();
                case 2:
                    o0 = ((api.u5.d) self).t;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.u5.d) self).v;
                    ((api.u5.d) self).E(o0, oA1);
                    oA1 = ((api.u5.d) self).v;
                    ((api.u5.d) self).v(o0, oA1);
                    block = 11; continue;
                case 7:
                    if (arg1 == 0) { block = 10; continue; }
                case 8:
                    if (arg2 != 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.u5.d) self).w;
                    ((api.u5.d) self).E(o0, oA1);
                    oA1 = ((api.u5.d) self).w;
                    ((api.u5.d) self).v(o0, oA1);
                    block = 11; continue;
                case 10:
                    oA1 = ((api.u5.d) self).j;
                    arg2 = 0;
                    oA2 = null;
                    ((api.u5.d) self).A(o0, oA1, arg2);
                    oA1 = ((api.u5.d) self).k;
                    ((api.android.view.View) o0).setBackground(oA1);
                case 11:
                    return;
            }
        }
    }

    /** l(Landroid/graphics/drawable/Drawable;[I)Landroid/graphics/drawable/Drawable; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.graphics.drawable.StateListDrawable ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.StateListDrawable.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    iA2 = api.u5.a.a(o0, arg2);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    i2 = ((api.java.lang.Number) arg2).intValue();
                    i3 = -1;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    o1 = arg2;
                case 7:
                    if (o1 == null) { block = 11; continue; }
                case 8:
                    iA2 = ((api.java.lang.Integer) o1).intValue();
                    arg2 = api.u5.b.a(o0, iA2);
                    if (arg2 != null) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    return arg2;
                case 11:
                    return arg1;
            }
        }
    }

    /** n()Landroid/graphics/drawable/Drawable; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.d) self).j;
        return o0;
    }

    /** o()I */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u5.d) self).o;
        return i0;
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u5.d) self).n;
        return i0;
    }

    /** q()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.d) self).t;
        return o0;
    }

    /** r(Landroid/graphics/drawable/LayerDrawable;[I)Landroid/graphics/drawable/Drawable; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.android.graphics.drawable.LayerDrawable) arg1).getNumberOfLayers();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 15; continue; }
                case 2:
                    o4 = ((api.android.graphics.drawable.LayerDrawable) arg1).getDrawable(i3);
                    i5 = (o4 instanceof api.android.graphics.drawable.StateListDrawable ? 1 : 0);
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.android.graphics.drawable.StateListDrawable.class);
                    block = 5; continue;
                case 4:
                    o5 = o6;
                case 5:
                    if (o5 == null) { block = 13; continue; }
                case 6:
                    i7 = api.u5.a.a(o5, arg2);
                    o7 = api.java.lang.Integer.valueOf(i7);
                    i8 = ((api.java.lang.Number) o7).intValue();
                    i9 = -1;
                    if (i8 == i9) { block = 8; continue; }
                case 7:
                    o6 = o7;
                case 8:
                    if (o6 == null) { block = 12; continue; }
                case 9:
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    o5 = api.u5.b.a(o5, i6);
                    if (o5 != null) { block = 11; continue; }
                case 10:
                    ((api.java.util.ArrayList) o0).add(o4);
                    block = 14; continue;
                case 11:
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.ArrayList) o0).add(o5);
                    block = 14; continue;
                case 12:
                    ((api.java.util.ArrayList) o0).add(o4);
                    block = 14; continue;
                case 13:
                    ((api.java.util.ArrayList) o0).add(o4);
                case 14:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 15:
                    arg1 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    arg2 = new api.android.graphics.drawable.Drawable[i2];
                    arg2 = ((api.java.util.Collection) o0).toArray(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.graphics.drawable.Drawable[].class);
                    ((api.android.graphics.drawable.LayerDrawable) arg1).$init(arg2);
                    return arg1;
            }
        }
    }

    /** s(Lkotlin/jvm/functions/Function1;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u5.d) self).e;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.u5.d) self).l;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = ((api.u5.d) self).l;
                    ((api.android.view.ViewGroup$LayoutParams) o0).height = i1;
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = ((api.u5.d) self).l;
                    ((api.android.view.ViewGroup$LayoutParams) o0).width = i1;
                case 3:
                    i1 = ((api.u5.d) self).m;
                    i2 = ((api.u5.d) self).n;
                    i3 = ((api.u5.d) self).o;
                    i4 = ((api.u5.d) self).p;
                    i5 = ((api.u5.d) self).q;
                    i10 = 480;
                    i11 = 0;
                    o11 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = arg1;
                    api.r5.a.b(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, o11);
                    o0 = ((api.u5.d) self).j;
                    i1 = ((api.u5.d) self).r;
                    ((api.u5.d) self).A(arg1, o0, i1);
                    o0 = ((api.u5.d) self).k;
                    ((api.android.view.View) arg1).setBackground(o0);
                    o0 = ((api.u5.d) self).i;
                    ((api.android.view.View) arg1).setContentDescription(o0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.u5.d) self).t = arg1;
                    return;
            }
        }
    }

    /** t(I)V */
    public static void t(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatImageView) o0).setBackgroundResource(arg1);
                    oA1 = ((api.android.view.View) o0).getBackground();
                    ((api.u5.d) self).k = oA1;
                    return;
            }
        }
    }

    /** u(Landroid/graphics/drawable/Drawable;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.view.View) o0).setBackground(arg1);
                    ((api.u5.d) self).k = arg1;
                    return;
            }
        }
    }

    /** v(Landroid/widget/ImageView;[I)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).e();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.view.View) arg1).getBackground();
                    i1 = (o0 instanceof api.android.graphics.drawable.StateListDrawable ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.StateListDrawable.class);
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    iA2 = api.u5.a.a(o0, arg2);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    i1 = ((api.java.lang.Number) arg2).intValue();
                    i3 = -1;
                    if (i1 == i3) { block = 9; continue; }
                case 8:
                    o2 = arg2;
                case 9:
                    if (o2 == null) { block = 13; continue; }
                case 10:
                    iA2 = ((api.java.lang.Integer) o2).intValue();
                    arg2 = api.u5.b.a(o0, iA2);
                    if (arg2 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    ((api.android.view.View) arg1).setBackground(arg2);
                case 13:
                    return;
            }
        }
    }

    /** w(Z)V */
    public static void w(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).u;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.u5.d) self).t;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setEnabled(arg1);
                case 4:
                    return;
            }
        }
    }

    /** x(IZ)V */
    public static void x(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.d) self).z(o0, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** y(Landroid/graphics/drawable/Drawable;Z)V */
    public static void y(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.d) self).t;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.d) self).A(o0, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** z(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;IZ)V */
    public static void z(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) arg1).e();
                    ((api.androidx.appcompat.widget.AppCompatImageView) arg1).setImageResource(arg2);
                    oA2 = ((api.android.widget.ImageView) arg1).getDrawable();
                    ((api.u5.d) self).j = oA2;
                    arg2 = ((api.android.view.View) arg1).getVisibility();
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    ((api.android.view.View) arg1).setVisibility(arg2);
                case 4:
                    arg2 = 1;
                    if (arg3 != arg2) { block = 7; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) arg1).d();
                    block = 7; continue;
                case 6:
                    arg2 = 8;
                    ((api.android.view.View) arg1).setVisibility(arg2);
                case 7:
                    return;
            }
        }
    }
}
