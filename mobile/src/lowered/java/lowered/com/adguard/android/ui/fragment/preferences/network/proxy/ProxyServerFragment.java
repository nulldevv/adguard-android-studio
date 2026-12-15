package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) */
public final class ProxyServerFragment {
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Landroid/widget/ImageView; */
    public Object infoButton;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$l.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$m) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$n) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$o) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.ProxyServerViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$p) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$q) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).n = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.N(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).searchView;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)LA2/b; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)LI2/V; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).getVm();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;ILandroid/os/Bundle;)V */
    public static void G(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).O(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LC5/b;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).P(arg2);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Lcom/adguard/corelibs/network/OutboundProxyMode;)Ljava/lang/String; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg1).Q(arg2);
        return arg1;
    }

    /** L()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** N(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroid/view/View;)V */
    public static void N(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "$this_apply";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    o1 = ((api.android.view.View) arg1).getContext();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.g5.Navigation.a;
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) arg2).getLinks();
                    o2 = ((api.D1.Links) arg2).y();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o3 = arg1;
                    api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
                case 2:
                    return;
            }
        }
    }

    /** O(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object O(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g) o0).$init(self, configurationHolder);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** P(LC5/b;)V */
    public static void P(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o17 = null;
        int i4 = 0, i5 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$h) o2).$init(o0);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.t7.Functions$a) o2).invoke();
                    return;
                case 4:
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    i4 = api.e.l.jr;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    i17 = 0;
                    o17 = null;
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o5 = o17;
                    block = 7; continue;
                case 6:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    o4 = ((api.android.content.Context) o1).getString(i4, o5);
                    i5 = 63;
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i5);
                    o5 = o4;
                case 7:
                    i4 = api.e.l.ir;
                    o6 = ((api.android.content.Context) o1).getText(i4);
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$i) o7).$init(o0);
                    o8 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$j) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$k.$allocate();
                    o1 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$k) o9).$init(o1);
                    i15 = 992;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o4 = o3;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o1 = api.f7.q.e(o3);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) o0).searchView;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o4 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o4).$init(o3, o1);
                    block = 10; continue;
                case 9:
                    o4 = o17;
                case 10:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) o0).transitiveWarningHandler = o4;
                    ((api.t7.Functions$a) o2).invoke();
                    return;
            }
        }
    }

    /** M()LI2/V; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.ProxyServerViewModel.class);
        return o0;
    }

    /** Q(Lcom/adguard/corelibs/network/OutboundProxyMode;)Ljava/lang/String; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$d.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA1 = api.e.l.or;
                    o2 = new api.java.lang.Object[i1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = iA1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 8; continue;
                case 3:
                    iA1 = api.e.l.nr;
                    o2 = new api.java.lang.Object[i1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = iA1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 8; continue;
                case 4:
                    iA1 = api.e.l.mr;
                    o2 = new api.java.lang.Object[i1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = iA1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 8; continue;
                case 5:
                    iA1 = api.e.l.mr;
                    o2 = new api.java.lang.Object[i1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = iA1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 8; continue;
                case 6:
                    iA1 = api.e.l.lr;
                    o2 = new api.java.lang.Object[i1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = iA1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.java.lang.Enum) arg1).name();
                case 8:
                    return arg1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.K1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).recyclerAssistant = o0;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).softInputModeAssistant;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) savedInstanceState).A(o0);
                    iA2 = api.e.f.x7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o4 = savedInstanceState;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o3 = savedInstanceState;
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView.class);
                    iA2 = api.e.f.z8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).searchView = savedInstanceState;
                    iA2 = api.e.f.c6;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).infoButton = savedInstanceState;
                    iA2 = api.e.f.k2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o8 = savedInstanceState;
                    o8 = bridge.Runtime.cast(o8, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o6 = savedInstanceState;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    iA2 = api.e.f.V5;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o1 = savedInstanceState;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).infoButton;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.a2.i.$allocate();
                    ((api.a2.i) o0).$init(savedInstanceState, self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 2:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).getVm();
                    savedInstanceState = ((api.I2.ProxyServerViewModel) savedInstanceState).c();
                    o7 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$e.$allocate();
                    o0 = o9;
                    o2 = self;
                    o5 = o6;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$e) o0).$init(o1, o2, o3, o4, o5);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$f) o0).$init(o9);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o7, o0);
                    o5 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    iA2 = api.e.f.z8;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    o7 = view;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    iA2 = api.e.f.z9;
                    savedInstanceState = api.java.lang.Integer.valueOf(iA2);
                    i0 = api.e.f.V5;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.w8;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.m9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    savedInstanceState = new api.java.lang.Integer[] {(api.java.lang.Integer) savedInstanceState, (api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    savedInstanceState = api.f7.q.p(savedInstanceState);
                    savedInstanceState = api.e7.Tuples$t.a(view, savedInstanceState);
                    o9 = api.f7.L.e(savedInstanceState);
                    iA2 = api.e.f.k2;
                    savedInstanceState = api.java.lang.Integer.valueOf(iA2);
                    i0 = api.e.f.l2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    savedInstanceState = new api.java.lang.Integer[] {(api.java.lang.Integer) savedInstanceState, (api.java.lang.Integer) o0};
                    savedInstanceState = api.f7.q.p(savedInstanceState);
                    view = api.e7.Tuples$t.a(view, savedInstanceState);
                    o10 = api.f7.L.e(view);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o5).a(o6, o7, o8, o9, o10);
                    view = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).getVm();
                    ((api.I2.ProxyServerViewModel) view).d();
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment) self).searchView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                case 4:
                    return i0;
            }
        }
    }
}
