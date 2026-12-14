package lowered.f4;

/** f4.e */
public final class e {
    /** Lf4/e$a; */
    public static Object m;
    /** Ly4/c; */
    public Object a;
    /** Landroid/view/View; */
    public Object b;
    /** Landroid/widget/ScrollView; */
    public Object c;
    /** Landroid/view/View; */
    public Object d;
    /** Landroid/view/Window; */
    public Object e;
    public int f;
    public boolean g;
    /** Lf4/e$b; */
    public Object h;
    /** Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;
    public boolean k;
    /** Landroid/view/View$OnLayoutChangeListener; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f4.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f4.e$a) o0).$init(o1);
        api.f4.e.m = o0;
        return;
    }

    /** <init>(Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "fragment";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.y4.c.$allocate();
        ((api.y4.c) o0).$init(arg1);
        ((api.f4.e) self).a = o0;
        arg1 = api.n2.a.a;
        iA1 = ((api.n2.a) arg1).k();
        iA1 = iA1 ^ 1;
        ((api.f4.e) self).g = iA1;
        arg1 = api.f4.e$b$a.a;
        ((api.f4.e) self).h = arg1;
        arg1 = api.f4.c.$allocate();
        ((api.f4.c) arg1).$init(self);
        ((api.f4.e) self).l = arg1;
        return;
    }

    /** a(Lf4/e;)V */
    public static void a(Object arg1) throws Throwable {
        api.f4.e.o(arg1);
        return;
    }

    /** b(Lf4/e;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.f4.e.s(arg1, arg2, arg3);
        return arg1;
    }

    /** c(Lf4/e;Landroid/view/View;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f4.e.q(arg1, arg2, arg3);
        return;
    }

    /** d(Lf4/e;Landroid/view/View;IIIIIIII)V */
    public static void d(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        api.f4.e.n(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** e(Lf4/e;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.f4.e) arg1).k();
        return;
    }

    /** n(Lf4/e;Landroid/view/View;IIIIIIII)V */
    public static void n(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg6 = arg6 - arg4;
                    arg10 = arg10 - arg8;
                    if (arg6 == arg10) { block = 5; continue; }
                case 1:
                    arg2 = ((api.f4.e) arg1).h;
                    iA1 = (arg2 instanceof api.f4.e$b$b ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    iA1 = ((api.f4.e) arg1).k;
                    if (iA1 != 0) { block = 5; continue; }
                case 3:
                    arg2 = ((api.f4.e) arg1).d;
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    arg3 = 1;
                    ((api.f4.e) arg1).k = arg3;
                    oA2 = api.f4.d.$allocate();
                    ((api.f4.d) oA2).$init(arg1);
                    api.androidx.core.view.OneShotPreDrawListener.add(arg2, oA2);
                case 5:
                    return;
            }
        }
    }

    /** o(Lf4/e;)V */
    public static void o(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.f4.e) arg1).k = i0;
        ((api.f4.e) arg1).f();
        return;
    }

    /** q(Lf4/e;Landroid/view/View;Landroid/view/View;)V */
    public static void q(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg3 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.f4.e) arg1).h;
                    i0 = (o0 instanceof api.f4.e$b$b ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    if (arg2 == arg3) { block = 4; continue; }
                case 3:
                    ((api.f4.e) arg1).j();
                    ((api.f4.e) arg1).i(arg3);
                case 4:
                    ((api.f4.e) arg1).f();
                case 5:
                    return;
            }
        }
    }

    /** s(Lf4/e;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object s(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = "insets";
        api.kotlin.jvm.internal.p.f(arg3, arg2);
        iA1 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
        arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(iA1);
        iA1 = ((api.androidx.core.graphics.Insets) arg2).bottom;
        ((api.f4.e) arg1).l(iA1);
        return arg3;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f4.e) self).c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.f4.e) self).d;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.f4.e) self).h;
                    i3 = (o2 instanceof api.f4.e$b$b ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.f4.e$b$b.class);
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o3 = ((api.android.view.View) o0).findFocus();
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o0 = ((api.android.view.View) o0).getRootView();
                    i0 = ((api.android.view.View) o0).getHeight();
                    i4 = 2;
                    o4 = new int[i4];
                    ((api.android.view.View) o3).getLocationInWindow(o4);
                    i5 = 1;
                    i4 = ((int[]) o4)[i5];
                    if (i4 >= 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    i3 = ((api.android.view.View) o3).getHeight();
                    i4 = i4 + i3;
                    i3 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o1).getTranslationY());
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = ((api.f4.e$b$b) o2).a();
                    if (i4 <= 0) { block = 15; continue; }
                case 14:
                    i2 = ((api.f4.e$b$b) o2).a();
                    i0 = i0 - i2;
                    i0 = Float.floatToRawIntBits((float) i0);
                    block = 16; continue;
                case 15:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = 0x3f0ccccd;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                case 16:
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    if (i2 <= 0) { block = 18; continue; }
                case 17:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    block = 19; continue;
                case 18:
                    i0 = 0;
                    o0 = null;
                case 19:
                    ((api.f4.e) self).h(o1, Float.intBitsToFloat(i0));
                    return;
            }
        }
    }

    /** g(Landroid/view/View;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "scrollableView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.f4.e) self).a;
                    o0 = ((api.y4.c) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i2 = (arg1 instanceof api.android.widget.ScrollView ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ScrollView.class);
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    ((api.f4.e) self).b = o0;
                    ((api.f4.e) self).c = arg1;
                    ((api.f4.e) self).d = o2;
                    arg1 = api.f4.e$c.$allocate();
                    ((api.f4.e$c) arg1).$init(self, o0);
                    ((api.android.view.View) o0).addOnAttachStateChangeListener(arg1);
                    arg1 = api.n2.a.a;
                    iA1 = ((api.n2.a) arg1).g();
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    arg1 = ((api.android.app.Activity) o1).getWindow();
                    ((api.f4.e) self).e = arg1;
                    o0 = ((api.android.view.Window) arg1).getAttributes();
                    i0 = ((api.android.view.WindowManager$LayoutParams) o0).softInputMode;
                    ((api.f4.e) self).f = i0;
                    i0 = i0 & -241;
                    i0 = i0 | 16;
                    ((api.android.view.Window) arg1).setSoftInputMode(i0);
                    return;
                case 15:
                    ((api.f4.e) self).r(o1, o0);
                    ((api.f4.e) self).p(o0);
                    return;
            }
        }
    }

    /** h(Landroid/view/View;F)V */
    public static void h(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.view.View) arg1).animate();
                    ((api.android.view.ViewPropertyAnimator) o0).cancel();
                    arg1 = ((api.android.view.View) arg1).animate();
                    arg1 = ((api.android.view.ViewPropertyAnimator) arg1).translationY(Float.intBitsToFloat(bits2));
                    l0 = 200L;
                    arg1 = ((api.android.view.ViewPropertyAnimator) arg1).setDuration(l0);
                    ((api.android.view.ViewPropertyAnimator) arg1).start();
                    return;
            }
        }
    }

    /** i(Landroid/view/View;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f4.e) self).j;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.f4.e) self).j();
                    ((api.f4.e) self).j = arg1;
                    o0 = ((api.f4.e) self).l;
                    ((api.android.view.View) arg1).addOnLayoutChangeListener(o0);
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f4.e) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.f4.e) self).l;
                    ((api.android.view.View) o0).removeOnLayoutChangeListener(o1);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.f4.e) self).j = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.f4.e) self).k = i0;
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.a.a;
                    i0 = ((api.n2.a) o0).g();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.f4.e) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.Window) o0).getAttributes();
                    i3 = ((api.f4.e) self).f;
                    ((api.android.view.WindowManager$LayoutParams) o2).softInputMode = i3;
                    ((api.android.view.Window) o0).setAttributes(o2);
                case 3:
                    ((api.f4.e) self).e = o1;
                    ((api.f4.e) self).b = o1;
                    ((api.f4.e) self).c = o1;
                    ((api.f4.e) self).d = o1;
                    return;
                case 4:
                    ((api.f4.e) self).j();
                    o0 = ((api.f4.e) self).d;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.android.view.View) o0).animate();
                    ((api.android.view.ViewPropertyAnimator) o2).cancel();
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i2));
                case 6:
                    o0 = ((api.f4.e) self).b;
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    i2 = ((api.android.view.ViewTreeObserver) o0).isAlive();
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.f4.e) self).i;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.android.view.ViewTreeObserver) o0).removeOnGlobalFocusChangeListener(o2);
                case 11:
                    ((api.f4.e) self).i = o1;
                    o0 = ((api.f4.e) self).b;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
                case 13:
                    i0 = ((api.f4.e) self).g;
                    if (i0 == 0) { block = 23; continue; }
                case 14:
                    o0 = ((api.f4.e) self).b;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.android.view.View) o0).getContext();
                    block = 17; continue;
                case 16:
                    o0 = o1;
                case 17:
                    i2 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    block = 20; continue;
                case 19:
                    o0 = o1;
                case 20:
                    if (o0 == null) { block = 23; continue; }
                case 21:
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    i2 = 1;
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(o0, i2);
                case 23:
                    ((api.f4.e) self).b = o1;
                    ((api.f4.e) self).c = o1;
                    ((api.f4.e) self).d = o1;
                    return;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f4.e) self).h;
                    i1 = (o0 instanceof api.f4.e$b$b ? 1 : 0);
                    if (arg1 <= 0) { block = 13; continue; }
                case 1:
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    i2 = (o0 instanceof api.f4.e$b$b ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.f4.e$b$b.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = ((api.f4.e$b$b) o0).a();
                    if (i0 != arg1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = api.f4.e$b$b.$allocate();
                    ((api.f4.e$b$b) o0).$init(arg1);
                    ((api.f4.e) self).h = o0;
                    if (i1 != 0) { block = 12; continue; }
                case 9:
                    oA1 = ((api.f4.e) self).c;
                    if (oA1 == null) { block = 12; continue; }
                case 10:
                    oA1 = ((api.android.view.View) oA1).findFocus();
                    if (oA1 == null) { block = 12; continue; }
                case 11:
                    ((api.f4.e) self).i(oA1);
                case 12:
                    ((api.f4.e) self).f();
                    block = 23; continue;
                case 13:
                    if (i1 != 0) { block = 19; continue; }
                case 14:
                    arg1 = ((api.f4.e) self).m();
                    if (arg1 == 0) { block = 23; continue; }
                case 15:
                    oA1 = api.f4.e$b$b.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.f4.e$b$b) oA1).$init(i0);
                    ((api.f4.e) self).h = oA1;
                    oA1 = ((api.f4.e) self).c;
                    if (oA1 == null) { block = 18; continue; }
                case 16:
                    oA1 = ((api.android.view.View) oA1).findFocus();
                    if (oA1 == null) { block = 18; continue; }
                case 17:
                    ((api.f4.e) self).i(oA1);
                case 18:
                    ((api.f4.e) self).f();
                    block = 23; continue;
                case 19:
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    arg1 = ((api.f4.e) self).m();
                    if (arg1 != 0) { block = 23; continue; }
                case 21:
                    oA1 = api.f4.e$b$a.a;
                    ((api.f4.e) self).h = oA1;
                    ((api.f4.e) self).j();
                    oA1 = ((api.f4.e) self).d;
                    if (oA1 == null) { block = 23; continue; }
                case 22:
                    i0 = 0;
                    o0 = null;
                    ((api.f4.e) self).h(oA1, Float.intBitsToFloat(i0));
                case 23:
                    return;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f4.e) self).b;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.androidx.core.view.ViewCompat.getRootWindowInsets(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) o0).isVisible(i1);
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** p(Landroid/view/View;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.f4.b.$allocate();
        ((api.f4.b) o0).$init(self);
        ((api.f4.e) self).i = o0;
        arg1 = ((api.android.view.View) arg1).getViewTreeObserver();
        ((api.android.view.ViewTreeObserver) arg1).addOnGlobalFocusChangeListener(o0);
        return;
    }

    /** r(Landroid/app/Activity;Landroid/view/View;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f4.e) self).g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    i0 = 0;
                    o0 = null;
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(arg1, i0);
                case 2:
                    arg1 = api.f4.a.$allocate();
                    ((api.f4.a) arg1).$init(self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(arg2, arg1);
                    api.androidx.core.view.ViewCompat.requestApplyInsets(arg2);
                    return;
            }
        }
    }
}
