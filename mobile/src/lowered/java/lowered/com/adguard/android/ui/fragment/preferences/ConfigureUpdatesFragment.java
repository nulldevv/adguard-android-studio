package lowered.com.adguard.android.ui.fragment.preferences;

/** ConfigureUpdatesFragment.kt (com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) */
public final class ConfigureUpdatesFragment {
    /** Lo2/u; */
    public Object catalogHost;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object assistant;
    /** Lz2/b; */
    public Object serialSnackHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o7 = api.o2.FragmentSettingHost.$allocate();
        o4 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$a) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.FragmentSettingHost) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).catalogHost = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$o) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$p) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$q) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.ConfigureUpdatesViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$r) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$s) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).n = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment.M(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) arg1).assistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)Lo2/u; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) arg1).catalogHost;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)LI2/q; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)V */
    public static void G(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) arg1).K();
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) arg1).assistant = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;Landroid/view/View;LC5/b;)V */
    public static void I(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) arg1).N(arg2, arg3);
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = api.e.f.i;
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.Z4.NavigationFragment.p(self, i0, o1, i2, o1);
        return;
    }

    /** L(Landroid/view/View;)V */
    public static void L(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.w;
        o1 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$d) o1).$init(self);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.W1.X.$allocate();
        ((api.W1.X) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** M(LL4/b;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** N(Landroid/view/View;LC5/b;)V */
    public static void N(Object self, Object view, Object holder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i3 = 0, i4 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = holder;
                    o2 = ((api.android.view.View) view).getContext();
                    i3 = api.e.l.M4;
                    o5 = ((api.android.content.Context) o2).getText(i3);
                    o2 = ((api.android.view.View) view).getContext();
                    i3 = api.e.l.L4;
                    o6 = ((api.android.content.Context) o2).getText(i3);
                    o8 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$f) o8).$init(o0);
                    o7 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$g) o7).$init(o0);
                    o2 = api.z2.SerialSnackBundle.$allocate();
                    o9 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$h.e;
                    o10 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$i) o10).$init(o0);
                    o12 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$j) o12).$init(o1);
                    i13 = 64;
                    i14 = 0;
                    o14 = null;
                    i11 = 0;
                    o11 = null;
                    o4 = o2;
                    ((api.z2.SerialSnackBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, i13, o14);
                    o3 = ((api.android.view.View) view).getContext();
                    i4 = api.e.l.O4;
                    o6 = ((api.android.content.Context) o3).getText(i4);
                    o3 = ((api.android.view.View) view).getContext();
                    i4 = api.e.l.N4;
                    o7 = ((api.android.content.Context) o3).getText(i4);
                    o3 = api.z2.SerialSnackBundle.$allocate();
                    o8 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$k) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$l.e;
                    o10 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$m.e;
                    o11 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$n.e;
                    o13 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$e) o13).$init(o1);
                    i14 = 64;
                    i15 = 0;
                    o15 = null;
                    i12 = 0;
                    o12 = null;
                    o5 = o3;
                    ((api.z2.SerialSnackBundle) o5).$init(o6, o7, o8, o9, o10, o11, o12, o13, i14, o15);
                    o1 = new api.z2.SerialSnackBundle[] {(api.z2.SerialSnackBundle) o2, (api.z2.SerialSnackBundle) o3};
                    o1 = api.f7.q.p(o1);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) o0).serialSnackHandler;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = api.z2.SerialSnackHandler.$allocate();
                    o3 = view;
                    ((api.z2.SerialSnackHandler) o2).$init(o3, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) o0).serialSnackHandler = o2;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) o0).serialSnackHandler;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.z2.SerialSnackHandler) o1).d();
                case 4:
                    return;
            }
        }
    }

    /** J()LI2/q; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.ConfigureUpdatesViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.v0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).serialSnackHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.z2.SerialSnackHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).serialSnackHandler = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).assistant = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).getVm();
        i1 = 0;
        o1 = null;
        ((api.I2.ConfigureUpdatesViewModel) o0).setIsFixAutoUpdatesSnackShown(i1);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).getVm();
        ((api.I2.CatalogViewModel) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.i7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.d(savedInstanceState);
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).L(savedInstanceState);
        iA2 = api.e.f.m2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o6 = savedInstanceState;
        o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        iA2 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) o6).setExpanded(iA2);
        savedInstanceState = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i0 = api.e.f.l2;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        o0 = api.e7.Tuples$t.a(savedInstanceState, o0);
        o0 = api.f7.L.e(o0);
        i1 = api.e.f.V5;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = api.e.f.z9;
        o2 = api.java.lang.Integer.valueOf(i2);
        o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
        o1 = api.f7.q.p(o1);
        savedInstanceState = api.e7.Tuples$t.a(savedInstanceState, o1);
        savedInstanceState = api.f7.L.e(savedInstanceState);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o6).i(o0, savedInstanceState);
        iA2 = api.e.f.u7;
        o5 = ((api.android.view.View) view).findViewById(iA2);
        iA2 = api.e.f.V5;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o1 = savedInstanceState;
        o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o4 = savedInstanceState;
        o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView.class);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment) self).getVm();
        savedInstanceState = ((api.I2.ConfigureUpdatesViewModel) savedInstanceState).getConfigureUpdatesLiveData();
        o7 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
        o8 = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b.$allocate();
        o0 = o8;
        o2 = self;
        o3 = view;
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b) o0).$init(o1, o2, o3, o4, o5, o6);
        view = api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$c) view).$init(o8);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o7, view);
        return;
    }
}
