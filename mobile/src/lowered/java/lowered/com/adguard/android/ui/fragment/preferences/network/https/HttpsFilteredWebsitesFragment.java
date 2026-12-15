package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredWebsitesFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) */
public final class HttpsFilteredWebsitesFragment {
    /** Lo2/u; */
    public Object catalogHost;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o7 = api.o2.FragmentSettingHost.$allocate();
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$a) o4).$init(self);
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
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).catalogHost = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$g) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$h) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$i) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.HttpsFilteredWebsitesViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$j) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$k) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)Lo2/u; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) arg1).catalogHost;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)LA2/b; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;ILandroid/os/Bundle;)V */
    public static void E(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;LN4/Q;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;LC5/b;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) arg1).I(arg2);
        return;
    }

    /** I(LC5/b;)V */
    public static void I(Object self, Object rowsHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null;
        int i3 = 0, i4 = 0, i6 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = rowsHolder;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) o0).transitiveWarningHandler;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i3 = api.e.l.Se;
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    i6 = 0;
                    o6 = null;
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    o8 = o6;
                    block = 7; continue;
                case 6:
                    o4 = api.java.util.Arrays.copyOf(o5, i4);
                    o3 = ((api.android.content.Context) o2).getString(i3, o4);
                    i4 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i4);
                    o8 = o3;
                case 7:
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    i4 = api.e.l.Re;
                    o9 = ((api.android.content.Context) o2).getText(i4);
                    o10 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$d) o10).$init(o0, o1);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$e) o11).$init(o0);
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$f) o12).$init(o1);
                    i18 = 992;
                    i19 = 0;
                    o19 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o7 = o3;
                    ((api.A2.TransitiveWarningBundle) o7).$init(o8, o9, o10, o11, o12, o13, o14, i15, i16, i17, i18, o19);
                    o1 = api.f7.q.e(o3);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    o6 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o6).$init(o2, o1);
                case 11:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) o0).transitiveWarningHandler = o6;
                    return;
            }
        }
    }

    /** H()LS2/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.HttpsFilteredWebsitesViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.A1;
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
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).recyclerAssistant = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).getVm();
        ((api.I2.CatalogViewModel) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o4 = savedInstanceState;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        iA2 = api.e.f.m2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o5 = savedInstanceState;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        savedInstanceState = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i0 = api.e.f.l2;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        o0 = api.e7.Tuples$t.a(savedInstanceState, o0);
        o0 = api.f7.L.e(o0);
        i1 = api.e.f.z9;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = api.e.f.m9;
        o2 = api.java.lang.Integer.valueOf(i2);
        o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
        o1 = api.f7.q.p(o1);
        savedInstanceState = api.e7.Tuples$t.a(savedInstanceState, o1);
        savedInstanceState = api.f7.L.e(savedInstanceState);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o5).i(o0, savedInstanceState);
        iA2 = api.e.f.V5;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o1 = savedInstanceState;
        o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
        iA2 = api.e.f.U7;
        view = ((api.android.view.View) view).findViewById(iA2);
        o3 = view;
        o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView.class);
        view = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment) self).getVm();
        view = ((api.S2.HttpsFilteredWebsitesViewModel) view).g();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        o6 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b.$allocate();
        o0 = o6;
        o2 = self;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b) o0).$init(o1, o2, o3, o4, o5);
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$c) o0).$init(o6);
        ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o0);
        return;
    }
}
