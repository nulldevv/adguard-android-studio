package lowered.f2;

/** f2.f */
public final class f {
    /** Lf2/f$b; */
    public static Object s;
    /** LJ5/a; */
    public Object o;
    /** Landroid/view/View; */
    public Object p;
    /** Lb5/a; */
    public Object q;
    /** Landroid/text/TextWatcher; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f2.f$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.f$b) o0).$init(o1);
        api.f2.f.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.f2.l) self).$init();
        o0 = api.f2.f$l.$allocate();
        ((api.f2.f$l) o0).$init(self);
        ((api.f2.f) self).r = o0;
        return;
    }

    /** U(Lf2/f;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        api.f2.f.f0(arg1, arg2);
        return;
    }

    /** V(Lcom/adguard/android/ui/view/ConstructIEII;Lf2/f;Landroid/view/View;)V */
    public static void V(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.f.g0(arg1, arg2, arg3);
        return;
    }

    /** W(Lf2/f;Landroid/view/View;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.f.j0(arg1, arg2, arg3);
        return;
    }

    /** X(Lf2/f;Landroid/view/View;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.f.k0(arg1, arg2, arg3);
        return;
    }

    /** Y(Landroid/view/View;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.f2.f.n0(arg1, arg2, arg3);
        return arg1;
    }

    /** Z(Lf2/f;)Landroid/view/View; */
    public static Object Z(Object arg1) throws Throwable {
        arg1 = ((api.f2.f) arg1).p;
        return arg1;
    }

    /** a0(Lf2/f;LK2/a$a;Landroid/widget/ImageView;)V */
    public static void a0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.f) arg1).c0(arg2, arg3);
        return;
    }

    /** b0(Lf2/f;Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V */
    public static void b0(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.f2.f) arg1).d0(arg2, arg3, arg4, arg5);
        return;
    }

    /** f0(Lf2/f;Landroid/view/View;)V */
    public static void f0(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg1 = ((api.f2.l) arg1).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).P0();
        return;
    }

    /** g0(Lcom/adguard/android/ui/view/ConstructIEII;Lf2/f;Landroid/view/View;)V */
    public static void g0(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        ((api.android.view.View) arg1).clearFocus();
        api.com.adguard.mobile.multikit.common.ui.extension.i.f(arg2);
        ((api.f2.l) arg2).T();
        return;
    }

    /** j0(Lf2/f;Landroid/view/View;Landroid/view/View;)V */
    public static void j0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = ((api.f2.l) arg1).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg3).e1();
        api.kotlin.jvm.internal.p.d(arg2);
        iA2 = 1;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.W4.r.b(arg2, i1, iA2, o0);
        arg1 = ((api.f2.l) arg1).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).H0();
        return;
    }

    /** k0(Lf2/f;Landroid/view/View;Landroid/view/View;)V */
    public static void k0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg1 = ((api.f2.l) arg1).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).e1();
        api.kotlin.jvm.internal.p.d(arg2);
        iA0 = 1;
        iA2 = 0;
        arg3 = null;
        i0 = 0;
        o0 = null;
        api.W4.r.b(arg2, i0, iA0, arg3);
        return;
    }

    /** n0(Landroid/view/View;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object n0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$bottomBar";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = "windowInsets";
                    api.kotlin.jvm.internal.p.g(arg3, arg2);
                    iA1 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(iA1);
                    o0 = "getInsets(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
                    o1 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(i1);
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    iA1 = ((api.androidx.core.graphics.Insets) arg2).bottom;
                    i0 = 0;
                    o0 = null;
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.core.graphics.Insets) o1).bottom;
                    iA1 = iA1 - i1;
                    i0 = api.z7.l.c(iA1, i0);
                case 2:
                    iA1 = ((api.android.view.View) arg1).getPaddingLeft();
                    i1 = ((api.android.view.View) arg1).getPaddingTop();
                    i2 = ((api.android.view.View) arg1).getPaddingRight();
                    ((api.android.view.View) arg1).setPadding(iA1, i1, i2, i0);
                    return arg3;
            }
        }
    }

    /** D()Lz/e; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.PrivateBrowserScreen;
        return o0;
    }

    /** J(Ljava/lang/String;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.f2.l) self).I();
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.O0(o0, arg1, i3, i1, o2);
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.f2.l) self).I();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).g1(o1);
        return;
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.l) self).F();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.view.ConstructIEII) o1).getText();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.lang.Object) o1).$toString();
                    block = 4; continue;
                case 3:
                    o1 = o2;
                case 4:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).k1(o2, o1);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.f) self).D();
        return o0;
    }

    /** c0(LK2/a$a;Landroid/widget/ImageView;)V */
    public static void c0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K2.a$a) arg1).d();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.f2.f) self).p;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    api.W4.r.c(o0);
                    block = 5; continue;
                case 3:
                    o0 = ((api.f2.f) self).p;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i3 = 0;
                    o3 = null;
                    api.W4.r.b(o0, i3, i2, o1);
                case 5:
                    i0 = (arg1 instanceof api.K2.a$a$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.K2.a$a$a.class);
                    i0 = ((api.K2.a$a$a) o0).f();
                    i0 = ((api.f2.l) self).H(i0);
                    ((api.android.widget.ImageView) arg2).setImageResource(i0);
                    arg2 = ((api.f2.f) self).o;
                    if (arg2 == null) { block = 11; continue; }
                case 7:
                    o0 = api.f2.f$a.HomeWithTabs;
                    ((api.J5.a) arg2).a(o0);
                    block = 11; continue;
                case 8:
                    iA2 = (arg1 instanceof api.K2.a$a$b ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    arg2 = ((api.f2.f) self).o;
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    o0 = api.f2.f$a.HomeWithoutTabs;
                    ((api.J5.a) arg2).a(o0);
                case 11:
                    iA1 = ((api.K2.a$a) arg1).e();
                    if (iA1 != 0) { block = 16; continue; }
                case 12:
                    arg1 = ((api.f2.l) self).F();
                    if (arg1 == null) { block = 15; continue; }
                case 13:
                    arg1 = ((api.com.adguard.android.ui.view.ConstructIEII) arg1).getEditTextView();
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    l3 = 0L;
                    api.W4.k.f(arg1, l3, i2, o1);
                case 15:
                    return;
                case 16:
                    ((api.f2.f) self).p0();
                    return;
            }
        }
    }

    /** d0(Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V */
    public static void d0(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.f2.f) self).o;
                    if (oA2 == null) { block = 5; continue; }
                case 2:
                    o0 = api.f2.f$a.SearchWithSuggestions;
                    ((api.J5.a) oA2).a(o0);
                    block = 5; continue;
                case 3:
                    oA2 = ((api.f2.f) self).o;
                    if (oA2 == null) { block = 5; continue; }
                case 4:
                    o0 = api.f2.f$a.SearchWithoutSuggestions;
                    ((api.J5.a) oA2).a(o0);
                case 5:
                    if (arg3 != 0) { block = 8; continue; }
                case 6:
                    oA2 = ((api.f2.l) self).G();
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    api.W4.r.c(oA2);
                case 8:
                    oA2 = ((api.f2.l) self).E();
                    if (oA2 == null) { block = 10; continue; }
                case 9:
                    ((api.N4.Q) oA2).a();
                    return;
                case 10:
                    arg1 = ((api.f2.l) self).P(arg1, arg4);
                    ((api.f2.l) self).M(arg1);
                    return;
            }
        }
    }

    /** e0(Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/ImageView;)V */
    public static void e0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.f2.l) self).I();
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).j0();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        o2 = api.f2.f$c.$allocate();
        ((api.f2.f$c) o2).$init(self, arg2, arg1);
        arg1 = api.f2.f$e.$allocate();
        ((api.f2.f$e) arg1).$init(o2);
        ((api.g5.l) o0).observe(o1, arg1);
        return;
    }

    /** h0(Ljava/lang/String;)V */
    public static void h0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.f2.l) self).I();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).X0(o1, arg1);
        return;
    }

    /** i0(Landroid/view/View;)V */
    public static void i0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.f.k9;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        ((api.f2.f) self).p = arg1;
        i0 = api.e.f.i2;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o1 = api.f2.d.$allocate();
        ((api.f2.d) o1).$init(self, arg1);
        ((api.android.view.View) o0).setOnClickListener(o1);
        i0 = api.e.f.b;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o1 = api.f2.e.$allocate();
        ((api.f2.e) o1).$init(self, arg1);
        ((api.android.view.View) o0).setOnClickListener(o1);
        return;
    }

    /** l0(Landroid/view/ViewGroup;Landroid/widget/Space;Landroid/view/ViewGroup;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V */
    public static void l0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.l) self).F();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.J5.b.$allocate();
                    ((api.J5.b) o1).$init(o0);
                    o0 = api.f2.f$a.HomeWithoutTabs;
                    o14 = api.f2.f$f.$allocate();
                    o2 = o14;
                    o3 = arg5;
                    o4 = arg4;
                    o5 = self;
                    o6 = arg3;
                    o7 = arg1;
                    o8 = arg2;
                    o9 = arg6;
                    o10 = arg7;
                    o11 = arg8;
                    o12 = arg9;
                    o13 = arg10;
                    ((api.f2.f$f) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13);
                    o0 = ((api.J5.b) o1).a(o0, o14);
                    o1 = api.f2.f$a.HomeWithTabs;
                    o14 = api.f2.f$g.$allocate();
                    o2 = o14;
                    ((api.f2.f$g) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13);
                    o0 = ((api.J5.b) o0).a(o1, o14);
                    o1 = api.f2.f$a.SearchWithoutSuggestions;
                    o12 = api.f2.f$h.$allocate();
                    o2 = o12;
                    o3 = self;
                    o4 = arg5;
                    o5 = arg4;
                    o7 = arg6;
                    o8 = arg7;
                    o9 = arg8;
                    o10 = arg9;
                    o11 = arg10;
                    ((api.f2.f$h) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11);
                    o0 = ((api.J5.b) o0).a(o1, o12);
                    o1 = api.f2.f$a.SearchWithSuggestions;
                    o12 = api.f2.f$i.$allocate();
                    o2 = o12;
                    ((api.f2.f$i) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11);
                    o0 = ((api.J5.b) o0).a(o1, o12);
                    o0 = ((api.J5.b) o0).b();
                    o1 = self;
                    ((api.f2.f) o1).o = o0;
                    return;
            }
        }
    }

    /** m0()V */
    public static void m0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).k();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = api.e.f.v1;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = api.f2.c.$allocate();
                    ((api.f2.c) o2).$init(o1);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o2);
                    return;
            }
        }
    }

    /** o0(Landroid/view/View;)V */
    public static void o0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a5.h.$allocate();
                    ((api.a5.h) o0).$init(arg1);
                    arg1 = ((api.a5.b) o0).f(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    i0 = api.e.l.kA;
                    arg1 = ((api.a5.b) arg1).r(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.j.class);
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    arg1 = api.a5.j$a.a(arg1, i0, o1, i2, o1);
                    i0 = api.e.e.K0;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.a5.j$a.b(arg1, i0, i3, i2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    arg1 = ((api.a5.b) arg1).j();
                    arg1 = bridge.Runtime.cast(arg1, api.b5.a.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.c) arg1).d();
                    o1 = arg1;
                case 2:
                    ((api.f2.f) self).q = o1;
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.s0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.f2.f) self).r;
                    ((api.com.adguard.android.ui.view.ConstructIEII) o0).r(o1);
                case 2:
                    o0 = ((api.f2.f) self).q;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.b5.c) o0).a();
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.f2.f) self).q = o0;
                    ((api.f2.f) self).o = o0;
                    ((api.f2.f) self).p = o0;
                    ((api.f2.l) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = self;
                    o12 = arg1;
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(o12, o0);
                    ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) o12).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.view.ConstructIEII.class);
                    ((api.f2.l) o11).N(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.f2.f) o11).r;
                    ((api.com.adguard.android.ui.view.ConstructIEII) o0).k(o1);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.f2.l) o11).B(o0);
                case 4:
                    i1 = api.e.f.v1;
                    o13 = ((api.android.view.View) o12).findViewById(i1);
                    i1 = api.e.f.s7;
                    o1 = ((api.android.view.View) o12).findViewById(i1);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    i1 = api.e.f.y7;
                    o1 = ((api.android.view.View) o12).findViewById(i1);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.progressindicator.LinearProgressIndicator.class);
                    i1 = api.e.f.A8;
                    o1 = ((api.android.view.View) o12).findViewById(i1);
                    o14 = o1;
                    o14 = bridge.Runtime.cast(o14, api.androidx.recyclerview.widget.RecyclerView.class);
                    i1 = api.e.f.L8;
                    o1 = ((api.android.view.View) o12).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i2 = api.e.f.S8;
                    o2 = ((api.android.view.View) o12).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.Space.class);
                    i4 = api.e.f.z9;
                    ((api.android.view.View) o12).findViewById(i4);
                    i4 = api.e.f.c2;
                    o4 = ((api.android.view.View) o1).findViewById(i4);
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.android.widget.ImageView.class);
                    i4 = api.e.f.m1;
                    o4 = ((api.android.view.View) o1).findViewById(i4);
                    o8 = o4;
                    o8 = bridge.Runtime.cast(o8, api.android.widget.ImageView.class);
                    i4 = api.e.f.W3;
                    o4 = ((api.android.view.View) o1).findViewById(i4);
                    o9 = o4;
                    o9 = bridge.Runtime.cast(o9, api.android.widget.ImageView.class);
                    i4 = api.e.f.Y7;
                    o4 = ((api.android.view.View) o1).findViewById(i4);
                    o7 = o4;
                    o7 = bridge.Runtime.cast(o7, api.android.widget.ImageView.class);
                    i4 = api.e.f.q9;
                    o4 = ((api.android.view.View) o1).findViewById(i4);
                    o15 = o4;
                    o15 = bridge.Runtime.cast(o15, api.android.widget.ImageView.class);
                    o4 = ((api.f2.l) self).I();
                    i4 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o4).o0();
                    i4 = ((api.f2.l) o11).H(i4);
                    ((api.android.widget.ImageView) o15).setImageResource(i4);
                    api.kotlin.jvm.internal.p.d(o0);
                    o4 = api.f2.f$d.$allocate();
                    ((api.f2.f$d) o4).$init(o0, o11);
                    api.G2.b.a(o0, o4);
                    o4 = api.f2.a.$allocate();
                    ((api.f2.a) o4).$init(o11);
                    ((api.android.view.View) o15).setOnClickListener(o4);
                    o4 = api.f2.b.$allocate();
                    ((api.f2.b) o4).$init(o0, o11);
                    ((api.android.view.View) o6).setOnClickListener(o4);
                    api.kotlin.jvm.internal.p.d(o1);
                    api.kotlin.jvm.internal.p.d(o2);
                    api.kotlin.jvm.internal.p.d(o3);
                    api.kotlin.jvm.internal.p.d(o14);
                    api.kotlin.jvm.internal.p.d(o5);
                    api.kotlin.jvm.internal.p.d(o6);
                    api.kotlin.jvm.internal.p.d(o7);
                    api.kotlin.jvm.internal.p.d(o8);
                    api.kotlin.jvm.internal.p.d(o9);
                    api.kotlin.jvm.internal.p.d(o15);
                    o0 = self;
                    o4 = o14;
                    o10 = o15;
                    ((api.f2.f) o0).l0(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    ((api.f2.f) o11).e0(o14, o15);
                    ((api.f2.l) self).Q(arg1);
                    o0 = ((api.f2.l) self).I();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).T0();
                    ((api.f2.f) self).m0();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o1 = "flag_show_data_cleared_snack";
                    i0 = ((api.android.os.BaseBundle) o0).getBoolean(o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.p.d(o13);
                    ((api.f2.f) o11).o0(o13);
                case 7:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = "flag_show_tab_closed_snack";
                    i0 = ((api.android.os.BaseBundle) o0).getBoolean(o1);
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o2 = "extra_closed_tab_session_id";
                    o1 = ((api.android.os.BaseBundle) o1).getString(o2);
                    block = 13; continue;
                case 12:
                    i1 = 0;
                    o1 = null;
                case 13:
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    api.kotlin.jvm.internal.p.d(o13);
                    ((api.f2.f) o11).q0(o12, o13, o1);
                case 16:
                    ((api.f2.f) self).i0(arg1);
                    return;
            }
        }
    }

    /** p0()V */
    public static void p0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.y4.f.FollowParent;
                    o2 = api.f2.f$j.$allocate();
                    ((api.f2.f$j) o2).$init(o0, self);
                    o3 = "Set browser default";
                    i4 = 0;
                    o4 = null;
                    api.C4.c.a(o0, o3, o1, o4, o2);
                    return;
            }
        }
    }

    /** q0(Landroid/view/View;Landroid/view/View;Ljava/lang/String;)V */
    public static void q0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = api.a5.h.$allocate();
        ((api.a5.h) o0).$init(arg1);
        arg1 = ((api.a5.b) o0).f(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
        iA2 = api.e.l.mA;
        arg1 = ((api.a5.b) arg1).r(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.a5.j.class);
        iA2 = 0;
        arg2 = null;
        i0 = 2;
        i1 = 1;
        arg1 = api.a5.j$a.a(arg1, i1, arg2, i0, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
        iA2 = api.e.l.nA;
        o0 = api.f2.f$k.$allocate();
        ((api.f2.f$k) o0).$init(self, arg3);
        arg1 = ((api.a5.e) arg1).D(iA2, o0);
        arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
        iA2 = 5000;
        arg1 = ((api.a5.b) arg1).k(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
        ((api.a5.b) arg1).y();
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.f2.l) self).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).I0();
        i0 = 1;
        return i0;
    }

    /** z(Lf2/l$a;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cancelSearchStrategy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.f2.l) self).F();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.f2.f) self).r;
                    ((api.f2.l) self).A(arg1, o0);
                case 2:
                    arg1 = ((api.f2.l) self).I();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).S(o0);
                    return;
            }
        }
    }
}
