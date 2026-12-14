package lowered.f2;

/** f2.w */
public final class w {
    /** Lf2/w$a; */
    public static Object p;
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object n;
    /** Lb5/c; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f2.w$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.w$a) o0).$init(o1);
        api.f2.w.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.f2.w$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.w$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o3 = api.f2.w$i.$allocate();
        ((api.f2.w$i) o3).$init(self);
        o4 = api.f2.w$j.$allocate();
        ((api.f2.w$j) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.f2.w) self).m = o0;
        return;
    }

    /** B(Lf2/w;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.f2.w.K(arg1, arg2);
        return;
    }

    /** C(Lf2/w;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.f2.w.J(arg1, arg2);
        return;
    }

    /** D(Lf2/w;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.f2.w) arg1).n;
        return arg1;
    }

    /** E(Lf2/w;)Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.f2.w) arg1).I();
        return arg1;
    }

    /** F(Lf2/w;LN4/Q;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.f2.w) arg1).n = arg2;
        return;
    }

    /** G(Lf2/w;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.f2.w) arg1).L(arg2, arg3);
        return arg1;
    }

    /** I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.w) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class);
        return o0;
    }

    /** J(Lf2/w;Landroid/view/View;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg1 = ((api.f2.w) arg1).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).M0();
        return;
    }

    /** K(Lf2/w;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        api.kotlin.jvm.internal.p.d(arg2);
        ((api.f2.w) arg1).M(arg2);
        return;
    }

    /** L(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.f2.w$e.$allocate();
        ((api.f2.w$e) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.w) self).o;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.b5.c) o0).b();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o0).getView();
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = 8;
                    ((api.android.view.View) o0).setVisibility(i2);
                case 7:
                    o0 = ((api.f2.w) self).o;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.b5.c) o0).a();
                case 9:
                    ((api.f2.w) self).o = o1;
                    return;
            }
        }
    }

    /** M(Landroid/view/View;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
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
                    o2 = api.f2.w$f.$allocate();
                    ((api.f2.w$f) o2).$init(self);
                    o3 = "Close all tabs dialog";
                    api.C4.c.a(o0, o3, o1, arg1, o2);
                    return;
            }
        }
    }

    /** N(Ljava/lang/String;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = api.e.f.h2;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    o2 = ((api.f2.w) self).o;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.b5.c) o2).a();
                case 4:
                    o2 = api.a5.h.$allocate();
                    ((api.a5.h) o2).$init(o0);
                    api.kotlin.jvm.internal.p.d(o1);
                    o0 = ((api.a5.b) o2).f(o1);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    i1 = api.e.l.mA;
                    o0 = ((api.a5.b) o0).r(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.j.class);
                    i1 = 1;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.a5.j$a.a(o0, i1, o3, i2, o3);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    i1 = api.e.l.nA;
                    o2 = api.f2.w$g.$allocate();
                    ((api.f2.w$g) o2).$init(self, arg1);
                    arg1 = ((api.a5.e) o0).D(i1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    i0 = 5000;
                    arg1 = ((api.a5.b) arg1).k(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    arg1 = ((api.a5.b) arg1).j();
                    ((api.f2.w) self).o = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.b5.c) arg1).d();
                case 6:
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
        iA3 = api.e.g.m1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        ((api.f2.w) self).H();
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onHiddenChanged(Z)V */
    public static void onHiddenChanged(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onHiddenChanged(arg1);
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.f2.w) self).o;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.b5.c) oA1).a();
                case 3:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.J0;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
        o0 = api.f2.u.$allocate();
        ((api.f2.u) o0).$init(self);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        iA2 = api.e.f.h2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
        o0 = api.f2.v.$allocate();
        ((api.f2.v) o0).$init(self);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        iA2 = api.e.f.U7;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        arg2 = ((api.f2.w) self).I();
        arg2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg2).k0();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = api.f2.w$c.$allocate();
        ((api.f2.w$c) o1).$init(self, arg1);
        arg1 = api.f2.w$d.$allocate();
        ((api.f2.w$d) arg1).$init(o1);
        ((api.g5.l) arg2).observe(o0, arg1);
        arg1 = ((api.f2.w) self).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).V0();
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.f2.w) self).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).K0();
        i0 = 1;
        return i0;
    }
}
