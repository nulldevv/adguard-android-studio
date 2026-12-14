package lowered.t5;

/** t5.f */
public final class f {
    public int e;
    public boolean i;
    public int j;
    public int k;
    public String l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    /** Landroid/graphics/drawable/Drawable; */
    public Object r;
    public int s;
    public int t;
    /** Lt7/a; */
    public Object u;
    /** Landroid/widget/CompoundButton; */
    public Object v;
    /** Ljava/lang/Boolean; */
    public Object w;
    /** Landroid/view/View; */
    public Object x;
    /** Landroid/widget/CompoundButton$OnCheckedChangeListener; */
    public Object y;

    /** <init>(IZIILjava/lang/String;IIIIILandroid/graphics/drawable/Drawable;IILkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, int arg7, int arg8, int arg9, int arg10, Object arg11, int arg12, int arg13, Object arg14, Object arg15) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg14;
                    o2 = arg15;
                    o3 = "findViewById";
                    api.kotlin.jvm.internal.p.g(o1, o3);
                    o3 = "getParentEnabled";
                    api.kotlin.jvm.internal.p.g(o2, o3);
                    ((api.java.lang.Object) self).$init();
                    i3 = arg1;
                    ((api.t5.f) o0).e = i3;
                    i3 = arg2;
                    ((api.t5.f) o0).i = i3;
                    i3 = arg3;
                    ((api.t5.f) o0).j = i3;
                    i3 = arg4;
                    ((api.t5.f) o0).k = i3;
                    o3 = arg5;
                    ((api.t5.f) o0).l = o3;
                    i3 = arg6;
                    ((api.t5.f) o0).m = i3;
                    i3 = arg7;
                    ((api.t5.f) o0).n = i3;
                    i3 = arg8;
                    ((api.t5.f) o0).o = i3;
                    i3 = arg9;
                    ((api.t5.f) o0).p = i3;
                    i3 = arg10;
                    ((api.t5.f) o0).q = i3;
                    o3 = arg11;
                    ((api.t5.f) o0).r = o3;
                    i3 = arg12;
                    ((api.t5.f) o0).s = i3;
                    i3 = arg13;
                    ((api.t5.f) o0).t = i3;
                    ((api.t5.f) o0).u = o2;
                    ((api.t5.f) self).j(o1);
                    ((api.t5.f) self).k(o1);
                    o1 = ((api.t5.f) o0).v;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.t5.b.$allocate();
                    ((api.t5.b) o2).$init(self);
                    ((api.android.view.View) o1).setOnTouchListener(o2);
                case 2:
                    return;
            }
        }
    }

    /** a(Lt5/f;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.t5.f.l(arg1, arg2);
        return;
    }

    /** b(Lt5/f;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int b(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.t5.f.e(arg1, arg2, arg3);
        return iA0;
    }

    /** c(Lkotlin/jvm/functions/Function1;Landroid/widget/CompoundButton;Z)V */
    public static void c(Object arg1, Object arg2, int arg3) throws Throwable {
        api.t5.f.x(arg1, arg2, arg3);
        return;
    }

    /** d(Lt5/f;Landroid/widget/CompoundButton;Z)V */
    public static void d(Object arg1, Object arg2, int arg3) throws Throwable {
        api.t5.f.u(arg1, arg2, arg3);
        return;
    }

    /** e(Lt5/f;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int e(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    iA1 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    iA2 = 0;
                    arg3 = null;
                    i0 = 1;
                    if (iA1 == 0) { block = 8; continue; }
                case 1:
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (iA1 == i1) { block = 8; continue; }
                case 3:
                    i0 = 3;
                    if (iA1 == i0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    arg1 = ((api.t5.f) arg1).x;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    ((api.android.view.View) arg1).setPressed(iA2);
                    block = 11; continue;
                case 8:
                    arg1 = ((api.t5.f) arg1).x;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    ((api.android.view.View) arg1).setPressed(i0);
                case 11:
                    return iA2;
            }
        }
    }

    /** f(Lt5/f;)I */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.t5.f) arg1).s;
        return iA0;
    }

    /** g(Lt5/f;Landroid/view/View;Landroid/view/View;Lk5/f;)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.t5.f) arg1).y(arg2, arg3, arg4);
        return;
    }

    /** l(Lt5/f;Landroid/view/View;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    arg1 = ((api.t5.f) arg1).v;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.CompoundButton) arg1).performClick();
                case 2:
                    return;
            }
        }
    }

    /** m(Landroid/view/View;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.t5.f$b.$allocate();
        ((api.t5.f$b) o0).$init(self);
        ((api.android.view.View) arg1).setAccessibilityDelegate(o0);
        return;
    }

    /** u(Lt5/f;Landroid/widget/CompoundButton;Z)V */
    public static void u(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "buttonView";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.t5.f) arg1).y;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.CompoundButton$OnCheckedChangeListener) arg1).onCheckedChanged(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** x(Lkotlin/jvm/functions/Function1;Landroid/widget/CompoundButton;Z)V */
    public static void x(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "$onCheckChanged";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.java.lang.Boolean.valueOf(arg3);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** h(ZZ)V */
    public static void h(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).w;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.Boolean) o0).booleanValue();
                case 2:
                    i0 = -16842910;
                    i1 = 0x101009e;
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    i2 = i1;
                    block = 5; continue;
                case 4:
                    i2 = i0;
                case 5:
                    i3 = 0x101009c;
                    i4 = 0x10100a0;
                    o10 = new int[] {i3, i4, i2};
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    arg2 = -16842912;
                    o11 = new int[] {i3, arg2, i0};
                    oA2 = ((api.t5.f) self).v;
                    if (oA2 == null) { block = 10; continue; }
                case 8:
                    i0 = ((api.t5.f) self).s;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.t5.f$a.$allocate();
                    o5 = o0;
                    o6 = oA2;
                    o7 = oA2;
                    o8 = self;
                    i9 = arg1;
                    ((api.t5.f$a) o5).$init(o6, o7, o8, i9, o10, o11);
                    api.androidx.core.view.OneShotPreDrawListener.add(oA2, o0);
                case 10:
                    return;
            }
        }
    }

    /** i()Landroid/widget/CompoundButton; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t5.f) self).v;
        return o0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.CompoundButton) o0).isChecked();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** j(Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.t5.f) self).j;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    i0 = (arg1 instanceof api.android.widget.CompoundButton ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.CompoundButton.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i3 = ((api.t5.f) self).q;
                    i4 = ((api.t5.f) self).m;
                    i6 = ((api.t5.f) self).n;
                    i5 = ((api.t5.f) self).o;
                    i7 = ((api.t5.f) self).p;
                    i12 = 480;
                    i13 = 0;
                    o13 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o2 = arg1;
                    api.r5.a.b(o2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, o13);
                    ((api.t5.f) self).t(arg1);
                    o0 = ((api.t5.f) self).l;
                    ((api.android.view.View) arg1).setContentDescription(o0);
                    o1 = arg1;
                case 5:
                    ((api.t5.f) self).v = o1;
                    return;
            }
        }
    }

    /** k(Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.t5.f) self).k;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    ((api.t5.f) self).x = arg1;
                    i0 = ((api.t5.f) self).i;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.t5.e.$allocate();
                    ((api.t5.e) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                case 4:
                    arg1 = ((api.t5.f) self).x;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 1;
                    ((api.android.view.View) arg1).setClickable(i0);
                case 7:
                    arg1 = ((api.t5.f) self).x;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.t5.f) self).v(arg1);
                case 9:
                    arg1 = ((api.t5.f) self).x;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.t5.f) self).l;
                    ((api.android.view.View) arg1).setContentDescription(o0);
                case 12:
                    arg1 = ((api.t5.f) self).x;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.t5.f) self).m(arg1);
                case 14:
                    return;
            }
        }
    }

    /** n(Landroid/view/View$OnClickListener;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(arg1);
                case 2:
                    arg1 = ((api.t5.f) self).v;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    ((api.android.view.View) arg1).setClickable(i0);
                case 5:
                    return;
            }
        }
    }

    /** o(Ljava/lang/Boolean;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.t5.f) self).w = arg1;
                    o0 = ((api.t5.f) self).v;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    o1 = ((api.t5.f) self).u;
                    o1 = ((api.t7.a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                case 5:
                    ((api.android.view.View) o0).setEnabled(i1);
                case 6:
                    o0 = ((api.t5.f) self).x;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 11; continue;
                case 10:
                    arg1 = ((api.t5.f) self).u;
                    arg1 = ((api.t7.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    block = 9; continue;
                case 11:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 12:
                    return;
            }
        }
    }

    /** p(I)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) o0).getContext();
                    o1 = ((api.android.content.Context) o1).getString(arg1);
                    ((api.android.view.View) o0).setContentDescription(o1);
                case 2:
                    o0 = ((api.t5.f) self).x;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) o1).getString(arg1);
                    ((api.android.view.View) o0).setContentDescription(oA1);
                case 4:
                    return;
            }
        }
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 3:
                    o0 = ((api.t5.f) self).x;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 6:
                    return;
            }
        }
    }

    /** r(Z)V */
    public static void r(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).w;
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    o0 = ((api.t5.f) self).v;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setEnabled(arg1);
                case 4:
                    o0 = ((api.t5.f) self).x;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.android.view.View) o0).setEnabled(arg1);
                case 7:
                    return;
            }
        }
    }

    /** s(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.t5.f) self).y = arg1;
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.CompoundButton) o0).setChecked(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.CompoundButton) o0).setOnCheckedChangeListener(o1);
                    ((api.android.widget.CompoundButton) o0).setChecked(arg1);
                    ((api.t5.f) self).t(o0);
                    oA1 = ((api.t5.f) self).r;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.widget.CompoundButton) o0).setButtonDrawable(oA1);
                case 3:
                    return;
            }
        }
    }

    /** setCompoundButtonDrawableColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setCompoundButtonDrawableColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.CompoundButton) o0).getButtonDrawable();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setOnToggleListener(Lt7/a;)V */
    public static void setOnToggleListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.t5.f) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.p5.o.class);
                    ((api.p5.o) o0).setOnToggleListener(arg1);
                case 2:
                    return;
            }
        }
    }

    /** t(Landroid/widget/CompoundButton;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.t5.c.$allocate();
        ((api.t5.c) o0).$init(self);
        ((api.android.widget.CompoundButton) arg1).setOnCheckedChangeListener(o0);
        return;
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.CompoundButton) o0).toggle();
                case 2:
                    return;
            }
        }
    }

    /** v(Landroid/view/View;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.f) self).v;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.view.View) arg1).getBackground();
                    i2 = (o1 instanceof api.k5.f ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.k5.f.class);
                    block = 20; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 12; continue; }
                case 5:
                    i3 = (o1 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.drawable.ColorDrawable.class);
                    block = 8; continue;
                case 7:
                    o1 = o2;
                case 8:
                    if (o1 == null) { block = 11; continue; }
                case 9:
                    i1 = ((api.android.graphics.drawable.ColorDrawable) o1).getAlpha();
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    return;
                case 12:
                    o1 = ((api.android.view.View) arg1).getContext();
                    i3 = api.i3.e.h;
                    o1 = api.androidx.core.content.ContextCompat.getDrawable(o1, i3);
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.android.graphics.drawable.Drawable) o1).mutate();
                    block = 15; continue;
                case 14:
                    o1 = o2;
                case 15:
                    i3 = (o1 instanceof api.android.graphics.drawable.RippleDrawable ? 1 : 0);
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.drawable.RippleDrawable.class);
                case 17:
                    if (o2 != null) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    o1 = api.k5.f.$allocate();
                    ((api.k5.f) o1).$init(o2);
                    ((api.android.view.View) arg1).setBackground(o1);
                case 20:
                    ((api.t5.f) self).y(arg1, o0, o1);
                    return;
            }
        }
    }

    /** w(ZLkotlin/jvm/functions/Function1;)V */
    public static void w(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "onCheckChanged";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.t5.f) self).setCheckedQuietly(arg1);
        oA1 = api.t5.d.$allocate();
        ((api.t5.d) oA1).$init(arg2);
        ((api.t5.f) self).s(oA1);
        return;
    }

    /** y(Landroid/view/View;Landroid/view/View;Lk5/f;)V */
    public static void y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.t5.f) self).t;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.lang.Number) o0).intValue();
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 11; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i1 = ((api.android.view.View) arg1).getWidth();
                    if (i1 <= 0) { block = 10; continue; }
                case 5:
                    i1 = ((api.android.view.View) arg1).getHeight();
                    if (i1 <= 0) { block = 10; continue; }
                case 6:
                    i1 = ((api.android.view.View) arg2).getWidth();
                    if (i1 <= 0) { block = 10; continue; }
                case 7:
                    i1 = ((api.android.view.View) arg2).getHeight();
                    if (i1 > 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = ((api.android.view.View) arg2).getLeft();
                    i2 = ((api.android.view.View) arg1).getLeft();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) arg2).getWidth();
                    i2 = i2 / 2;
                    i1 = i1 + i2;
                    i2 = ((api.android.view.View) arg2).getTop();
                    i3 = ((api.android.view.View) arg1).getTop();
                    i2 = i2 - i3;
                    iA2 = ((api.android.view.View) arg2).getHeight();
                    iA2 = iA2 / 2;
                    i2 = i2 + iA2;
                    i0 = i0 / 2;
                    iA2 = i1 - i0;
                    i3 = i2 - i0;
                    i4 = i1 + i0;
                    i0 = i0 + i2;
                    ((api.k5.f) arg3).a(iA2, i3, i4, i0);
                    iA2 = Float.floatToRawIntBits((float) i1);
                    iA3 = Float.floatToRawIntBits((float) i2);
                    ((api.android.view.View) arg1).drawableHotspotChanged(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA3));
                    return;
                case 10:
                    o0 = api.t5.f$c.$allocate();
                    ((api.t5.f$c) o0).$init(self, arg1, arg2, arg3);
                    ((api.android.view.View) arg2).addOnLayoutChangeListener(o0);
                case 11:
                    return;
            }
        }
    }
}
