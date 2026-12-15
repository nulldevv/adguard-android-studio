package lowered.com.adguard.android.ui.fragment.tv.protection;

/** TvProtectionFragment.kt (com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) */
public final class TvProtectionFragment {
    /** Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$a; */
    public static Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView; */
    public Object tabNavigation;
    /** Lm6/g; */
    public Object bus;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$c) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).bus = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).subscriptions = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;LF1/a;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) arg1).p(arg2);
        return;
    }

    /** o()Lp2/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).bus;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Bus.class);
        return o0;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).tabNavigation;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.d0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.f1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (savedInstanceState != null) { block = 2; continue; }
                case 1:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self, i1, o2, i0, o2);
                    return;
                case 2:
                    savedInstanceState = api.T3.NavigationExtensions.a(savedInstanceState);
                    if (savedInstanceState != null) { block = 4; continue; }
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self, i1, o2, i0, o2);
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).subscriptions;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).getBus();
                    o6 = api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$b) o6).$init(self);
                    o2 = api.F1.DnsServerNavigationEvents$a.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = 1;
                    i4 = 1;
                    i5 = 1;
                    o1 = ((api.p2.Bus) o1).c(o2, i3, i4, i5, o6);
                    ((api.java.util.ArrayList) o0).add(o1);
                    i0 = api.e.e.C1;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).tabNavigation = view;
                    iA1 = api.e.g.C;
                    ((api.androidx.navigation.NavController) savedInstanceState).setGraph(iA1);
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).tabNavigation;
                    if (view == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) view).x(savedInstanceState);
                case 6:
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (view == null) { block = 10; continue; }
                case 7:
                    savedInstanceState = "tv-add-dns-server";
                    iA1 = ((api.android.os.BaseBundle) view).getBoolean(savedInstanceState);
                    iA2 = 1;
                    if (iA1 != iA2) { block = 10; continue; }
                case 8:
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).tabNavigation;
                    if (view == null) { block = 10; continue; }
                case 9:
                    iA2 = api.e.e.O1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) view).A(iA2);
                case 10:
                    return;
            }
        }
    }

    /** p(LF1/a;)V */
    public static void p(Object self, Object dnsServerData) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    dnsServerData = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).tabNavigation;
                    if (dnsServerData == null) { block = 2; continue; }
                case 1:
                    i0 = api.e.e.O1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) dnsServerData).A(i0);
                case 2:
                    return;
            }
        }
    }
}
