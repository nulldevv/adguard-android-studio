package lowered.D4;

/** D4.m */
public final class m {
    /** Landroid/view/ViewGroup; */
    public Object a;
    /** LD4/o; */
    public Object b;
    /** Landroid/widget/Button; */
    public Object c;
    /** Ljava/lang/CharSequence; */
    public Object d;
    /** Ljava/lang/CharSequence; */
    public Object e;
    /** LD4/n; */
    public Object f;
    /** Landroid/widget/ProgressBar; */
    public Object g;

    /** <init>(Landroid/view/ViewGroup;LD4/o;Landroid/widget/Button;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILD4/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        o0 = "rootView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "progressBarSide";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "button";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "text";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "disableStrategy";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D4.m) self).a = arg1;
        ((api.D4.m) self).b = arg2;
        ((api.D4.m) self).c = arg3;
        ((api.D4.m) self).d = arg4;
        ((api.D4.m) self).e = arg5;
        ((api.D4.m) self).f = arg7;
        arg2 = api.android.widget.ProgressBar.$allocate();
        arg1 = ((api.android.view.View) arg1).getContext();
        ((api.android.widget.ProgressBar) arg2).$init(arg1);
        arg1 = ((api.android.view.View) arg2).getRootView();
        arg1 = ((api.android.view.View) arg1).getContext();
        iA3 = api.i3.e.g;
        arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, iA3);
        ((api.android.widget.ProgressBar) arg2).setIndeterminateDrawable(arg1);
        arg1 = ((api.android.widget.ProgressBar) arg2).getIndeterminateDrawable();
        arg3 = api.android.graphics.PorterDuffColorFilter.$allocate();
        arg4 = api.android.graphics.PorterDuff$Mode.SRC_IN;
        ((api.android.graphics.PorterDuffColorFilter) arg3).$init(arg6, arg4);
        ((api.android.graphics.drawable.Drawable) arg1).setColorFilter(arg3);
        iA1 = 0;
        arg1 = null;
        ((api.android.view.View) arg2).setAlpha(Float.intBitsToFloat(iA1));
        iA1 = 8;
        ((api.android.view.View) arg2).setVisibility(iA1);
        ((api.D4.m) self).g = arg2;
        return;
    }

    /** a(LD4/m;)V */
    public static void a(Object arg1) throws Throwable {
        api.D4.m.j(arg1);
        return;
    }

    /** b(LD4/m;)V */
    public static void b(Object arg1) throws Throwable {
        api.D4.m.k(arg1);
        return;
    }

    /** c(LD4/m;)V */
    public static void c(Object arg1) throws Throwable {
        ((api.D4.m) arg1).g();
        return;
    }

    /** d(LD4/m;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.D4.m) arg1).h();
        return;
    }

    /** j(LD4/m;)V */
    public static void j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i9 = 0, i10 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.D4.m) arg1).g;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    o0 = ((api.D4.m) arg1).g;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o2 = ((api.D4.m) arg1).g;
                    o8 = api.D4.m$a.$allocate();
                    ((api.D4.m$a) o8).$init(arg1);
                    i9 = 14;
                    i10 = 0;
                    o10 = null;
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    l6 = 0L;
                    api.h5.a.g(o2, i3, l4, l6, o8, i9, o10);
                    o0 = ((api.D4.m) arg1).f;
                    o2 = api.D4.n$b.a;
                    i2 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.D4.m) arg1).a;
                    ((api.D4.m) arg1).i(o0, i1);
                    block = 4; continue;
                case 2:
                    o2 = api.D4.n$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.D4.m) arg1).a;
                    api.W4.q.a(arg1, i1);
                case 4:
                    return;
            }
        }
    }

    /** k(LD4/m;)V */
    public static void k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0, i9 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o1 = ((api.D4.m) arg1).g;
                    o7 = api.D4.m$b.$allocate();
                    ((api.D4.m$b) o7).$init(arg1);
                    i8 = 14;
                    i9 = 0;
                    o9 = null;
                    i2 = 0;
                    o2 = null;
                    l3 = 0L;
                    l5 = 0L;
                    api.h5.a.k(o1, i2, l3, l5, o7, i8, o9);
                    o0 = ((api.D4.m) arg1).f;
                    o1 = api.D4.n$b.a;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.D4.m) arg1).a;
                    ((api.D4.m) arg1).i(o0, i2);
                    block = 4; continue;
                case 2:
                    o1 = api.D4.n$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.D4.m) arg1).a;
                    api.W4.q.a(arg1, i2);
                case 4:
                    return;
            }
        }
    }

    /** e()Landroid/widget/ProgressBar; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D4.m) self).g;
        return o0;
    }

    /** f(Landroid/view/View;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.widget.Button ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 1:
                    i0 = (arg1 instanceof api.android.widget.EditText ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 2:
                    i0 = (arg1 instanceof api.android.widget.CheckBox ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 3:
                    i0 = (arg1 instanceof api.android.widget.RadioButton ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 4:
                    i0 = (arg1 instanceof api.android.widget.Switch ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 5:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.SwitchCompat ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 6:
                    i0 = (arg1 instanceof api.com.google.android.material.switchmaterial.SwitchMaterial ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 7:
                    i0 = (arg1 instanceof api.android.widget.ToggleButton ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 8:
                    i0 = (arg1 instanceof api.android.widget.SeekBar ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 9:
                    i0 = (arg1 instanceof api.android.widget.Spinner ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 10:
                    i0 = (arg1 instanceof api.android.widget.ImageButton ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 11:
                    i0 = (arg1 instanceof api.com.google.android.material.textfield.TextInputLayout ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    iA1 = (arg1 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    iA1 = 0;
                    arg1 = null;
                    block = 16; continue;
                case 15:
                    iA1 = 1;
                case 16:
                    return iA1;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D4.m) self).c;
        o1 = ((api.D4.m) self).d;
        ((api.android.widget.TextView) o0).setText(o1);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D4.m) self).b;
                    o1 = api.D4.o.Center;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o0 = ((api.D4.m) self).c;
                    o1 = ((api.D4.m) self).e;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.D4.m) self).d;
                case 3:
                    ((api.android.widget.TextView) o0).setText(o1);
                    return;
                case 4:
                    o0 = ((api.D4.m) self).c;
                    o1 = "";
                    ((api.android.widget.TextView) o0).setText(o1);
                    return;
            }
        }
    }

    /** i(Landroid/view/ViewGroup;Z)V */
    public static void i(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    api.kotlin.jvm.internal.p.d(o2);
                    i3 = ((api.D4.m) self).f(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o2).setEnabled(arg2);
                case 4:
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    ((api.D4.m) self).i(o2, arg2);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D4.m) self).a;
        o1 = api.D4.l.$allocate();
        ((api.D4.l) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D4.m) self).a;
        o1 = api.D4.k.$allocate();
        ((api.D4.k) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }
}
