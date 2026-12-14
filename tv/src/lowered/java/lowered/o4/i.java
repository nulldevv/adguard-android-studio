package lowered.o4;

/** o4.i */
public final class i {
    /** Lo4/i$b; */
    public static Object G;
    /** Landroid/graphics/drawable/Drawable; */
    public Object A;
    /** Landroid/graphics/drawable/Drawable; */
    public Object B;
    /** Lkotlin/jvm/functions/Function1; */
    public Object C;
    /** LB6/a; */
    public Object D;
    /** Landroid/view/View; */
    public Object E;
    /** Ljava/lang/Boolean; */
    public Object F;
    public int u;
    public int v;
    public int w;
    public int x;
    /** Landroid/graphics/drawable/Drawable; */
    public Object y;
    /** Landroid/graphics/drawable/Drawable; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o4.i$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o4.i$b) o0).$init(o1);
        api.o4.i.G = o0;
        return;
    }

    /** <init>(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18) throws Throwable {
        Object o0 = null, o2 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o10 = self;
        o11 = arg17;
        o8 = api.o4.i$a.$allocate();
        ((api.o4.i$a) o8).$init(o11);
        o0 = self;
        i1 = arg1;
        o2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        i6 = arg6;
        i7 = arg7;
        o9 = arg18;
        ((api.o4.n) o0).$init(i1, o2, i3, i4, i5, i6, i7, o8, o9);
        i0 = arg8;
        ((api.o4.i) o10).u = i0;
        i0 = arg9;
        ((api.o4.i) o10).v = i0;
        i0 = arg10;
        ((api.o4.i) o10).w = i0;
        i0 = arg11;
        ((api.o4.i) o10).x = i0;
        o0 = arg12;
        ((api.o4.i) o10).y = o0;
        o0 = arg13;
        ((api.o4.i) o10).z = o0;
        o0 = arg14;
        ((api.o4.i) o10).A = o0;
        o0 = arg15;
        ((api.o4.i) o10).B = o0;
        o0 = arg16;
        ((api.o4.i) o10).C = o0;
        o0 = arg18;
        ((api.o4.i) o10).D = o0;
        ((api.o4.i) self).u(o11);
        ((api.o4.i) self).t(o11);
        i0 = ((api.o4.n) self).isChecked();
        ((api.o4.i) self).B(i0);
        return;
    }

    /** <init>(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19) throws Throwable {
        ((api.o4.i) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18);
        return;
    }

    /** A(Lo4/i;Landroid/widget/CompoundButton;Z)V */
    public static void A(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    ((api.o4.i) arg1).B(arg3);
                    arg1 = ((api.o4.n) arg1).c();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.Boolean.valueOf(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
                case 2:
                    return;
            }
        }
    }

    /** r(Lo4/i;Landroid/widget/CompoundButton;Z)V */
    public static void r(Object arg1, Object arg2, int arg3) throws Throwable {
        api.o4.i.A(arg1, arg2, arg3);
        return;
    }

    /** s(Lo4/i;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.o4.i.v(arg1, arg2);
        return;
    }

    /** v(Lo4/i;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.o4.i) arg1).toggle();
        return;
    }

    /** B(Z)V */
    public static void B(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o4.i) self).B;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.o4.i) self).z;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.o4.i) self).A;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = ((api.o4.i) self).C;
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o1;
                case 9:
                    ((api.kotlin.jvm.functions.Function1) o2).invoke(o0);
                    return;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        ((api.o4.n) self).$parent$h(arg1);
        arg1 = ((api.o4.n) self).isChecked();
        ((api.o4.i) self).B(arg1);
        return;
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o4.n) self).$parent$i(arg1);
                    o0 = ((api.o4.i) self).F;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.o4.i) self).E;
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

    /** j(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.o4.h.$allocate();
        ((api.o4.h) o0).$init(self);
        ((api.android.widget.CompoundButton) arg1).setOnCheckedChangeListener(o0);
        return;
    }

    /** l(Landroid/view/View$OnClickListener;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o4.i) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(arg1);
                case 2:
                    return;
            }
        }
    }

    /** m(Ljava/lang/Boolean;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o4.n) self).$parent$m(arg1);
                    ((api.o4.i) self).F = arg1;
                    o0 = ((api.o4.i) self).E;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.o4.i) self).D;
                    arg1 = ((api.B6.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** n(I)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o4.n) self).$parent$n(arg1);
                    o0 = ((api.o4.i) self).E;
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

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o4.n) self).$parent$o(arg1);
                    o0 = ((api.o4.i) self).E;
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

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        ((api.o4.n) self).$parent$setChecked(arg1);
        arg1 = ((api.o4.n) self).isChecked();
        ((api.o4.i) self).B(arg1);
        return;
    }

    /** t(Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.d0;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i3 = ((api.o4.i) self).v;
                    i2 = ((api.o4.i) self).u;
                    i4 = ((api.o4.i) self).w;
                    i9 = 241;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = arg1;
                    api.T3.a.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    i0 = ((api.o4.i) self).x;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) arg1).setBackgroundColor(i0);
                case 3:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        ((api.o4.n) self).$parent$toggle();
        i0 = ((api.o4.n) self).isChecked();
        ((api.o4.i) self).B(i0);
        return;
    }

    /** u(Lkotlin/jvm/functions/Function1;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.X;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = api.o4.g.$allocate();
                    ((api.o4.g) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    ((api.o4.i) self).w(arg1);
                    o0 = ((api.o4.i) self).y;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    ((api.android.view.View) arg1).setBackground(o0);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.o4.i) self).E = arg1;
                    return;
            }
        }
    }

    /** w(Landroid/view/View;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o4.i$c.$allocate();
        ((api.o4.i$c) o0).$init(self);
        ((api.android.view.View) arg1).setAccessibilityDelegate(o0);
        return;
    }

    /** x(Landroid/graphics/drawable/Drawable;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        ((api.o4.i) self).z = arg1;
        return;
    }

    /** y(Landroid/graphics/drawable/Drawable;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        ((api.o4.i) self).B = arg1;
        return;
    }

    /** z(Landroid/graphics/drawable/Drawable;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        ((api.o4.i) self).A = arg1;
        return;
    }
}
