package lowered.s5;

/** s5.a */
public final class a {
    /** Landroid/content/Context; */
    public Object a;
    public int b;
    /** Ljava/lang/CharSequence; */
    public Object c;
    /** Landroid/content/res/ColorStateList; */
    public Object d;
    public float e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    /** Landroid/graphics/drawable/Drawable; */
    public Object k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    /** Lt7/a; */
    public Object r;
    /** Landroid/widget/Button; */
    public Object s;
    /** Ljava/lang/Boolean; */
    public Object t;

    /** <init>(Landroid/content/Context;ILjava/lang/CharSequence;Landroid/content/res/ColorStateList;FZIIIILandroid/graphics/drawable/Drawable;IIIIIILkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, float arg5, int arg6, int arg7, int arg8, int arg9, int arg10, Object arg11, int arg12, int arg13, int arg14, int arg15, int arg16, int arg17, Object arg18, Object arg19) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = self;
        o1 = arg1;
        o2 = arg18;
        o3 = arg19;
        o4 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o4);
        o4 = "findButtonViewById";
        api.kotlin.jvm.internal.p.g(o2, o4);
        o4 = "getParentEnabled";
        api.kotlin.jvm.internal.p.g(o3, o4);
        ((api.java.lang.Object) self).$init();
        ((api.s5.a) o0).a = o1;
        i1 = arg2;
        ((api.s5.a) o0).b = i1;
        o1 = arg3;
        ((api.s5.a) o0).c = o1;
        o1 = arg4;
        ((api.s5.a) o0).d = o1;
        i1 = bits5;
        ((api.s5.a) o0).e = Float.intBitsToFloat(i1);
        i1 = arg6;
        ((api.s5.a) o0).f = i1;
        i1 = arg7;
        ((api.s5.a) o0).g = i1;
        i1 = arg8;
        ((api.s5.a) o0).h = i1;
        i1 = arg9;
        ((api.s5.a) o0).i = i1;
        i1 = arg10;
        ((api.s5.a) o0).j = i1;
        o1 = arg11;
        ((api.s5.a) o0).k = o1;
        i1 = arg12;
        ((api.s5.a) o0).l = i1;
        i1 = arg13;
        ((api.s5.a) o0).m = i1;
        i1 = arg14;
        ((api.s5.a) o0).n = i1;
        i1 = arg15;
        ((api.s5.a) o0).o = i1;
        i1 = arg16;
        ((api.s5.a) o0).p = i1;
        i1 = arg17;
        ((api.s5.a) o0).q = i1;
        ((api.s5.a) o0).r = o3;
        ((api.s5.a) self).a(o2);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s5.a) self).b;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.s5.a) self).e);
                    o2 = ((api.s5.a) self).d;
                    i4 = ((api.s5.a) self).f;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = arg1;
                    api.W4.d.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.s5.a) self).g;
                    i2 = ((api.s5.a) self).h;
                    i3 = ((api.s5.a) self).i;
                    i4 = ((api.s5.a) self).j;
                    i5 = ((api.s5.a) self).n;
                    i6 = ((api.s5.a) self).o;
                    i7 = ((api.s5.a) self).p;
                    i8 = ((api.s5.a) self).q;
                    api.W4.a.d(o0, i1, i2, i3, i4, i5, i6, i7, i8);
                    o0 = ((api.s5.a) self).k;
                    ((api.android.view.View) arg1).setBackground(o0);
                    o0 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i2 = ((api.s5.a) self).l;
                    i3 = ((api.android.widget.TextView) arg1).getMinWidth();
                    i0 = api.y3.f.c(o0, i2, i3);
                    ((api.android.widget.TextView) arg1).setMinWidth(i0);
                    o0 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i1 = ((api.s5.a) self).m;
                    i2 = ((api.android.widget.TextView) arg1).getMinHeight();
                    i0 = api.y3.f.c(o0, i1, i2);
                    ((api.android.widget.TextView) arg1).setMinHeight(i0);
                    o0 = ((api.s5.a) self).c;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 5; continue;
                case 3:
                    ((api.android.widget.TextView) arg1).setText(o0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.s5.a) self).s = arg1;
                    return;
            }
        }
    }

    /** b(I)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setBackgroundResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** c(Landroid/view/View$OnClickListener;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.s5.a) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(arg1);
                case 2:
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 1;
                    ((api.android.view.View) o0).setFocusable(i1);
                case 3:
                    o0 = ((api.s5.a) self).s;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setFocusableInTouchMode(i1);
                case 6:
                    return;
            }
        }
    }

    /** e(I)V */
    public static void e(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.s5.a) self).a;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.y3.f.c(o1, arg1, i2);
                    ((api.android.widget.TextView) o0).setMinHeight(arg1);
                case 3:
                    return;
            }
        }
    }

    /** f(I)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.s5.a) self).a;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.y3.f.c(o1, arg1, i2);
                    ((api.android.widget.TextView) o0).setMinWidth(arg1);
                case 3:
                    return;
            }
        }
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 2:
                    oA1 = ((api.s5.a) self).s;
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) oA1).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.s5.a) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 3:
                    arg1 = ((api.s5.a) self).s;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 6:
                    return;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setAllCaps(arg1);
                case 3:
                    return;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).a;
                    oA1 = ((api.android.content.Context) o0).getColorStateList(arg1);
                    ((api.s5.a) self).d = oA1;
                    o0 = ((api.s5.a) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).a;
                    oA1 = api.y3.d.a(o0, arg1);
                    ((api.s5.a) self).d = oA1;
                    o0 = ((api.s5.a) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.a) self).s;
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

    /** m(Ljava/lang/Boolean;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s5.a) self).t = arg1;
                    o0 = ((api.s5.a) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.s5.a) self).r;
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
}
