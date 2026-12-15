package lowered.com.adguard.android.ui.fragment.tv.protection;

/** TvAdGuardVpnFragment.kt (com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) */
public final class TvAdGuardVpnFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;
    /** Landroid/view/View; */
    public Object content;
    /** Landroid/widget/Button; */
    public Object getVpnButton;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS; */
    public Object integrationSwitch;
    /** Landroid/widget/Button; */
    public Object openVpnButton;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.NavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$g) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$h) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$i) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvAdGuardVpnViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$j) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$k) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).j = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).getVm();
        ((api.b2.TvAdGuardVpnViewModel) arg1).m();
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Landroid/view/View;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.A(arg1, arg2);
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.z(arg1, arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Lb2/c$c;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).v(arg2);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Landroid/view/View; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).content;
        return arg1;
    }

    /** q(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).integrationSwitch;
        return arg1;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).progress;
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Lb2/c; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).getVm();
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Lb2/c$e;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).y(arg2);
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).E(arg2, arg3);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Landroid/view/View;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) arg1).getVm();
        ((api.b2.TvAdGuardVpnViewModel) arg1).j();
        return;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    o1 = "com.adguard.vpn";
                    o0 = ((api.android.content.pm.PackageManager) o0).getLaunchIntentForPackage(o1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.fragment.app.Fragment) self).startActivity(o0);
                    return;
            }
        }
    }

    /** C(Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void C(Object self, Object downloadUrl, Object packageName, Object sourceView) throws Throwable {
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
                    o1 = api.c4.Navigation.a;
                    o2 = api.c4.MarketRedirectFallback$b.$allocate();
                    o3 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$e) o3).$init(self, downloadUrl, sourceView);
                    ((api.c4.MarketRedirectFallback$b) o2).$init(o3);
                    ((api.c4.Navigation) o1).k(o0, packageName, o2);
                    return;
            }
        }
    }

    /** D(Ljava/lang/String;I)V */
    public static void D(Object self, Object name, int navGraphId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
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
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = name;
                    i3 = navGraphId;
                    api.G3.TvDialog$d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** E(Ljava/lang/String;Landroid/view/View;)V */
    public static void E(Object self, Object downloadUrl, Object sourceView) throws Throwable {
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
                    i3 = api.e.g.e;
                    o5 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o5).$init();
                    o0 = "tv-adguard-vpn-download-url";
                    ((api.android.os.BaseBundle) o5).putString(o0, downloadUrl);
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    o0 = "Learn more about AdGuard VPN";
                    i4 = 0;
                    o4 = null;
                    o6 = sourceView;
                    api.G3.TvDialog$d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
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
        iA3 = api.e.f.J;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVm();
        ((api.b2.TvAdGuardVpnViewModel) o0).n();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.e1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).progress = savedInstanceState;
                    iA2 = api.e.e.Z;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).content = savedInstanceState;
                    iA2 = api.e.e.A0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVpnButton = savedInstanceState;
                    iA2 = api.e.e.G0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).integrationSwitch = savedInstanceState;
                    iA2 = api.e.e.b1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).openVpnButton = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVpnButton;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.K1.a.$allocate();
                    ((api.K1.a) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).openVpnButton;
                    if (view == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = api.K1.b.$allocate();
                    ((api.K1.b) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 4:
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).integrationSwitch;
                    if (view == null) { block = 6; continue; }
                case 5:
                    savedInstanceState = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$b) savedInstanceState).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) view).setOnSwitchCheckedChangeListener(savedInstanceState);
                case 6:
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVm();
                    view = ((api.b2.TvAdGuardVpnViewModel) view).h();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    o1 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$c) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$f) o2).$init(o1);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o2);
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVm();
                    view = ((api.b2.TvAdGuardVpnViewModel) view).i();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$d) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$f) o1).$init(o0);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o1);
                    return;
            }
        }
    }

    /** v(Lb2/c$c;)V */
    public static void v(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b2.TvAdGuardVpnViewModel$c$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(config, o0);
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    config = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVpnButton;
                    if (config != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) config).setVisibility(i2);
                case 4:
                    config = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).integrationSwitch;
                    if (config != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.android.view.View) config).setVisibility(i1);
                case 7:
                    config = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).openVpnButton;
                    if (config != null) { block = 9; continue; }
                case 8:
                    block = 23; continue;
                case 9:
                    ((api.android.view.View) config).setVisibility(i1);
                    block = 23; continue;
                case 10:
                    i0 = (config instanceof api.b2.TvAdGuardVpnViewModel$c$b ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVpnButton;
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    ((api.android.view.View) o0).setVisibility(i1);
                case 14:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).integrationSwitch;
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.android.view.View) o0).setVisibility(i2);
                case 17:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).openVpnButton;
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    ((api.android.view.View) o0).setVisibility(i2);
                case 20:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).integrationSwitch;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o1 = config;
                    o1 = bridge.Runtime.cast(o1, api.b2.TvAdGuardVpnViewModel$c$b.class);
                    i1 = ((api.b2.TvAdGuardVpnViewModel$c$b) o1).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o0).setCheckedQuietly(i1);
                case 22:
                    config = bridge.Runtime.cast(config, api.b2.TvAdGuardVpnViewModel$c$b.class);
                    config = ((api.b2.TvAdGuardVpnViewModel$c$b) config).b();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).w(config);
                case 23:
                    return;
            }
        }
    }

    /** w(Lb2/c$d;)V */
    public static void w(Object self, Object note) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).integrationSwitch;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$a.a;
                    iA1 = ((api.java.lang.Enum) note).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                    i1 = 1;
                    if (iA1 == i1) { block = 10; continue; }
                case 3:
                    i1 = 2;
                    if (iA1 == i1) { block = 9; continue; }
                case 4:
                    i1 = 3;
                    if (iA1 == i1) { block = 8; continue; }
                case 5:
                    i1 = 4;
                    if (iA1 == i1) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    iA1 = api.e.j.R2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o0).setMiddleNote(iA1);
                    block = 11; continue;
                case 8:
                    iA1 = api.e.j.T2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o0).setMiddleNote(iA1);
                    block = 11; continue;
                case 9:
                    iA1 = api.e.j.S2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o0).setMiddleNote(iA1);
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    note = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o0).setMiddleNote(note);
                case 11:
                    return;
            }
        }
    }

    /** x()Lb2/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvAdGuardVpnViewModel.class);
        return o0;
    }

    /** y(Lb2/c$e;)V */
    public static void y(Object self, Object effect) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (effect instanceof api.b2.TvAdGuardVpnViewModel$e$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    effect = bridge.Runtime.cast(effect, api.b2.TvAdGuardVpnViewModel$e$b.class);
                    o0 = ((api.b2.TvAdGuardVpnViewModel$e$b) effect).a();
                    effect = ((api.b2.TvAdGuardVpnViewModel$e$b) effect).b();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVpnButton;
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).C(o0, effect, o1);
                    block = 12; continue;
                case 2:
                    i0 = (effect instanceof api.b2.TvAdGuardVpnViewModel$e$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    effect = bridge.Runtime.cast(effect, api.b2.TvAdGuardVpnViewModel$e$d.class);
                    effect = ((api.b2.TvAdGuardVpnViewModel$e$d) effect).a();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).getVpnButton;
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).E(effect, o0);
                    block = 12; continue;
                case 4:
                    o0 = api.b2.TvAdGuardVpnViewModel$e$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(effect, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    effect = "Disable integration";
                    i0 = api.e.g.m;
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).D(effect, i0);
                    block = 12; continue;
                case 6:
                    o0 = api.b2.TvAdGuardVpnViewModel$e$e.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(effect, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    effect = "Update AdGuard";
                    i0 = api.e.g.v;
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).D(effect, i0);
                    block = 12; continue;
                case 8:
                    o0 = api.b2.TvAdGuardVpnViewModel$e$f.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(effect, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    effect = "Update AdGuard VPN";
                    i0 = api.e.g.w;
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).D(effect, i0);
                    block = 12; continue;
                case 10:
                    o0 = api.b2.TvAdGuardVpnViewModel$e$a.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(effect, o0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment) self).B();
                case 12:
                    return;
            }
        }
    }
}
