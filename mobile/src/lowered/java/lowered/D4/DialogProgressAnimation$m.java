package lowered.D4;

/** DialogProgressAnimation.kt (D4.m) */
public final class DialogProgressAnimation$m {
    /** Landroid/view/ViewGroup; */
    public Object rootView;
    /** LD4/o; */
    public Object progressBarSide;
    /** Landroid/widget/Button; */
    public Object button;
    /** Ljava/lang/CharSequence; */
    public Object text;
    /** Ljava/lang/CharSequence; */
    public Object progressText;
    /** LD4/n; */
    public Object disableStrategy;
    /** Landroid/widget/ProgressBar; */
    public Object progressBar;

    /** <init>(Landroid/view/ViewGroup;LD4/o;Landroid/widget/Button;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILD4/n;)V */
    public static void initialize(Object self, Object rootView, Object progressBarSide, Object button, Object text, Object progressText, int color, Object disableStrategy) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        o0 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
        o0 = "progressBarSide";
        api.kotlin.jvm.internal.Intrinsics.g(progressBarSide, o0);
        o0 = "button";
        api.kotlin.jvm.internal.Intrinsics.g(button, o0);
        o0 = "text";
        api.kotlin.jvm.internal.Intrinsics.g(text, o0);
        o0 = "disableStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(disableStrategy, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D4.DialogProgressAnimation$m) self).rootView = rootView;
        ((api.D4.DialogProgressAnimation$m) self).progressBarSide = progressBarSide;
        ((api.D4.DialogProgressAnimation$m) self).button = button;
        ((api.D4.DialogProgressAnimation$m) self).text = text;
        ((api.D4.DialogProgressAnimation$m) self).progressText = progressText;
        ((api.D4.DialogProgressAnimation$m) self).disableStrategy = disableStrategy;
        progressBarSide = api.android.widget.ProgressBar.$allocate();
        rootView = ((api.android.view.View) rootView).getContext();
        ((api.android.widget.ProgressBar) progressBarSide).$init(rootView);
        rootView = ((api.android.view.View) progressBarSide).getRootView();
        rootView = ((api.android.view.View) rootView).getContext();
        iA3 = api.i3.e.g;
        rootView = api.androidx.core.content.ContextCompat.getDrawable(rootView, iA3);
        ((api.android.widget.ProgressBar) progressBarSide).setIndeterminateDrawable(rootView);
        rootView = ((api.android.widget.ProgressBar) progressBarSide).getIndeterminateDrawable();
        button = api.android.graphics.PorterDuffColorFilter.$allocate();
        text = api.android.graphics.PorterDuff$Mode.SRC_IN;
        ((api.android.graphics.PorterDuffColorFilter) button).$init(color, text);
        ((api.android.graphics.drawable.Drawable) rootView).setColorFilter(button);
        iA1 = 0;
        rootView = null;
        ((api.android.view.View) progressBarSide).setAlpha(Float.intBitsToFloat(iA1));
        iA1 = 8;
        ((api.android.view.View) progressBarSide).setVisibility(iA1);
        ((api.D4.DialogProgressAnimation$m) self).progressBar = progressBarSide;
        return;
    }

    /** a(LD4/m;)V */
    public static void a(Object arg1) throws Throwable {
        api.D4.DialogProgressAnimation$m.j(arg1);
        return;
    }

    /** b(LD4/m;)V */
    public static void b(Object arg1) throws Throwable {
        api.D4.DialogProgressAnimation$m.k(arg1);
        return;
    }

    /** c(LD4/m;)V */
    public static void c(Object arg1) throws Throwable {
        ((api.D4.DialogProgressAnimation$m) arg1).g();
        return;
    }

    /** d(LD4/m;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.D4.DialogProgressAnimation$m) arg1).h();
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.D4.DialogProgressAnimation$m) arg1).progressBar;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    o0 = ((api.D4.DialogProgressAnimation$m) arg1).progressBar;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o2 = ((api.D4.DialogProgressAnimation$m) arg1).progressBar;
                    o8 = api.D4.DialogProgressAnimation$a$m$a.$allocate();
                    ((api.D4.DialogProgressAnimation$a$m$a) o8).$init(arg1);
                    i9 = 14;
                    i10 = 0;
                    o10 = null;
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    l6 = 0L;
                    api.h5.Animation.g(o2, i3, l4, l6, o8, i9, o10);
                    o0 = ((api.D4.DialogProgressAnimation$m) arg1).disableStrategy;
                    o2 = api.D4.DialogProgressAnimation$b$n$b.a;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.D4.DialogProgressAnimation$m) arg1).rootView;
                    ((api.D4.DialogProgressAnimation$m) arg1).i(o0, i1);
                    block = 4; continue;
                case 2:
                    o2 = api.D4.DialogProgressAnimation$a$n$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.D4.DialogProgressAnimation$m) arg1).rootView;
                    api.W4.ViewGroupExtensions.a(arg1, i1);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o1 = ((api.D4.DialogProgressAnimation$m) arg1).progressBar;
                    o7 = api.D4.DialogProgressAnimation$b$m$b.$allocate();
                    ((api.D4.DialogProgressAnimation$b$m$b) o7).$init(arg1);
                    i8 = 14;
                    i9 = 0;
                    o9 = null;
                    i2 = 0;
                    o2 = null;
                    l3 = 0L;
                    l5 = 0L;
                    api.h5.Animation.k(o1, i2, l3, l5, o7, i8, o9);
                    o0 = ((api.D4.DialogProgressAnimation$m) arg1).disableStrategy;
                    o1 = api.D4.DialogProgressAnimation$b$n$b.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.D4.DialogProgressAnimation$m) arg1).rootView;
                    ((api.D4.DialogProgressAnimation$m) arg1).i(o0, i2);
                    block = 4; continue;
                case 2:
                    o1 = api.D4.DialogProgressAnimation$a$n$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.D4.DialogProgressAnimation$m) arg1).rootView;
                    api.W4.ViewGroupExtensions.a(arg1, i2);
                case 4:
                    return;
            }
        }
    }

    /** e()Landroid/widget/ProgressBar; */
    public static Object getProgressBar(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D4.DialogProgressAnimation$m) self).progressBar;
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
        o0 = ((api.D4.DialogProgressAnimation$m) self).button;
        o1 = ((api.D4.DialogProgressAnimation$m) self).text;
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
                    o0 = ((api.D4.DialogProgressAnimation$m) self).progressBarSide;
                    o1 = api.D4.Buttons$o.Center;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o0 = ((api.D4.DialogProgressAnimation$m) self).button;
                    o1 = ((api.D4.DialogProgressAnimation$m) self).progressText;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.D4.DialogProgressAnimation$m) self).text;
                case 3:
                    ((api.android.widget.TextView) o0).setText(o1);
                    return;
                case 4:
                    o0 = ((api.D4.DialogProgressAnimation$m) self).button;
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
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i3 = ((api.D4.DialogProgressAnimation$m) self).f(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o2).setEnabled(arg2);
                case 4:
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    ((api.D4.DialogProgressAnimation$m) self).i(o2, arg2);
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
        o0 = ((api.D4.DialogProgressAnimation$m) self).rootView;
        o1 = api.D4.l.$allocate();
        ((api.D4.l) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D4.DialogProgressAnimation$m) self).rootView;
        o1 = api.D4.k.$allocate();
        ((api.D4.k) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }
}
