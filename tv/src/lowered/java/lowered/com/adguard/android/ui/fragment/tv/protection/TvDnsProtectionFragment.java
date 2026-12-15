package lowered.com.adguard.android.ui.fragment.tv.protection;

/** TvDnsProtectionFragment.kt (com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) */
public final class TvDnsProtectionFragment {
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object localization;
    /** Lm6/g; */
    public Object bus;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.NavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$g) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$h) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$i) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDnsProtectionViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$j) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$k) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).j = o0;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).localization = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$f) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).bus = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).subscriptions = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)Lb2/v; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).getVm();
        return arg1;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;LF1/a;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).u(arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;LF1/b;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).v(arg2);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lb2/v$c;)V */
    public static void p(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).w(arg2, arg3);
        return;
    }

    /** q()Lp2/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).bus;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Bus.class);
        return o0;
    }

    /** r()LB4/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).localization;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.Localization.class);
        return o0;
    }

    /** u(LF1/a;)V */
    public static void u(Object self, Object dnsServerData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "tv-add-dns-server";
        i2 = 1;
        ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
        o1 = ((api.F1.DnsServerNavigationEvents$a) dnsServerData).b();
        o2 = "tv-add-dns-server-name";
        ((api.android.os.BaseBundle) o0).putString(o2, o1);
        o1 = "tv-add-server-address";
        dnsServerData = ((api.F1.DnsServerNavigationEvents$a) dnsServerData).a();
        ((api.android.os.BaseBundle) o0).putString(o1, dnsServerData);
        iA1 = 0;
        dnsServerData = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).x(o0, dnsServerData);
        dnsServerData = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getBus();
        o0 = api.F1.DnsServerNavigationEvents$a.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.p2.Bus) dnsServerData).e(o0);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)V */
    public static void y(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).x(arg2, arg3);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.R;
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
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getVm();
        ((api.b2.TvDnsProtectionViewModel) o0).i();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).subscriptions;
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getBus();
        o6 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$b) o6).$init(self);
        o2 = api.F1.DnsServerNavigationEvents$a.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        i3 = 1;
        i4 = 1;
        i5 = 1;
        o1 = ((api.p2.Bus) o1).c(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).subscriptions;
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getBus();
        o6 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$c) o6).$init(self);
        o2 = api.F1.DnsServerNavigationEvents$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.p2.Bus) o1).c(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).t(view);
        view = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getVm();
        ((api.b2.TvDnsProtectionViewModel) view).i();
        return;
    }

    /** s()Lb2/v; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDnsProtectionViewModel.class);
        return o0;
    }

    /** t(Landroid/view/View;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        i0 = api.e.e.q1;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o3 = o0;
        o3 = bridge.Runtime.cast(o3, api.android.widget.ScrollView.class);
        i0 = api.e.e.e1;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o2 = o0;
        o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i0 = api.e.e.I;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o5 = o0;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        i0 = api.e.e.p0;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o6 = o0;
        o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getVm();
        o0 = ((api.b2.TvDnsProtectionViewModel) o0).getLiveData();
        o8 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o8, o1);
        o9 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a.$allocate();
        o1 = o9;
        o4 = arg1;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) o1).$init(o2, o3, o4, o5, o6, o7);
        arg1 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$d) arg1).$init(o9);
        ((api.c4.RealTimeLiveData) o0).observe(o8, arg1);
        return;
    }

    /** v(LF1/b;)V */
    public static void v(Object self, Object dnsServerEvent) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "tv-add-dns-server";
        i2 = 1;
        ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getVm();
        dnsServerEvent = ((api.F1.DnsServerNavigationEvents$b) dnsServerEvent).a();
        dnsServerEvent = ((api.b2.TvDnsProtectionViewModel) o1).f(dnsServerEvent);
        o1 = "tv-add-server-address";
        ((api.android.os.BaseBundle) o0).putString(o1, dnsServerEvent);
        iA1 = 0;
        dnsServerEvent = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).x(o0, dnsServerEvent);
        dnsServerEvent = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getBus();
        o0 = api.F1.DnsServerNavigationEvents$b.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.p2.Bus) dnsServerEvent).e(o0);
        return;
    }

    /** w(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lb2/v$c;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.b2.TvDnsProtectionViewModel$c$a ? 1 : 0);
                    o1 = ")";
                    o2 = " (";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.b2.TvDnsProtectionViewModel$c$a.class);
                    o0 = ((api.b2.TvDnsProtectionViewModel$c$a) arg2).a();
                    o0 = ((api.L2.DnsServer) o0).getName();
                    o3 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.b2.TvDnsProtectionViewModel$c$a) arg2).a();
                    arg2 = ((api.L2.DnsServer) arg2).getType();
                    iA2 = api.F1.DnsServerTypeExtensions.a(arg2);
                    arg2 = ((api.android.content.Context) o3).getString(iA2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 6; continue;
                case 2:
                    i0 = (arg2 instanceof api.b2.TvDnsProtectionViewModel$c$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.b2.TvDnsProtectionViewModel$c$b.class);
                    o0 = ((api.b2.TvDnsProtectionViewModel$c$b) arg2).a();
                    o3 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).getLocalization();
                    o0 = ((api.L2.DnsProvider) o0).e(o3);
                    o3 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.b2.TvDnsProtectionViewModel$c$b) arg2).b();
                    arg2 = ((api.L2.DnsServer) arg2).getType();
                    iA2 = api.F1.DnsServerTypeExtensions.a(arg2);
                    arg2 = ((api.android.content.Context) o3).getString(iA2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 6; continue;
                case 4:
                    o0 = api.b2.TvDnsProtectionViewModel$c$c.a;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg2, o0);
                    if (iA2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i0 = api.e.j.a3;
                    arg2 = ((api.android.content.Context) arg2).getString(i0);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                case 6:
                    i1 = api.e.j.Z2;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o0, i1, o2, o3, i4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary(arg2);
                    return;
                case 7:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(Landroid/os/Bundle;Landroid/view/View;)V */
    public static void x(Object self, Object bundle, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getLifecycle();
                    o0 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
                    i3 = api.e.g.n;
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    o0 = "dns_servers_list";
                    i4 = 0;
                    o4 = null;
                    o5 = bundle;
                    o6 = sourceView;
                    api.G3.TvDialog$d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return;
            }
        }
    }
}
