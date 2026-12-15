package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerAddOrEditFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) */
public final class ProxyServerAddOrEditFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$a; */
    public static Object D;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object proxyTypeInput;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public Object selectedOutboundProxyType;
    /** Le7/g; */
    public Object m;
    /** LI0/c; */
    public Object currentProxy;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object nameInput;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object hostInput;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object portInput;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object usernameInput;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object passwordInput;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object filterDnsRequestsSwitch;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object trustAnyCertHttpsSwitch;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object udpThroughSocks5Switch;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object useFakeDnsSwitch;
    /** Landroid/widget/Button; */
    public Object checkConnectionButton;
    /** Landroid/widget/Button; */
    public Object saveButton;
    /** Landroid/widget/Button; */
    public Object deleteButton;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.D = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$v.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$v) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$w) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$x) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.ProxyServerEditViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$y) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$z) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;ZLandroid/view/View;)V */
    public static void B(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.W(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.V(arg1, arg2);
        return;
    }

    /** D(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.X(arg1, arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)LA2/b; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).udpThroughSocks5Switch;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).useFakeDnsSwitch;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)LS2/f; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).getVm();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V */
    public static void I(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).S(arg2, arg3);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;LC5/b;)V */
    public static void J(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).Z(arg2, arg3);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;LS2/f$b;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).b0(arg2);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).c0(arg2);
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).P();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).R();
                    o1 = api.a5.Snack$h.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.a5.Snack$h) o1).$init(arg2);
                    iA1 = api.e.l.dr;
                    arg2 = ((api.a5.AbstractSnackBuilder) o1).r(iA1);
                    arg2 = bridge.Runtime.cast(arg2, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) arg2).y();
                    iA1 = 0;
                    arg2 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).T(iA1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).getVm();
                    ((api.S2.ProxyServerEditViewModel) arg1).c(o0);
                case 2:
                    return;
            }
        }
    }

    /** W(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;ZLandroid/view/View;)V */
    public static void W(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).P();
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg1).getVm();
                    ((api.S2.ProxyServerEditViewModel) o0).k(arg3, arg2);
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
                    return;
            }
        }
    }

    /** X(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "$proxy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg1 = ((api.I0.OutboundProxy) arg1).getId();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.Number) arg1).intValue();
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) arg2).getVm();
                    ((api.S2.ProxyServerEditViewModel) arg3).j(iA0);
                case 2:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg2);
                    return;
            }
        }
    }

    /** Z(Landroid/view/View;LC5/b;)V */
    public static void Z(Object self, Object view, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i3 = 0, i4 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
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
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$q) o2).$init(o0);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.t7.Functions$a) o2).invoke();
                    return;
                case 4:
                    i3 = api.e.l.Zj;
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    if (i3 != 0) { block = 7; continue; }
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    o5 = o3;
                    block = 8; continue;
                case 7:
                    o4 = api.java.util.Arrays.copyOf(o5, i4);
                    o3 = ((api.android.content.Context) o1).getString(i3, o4);
                    i4 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i4);
                    block = 6; continue;
                case 8:
                    if (o5 != null) { block = 10; continue; }
                case 9:
                    ((api.t7.Functions$a) o2).invoke();
                    return;
                case 10:
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    i4 = api.e.l.Yj;
                    o6 = ((api.android.content.Context) o1).getText(i4);
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$r) o7).$init(o0);
                    o8 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$s) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$t.$allocate();
                    o1 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$t) o9).$init(o1);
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
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    o4 = view;
                    ((api.A2.TransitiveWarningHandler) o3).$init(o4, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) o0).transitiveWarningHandler = o3;
                    ((api.t7.Functions$a) o2).invoke();
                    return;
            }
        }
    }

    /** M(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object M(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).findViewById(arg2);
                    oA2 = arg1;
                    oA2 = bridge.Runtime.cast(oA2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA2).setText(arg3);
                case 2:
                    arg3 = "apply(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    return oA2;
            }
        }
    }

    /** N(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public static Object N(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).findViewById(arg2);
                    oA2 = arg1;
                    oA2 = bridge.Runtime.cast(oA2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) oA2).setCheckedQuietly(iA3);
                case 2:
                    arg3 = "also(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    return oA2;
            }
        }
    }

    /** O()LI0/c; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = "current_proxy_id";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).getVm();
                    o0 = ((api.S2.ProxyServerEditViewModel) o1).g(i0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    o2 = "tor_config";
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o2);
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    i2 = (o0 instanceof api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d.class);
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.I0.OutboundProxy.$allocate();
                    i7 = 15;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o2 = o1;
                    ((api.I0.OutboundProxy) o2).$init(o3, o4, o5, i6, i7, o8);
                    i2 = 1;
                    ((api.I0.OutboundProxy) o1).setOrbotIntegration(i2);
                    i4 = api.e.l.ak;
                    i2 = 0;
                    o2 = null;
                    o5 = new api.java.lang.Object[i2];
                    i7 = 4;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o3, i4, o5, o6, i7, o8);
                    ((api.I0.OutboundProxy) o1).setName(o2);
                    o2 = api.I0.OutboundProxy$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d) o0).a();
                    i5 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d) o0).c();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d) o0).b();
                    i13 = 504;
                    i14 = 0;
                    o14 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o3 = o2;
                    ((api.I0.OutboundProxy$a) o3).$init(o4, i5, o6, o7, o8, i9, i10, i11, i12, i13, o14);
                    ((api.I0.OutboundProxy) o1).setSettings(o2);
                case 10:
                    o0 = o1;
                case 11:
                    return o0;
            }
        }
    }

    /** P()LI0/c; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).selectedOutboundProxyType;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).portInput;
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$j.e;
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k) o4).$init(self);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).d0(o2, o3, o4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = api.N8.o.m(o2);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).hostInput;
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$f.e;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$g) o5).$init(self);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).d0(o3, o4, o5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    block = 9; continue;
                case 8:
                    o3 = o1;
                case 9:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).nameInput;
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$h.e;
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$i) o6).$init(self);
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).d0(o4, o5, o6);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    block = 12; continue;
                case 11:
                    o4 = o1;
                case 12:
                    if (o4 == null) { block = 47; continue; }
                case 13:
                    if (o3 == null) { block = 47; continue; }
                case 14:
                    if (o2 != null) { block = 16; continue; }
                case 15:
                    block = 47; continue;
                case 16:
                    o12 = api.I0.OutboundProxy.$allocate();
                    i10 = 15;
                    i11 = 0;
                    o11 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o12;
                    ((api.I0.OutboundProxy) o5).$init(o6, o7, o8, i9, i10, o11);
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy;
                    if (o5 == null) { block = 18; continue; }
                case 17:
                    o1 = ((api.I0.OutboundProxy) o5).getId();
                case 18:
                    ((api.I0.OutboundProxy) o12).setId(o1);
                    ((api.I0.OutboundProxy) o12).setName(o4);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy;
                    i4 = 0;
                    o4 = null;
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    i1 = ((api.I0.OutboundProxy) o1).getOrbotIntegration();
                    block = 21; continue;
                case 20:
                    i1 = i4;
                case 21:
                    ((api.I0.OutboundProxy) o12).setOrbotIntegration(i1);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    ((api.I0.OutboundProxy$a) o1).setProxyHost(o3);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.I0.OutboundProxy$a) o1).setProxyPort(i2);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o0).getType();
                    ((api.I0.OutboundProxy$a) o1).setProxyMode(o2);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).usernameInput;
                    o3 = "";
                    if (o2 == null) { block = 23; continue; }
                case 22:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).getTrimmedText();
                    if (o2 != null) { block = 24; continue; }
                case 23:
                    o2 = o3;
                case 24:
                    ((api.I0.OutboundProxy$a) o1).setUsername(o2);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).passwordInput;
                    if (o2 == null) { block = 28; continue; }
                case 25:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).getTrimmedText();
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o3 = o2;
                case 28:
                    ((api.I0.OutboundProxy$a) o1).setPassword(o3);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).filterDnsRequestsSwitch;
                    i3 = 1;
                    if (o2 == null) { block = 31; continue; }
                case 29:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o2).isChecked();
                    if (i2 != i3) { block = 31; continue; }
                case 30:
                    i2 = i3;
                    block = 32; continue;
                case 31:
                    i2 = i4;
                case 32:
                    ((api.I0.OutboundProxy$a) o1).setFilterDnsRequests(i2);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.HTTPS;
                    if (o0 != o2) { block = 36; continue; }
                case 33:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).trustAnyCertHttpsSwitch;
                    if (o2 == null) { block = 36; continue; }
                case 34:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o2).isChecked();
                    if (i2 != i3) { block = 36; continue; }
                case 35:
                    i2 = i3;
                    block = 37; continue;
                case 36:
                    i2 = i4;
                case 37:
                    ((api.I0.OutboundProxy$a) o1).setTrustAnyCertificate(i2);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS5;
                    if (o0 != o2) { block = 41; continue; }
                case 38:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).udpThroughSocks5Switch;
                    if (o2 == null) { block = 41; continue; }
                case 39:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o2).isChecked();
                    if (i2 != i3) { block = 41; continue; }
                case 40:
                    i2 = i3;
                    block = 42; continue;
                case 41:
                    i2 = i4;
                case 42:
                    ((api.I0.OutboundProxy$a) o1).setUdpThroughSocks5Enabled(i2);
                    o1 = ((api.I0.OutboundProxy) o12).getSettings();
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS4;
                    if (o0 == o2) { block = 46; continue; }
                case 43:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).useFakeDnsSwitch;
                    if (o0 == null) { block = 46; continue; }
                case 44:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).isChecked();
                    if (i0 != i3) { block = 46; continue; }
                case 45:
                    i4 = i3;
                case 46:
                    ((api.I0.OutboundProxy$a) o1).setFakeDnsEnabled(i4);
                    return o12;
                case 47:
                    return o1;
            }
        }
    }

    /** Q()LS2/f; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.ProxyServerEditViewModel.class);
        return o0;
    }

    /** R()V */
    public static void R(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).portInput;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).v();
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).hostInput;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).v();
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).nameInput;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).v();
                case 6:
                    return;
            }
        }
    }

    /** S(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V */
    public static void S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).proxyTypeInput;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.java.lang.Enum) arg2).name();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(o1);
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).selectedOutboundProxyType = arg2;
                    o0 = "null cannot be cast to non-null type android.view.ViewGroup";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    api.android.transition.TransitionManager.beginDelayedTransition(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).usernameInput;
                    i0 = 0;
                    o0 = null;
                    i1 = 8;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS4;
                    if (arg2 != o2) { block = 6; continue; }
                case 5:
                    i2 = i1;
                    block = 7; continue;
                case 6:
                    i2 = i0;
                case 7:
                    ((api.android.view.View) arg1).setVisibility(i2);
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).passwordInput;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS4;
                    if (arg2 != o2) { block = 12; continue; }
                case 11:
                    i2 = i1;
                    block = 13; continue;
                case 12:
                    i2 = i0;
                case 13:
                    ((api.android.view.View) arg1).setVisibility(i2);
                case 14:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).udpThroughSocks5Switch;
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    block = 20; continue;
                case 16:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS5;
                    if (arg2 == o2) { block = 18; continue; }
                case 17:
                    i2 = i1;
                    block = 19; continue;
                case 18:
                    i2 = i0;
                case 19:
                    ((api.android.view.View) arg1).setVisibility(i2);
                case 20:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).trustAnyCertHttpsSwitch;
                    if (arg1 != null) { block = 22; continue; }
                case 21:
                    block = 26; continue;
                case 22:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.HTTPS;
                    if (arg2 == o2) { block = 24; continue; }
                case 23:
                    i2 = i1;
                    block = 25; continue;
                case 24:
                    i2 = i0;
                case 25:
                    ((api.android.view.View) arg1).setVisibility(i2);
                case 26:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).useFakeDnsSwitch;
                    if (arg1 != null) { block = 28; continue; }
                case 27:
                    block = 31; continue;
                case 28:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS4;
                    if (arg2 != o2) { block = 30; continue; }
                case 29:
                    i0 = i1;
                case 30:
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 31:
                    return;
            }
        }
    }

    /** T(Z)V */
    public static void T(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).saveButton;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setEnabled(enabled);
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).deleteButton;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(enabled);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).checkConnectionButton;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.android.view.View) o0).setEnabled(enabled);
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).nameInput;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(enabled);
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).hostInput;
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(enabled);
                case 15:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).portInput;
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(enabled);
                case 18:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).proxyTypeInput;
                    if (o0 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(enabled);
                case 21:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).usernameInput;
                    if (o0 != null) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(enabled);
                case 24:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).passwordInput;
                    if (o0 != null) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(enabled);
                case 27:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).filterDnsRequestsSwitch;
                    if (o0 != null) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).setEnabled(enabled);
                case 30:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).trustAnyCertHttpsSwitch;
                    if (o0 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).setEnabled(enabled);
                case 33:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).udpThroughSocks5Switch;
                    if (o0 != null) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).setEnabled(enabled);
                case 36:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).useFakeDnsSwitch;
                    if (o0 != null) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).setEnabled(enabled);
                case 39:
                    return;
            }
        }
    }

    /** U(Landroid/view/View;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.Z1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    o1 = api.a2.f.$allocate();
                    ((api.a2.f) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).checkConnectionButton = o0;
                    i0 = api.e.f.v8;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I0.OutboundProxy) o1).getId();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = 1;
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i2 = api.e.l.Vg;
                    block = 9; continue;
                case 8:
                    i2 = api.e.l.Wj;
                case 9:
                    ((api.android.widget.TextView) o0).setText(i2);
                    o2 = api.a2.g.$allocate();
                    ((api.a2.g) o2).$init(self, i1);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).saveButton = o0;
                    i0 = api.e.f.L2;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).deleteButton = arg1;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    if (arg1 == null) { block = 14; continue; }
                case 11:
                    o1 = api.a2.h.$allocate();
                    ((api.a2.h) o1).$init(o0, self);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                    block = 14; continue;
                case 12:
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 14:
                    return;
            }
        }
    }

    /** Y(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void Y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.h.p;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p) o1).$init(self, arg1);
                    o0 = api.L4.PopupPackager$f.a(arg1, i0, o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$c) o1).$init(o0);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o2).setOnTouchListener(o1);
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$o) o1).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setEndIconClickListener(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).selectedOutboundProxyType;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS5;
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).S(arg1, o0);
                    return;
            }
        }
    }

    /** a0(Landroid/view/View;)V */
    public static void a0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.z9;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = api.e.l.Wg;
                    block = 3; continue;
                case 2:
                    i1 = api.e.l.Xj;
                case 3:
                    ((api.android.widget.TextView) o0).setText(i1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.I0.OutboundProxy) o0).getSettings();
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.I0.OutboundProxy$a) o0).getFilterDnsRequests();
                    block = 9; continue;
                case 8:
                    i2 = 1;
                case 9:
                    i3 = api.e.f.K7;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy;
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    o4 = ((api.I0.OutboundProxy) o4).getName();
                    block = 12; continue;
                case 11:
                    o4 = o1;
                case 12:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).M(arg1, i3, o4);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).nameInput = o3;
                    i3 = api.e.f.J7;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o4 = ((api.I0.OutboundProxy$a) o0).getProxyHost();
                    block = 15; continue;
                case 14:
                    o4 = o1;
                case 15:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).M(arg1, i3, o4);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).hostInput = o3;
                    i3 = api.e.f.M7;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i4 = ((api.I0.OutboundProxy$a) o0).getProxyPort();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = ((api.java.lang.Integer) o4).$toString();
                    block = 18; continue;
                case 17:
                    o4 = o1;
                case 18:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).M(arg1, i3, o4);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).portInput = o3;
                    i3 = api.e.f.P7;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o4 = ((api.I0.OutboundProxy$a) o0).getUsername();
                    block = 21; continue;
                case 20:
                    o4 = o1;
                case 21:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).M(arg1, i3, o4);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).usernameInput = o3;
                    i3 = api.e.f.L7;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o4 = ((api.I0.OutboundProxy$a) o0).getPassword();
                    block = 24; continue;
                case 23:
                    o4 = o1;
                case 24:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).M(arg1, i3, o4);
                    o4 = api.android.text.method.PasswordTransformationMethod.getInstance();
                    o5 = "getInstance(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).setTransformationMethod(o4);
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$u) o4).$init(self, o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).setEndIconClickListener(o4);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).passwordInput = o3;
                    i3 = api.e.f.K3;
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).N(arg1, i3, o2);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).filterDnsRequestsSwitch = o2;
                    i2 = api.e.f.U5;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    i3 = ((api.I0.OutboundProxy$a) o0).getTrustAnyCertificate();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    block = 27; continue;
                case 26:
                    o3 = o1;
                case 27:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).N(arg1, i2, o3);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).trustAnyCertHttpsSwitch = o2;
                    i2 = api.e.f.J9;
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    i3 = ((api.I0.OutboundProxy$a) o0).getUdpThroughSocks5Enabled();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    block = 30; continue;
                case 29:
                    o3 = o1;
                case 30:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).N(arg1, i2, o3);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).udpThroughSocks5Switch = o2;
                    i2 = api.e.f.P9;
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    i0 = ((api.I0.OutboundProxy$a) o0).getFakeDnsEnabled();
                    o1 = api.java.lang.Boolean.valueOf(i0);
                case 32:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).N(arg1, i2, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).useFakeDnsSwitch = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).getVm();
                    i0 = ((api.S2.ProxyServerEditViewModel) o0).d();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 36; continue; }
                case 33:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).filterDnsRequestsSwitch;
                    if (o0 != null) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    ((api.android.view.View) o0).setVisibility(i1);
                case 36:
                    i0 = api.e.f.O7;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (o0 != null) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    ((api.android.view.View) o0).setFocusable(i1);
                case 39:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).proxyTypeInput = arg1;
                    if (arg1 == null) { block = 41; continue; }
                case 40:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).Y(arg1);
                case 41:
                    return;
            }
        }
    }

    /** b0(LS2/f$b;)V */
    public static void b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = (arg1 instanceof api.S2.ProxyServerEditViewModel$b$a ? 1 : 0);
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.er;
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.S2.ProxyServerEditViewModel$b$b ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.S2.ProxyServerEditViewModel$b$b.class);
                    arg1 = ((api.S2.ProxyServerEditViewModel$b$b) arg1).a();
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    if (iA1 == i2) { block = 11; continue; }
                case 6:
                    i0 = 2;
                    if (iA1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 3;
                    if (iA1 != i0) { block = 9; continue; }
                case 8:
                    iA1 = api.e.l.cr;
                    block = 12; continue;
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    iA1 = api.e.l.gr;
                    block = 12; continue;
                case 11:
                    iA1 = api.e.l.fr;
                case 12:
                    arg1 = ((api.a5.AbstractSnackBuilder) o1).r(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) arg1).y();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).T(i2);
                    return;
                case 13:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void c0(Object self, Object input) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).getTransformationMethod();
                    i0 = (o0 instanceof api.android.text.method.PasswordTransformationMethod ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = "getInstance(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.text.method.HideReturnsTransformationMethod.getInstance();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).setTransformationMethod(o0);
                    i0 = api.e.e.h1;
                    api.p5.EndImage$a.a(input, i0, i3, i2, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.android.text.method.PasswordTransformationMethod.getInstance();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).setTransformationMethod(o0);
                    i0 = api.e.e.g1;
                    api.p5.EndImage$a.a(input, i0, i3, i2, o1);
                case 3:
                    input = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).getText();
                    if (input == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.CharSequence) input).length();
                    api.android.text.Selection.setSelection(input, i0);
                case 5:
                    return;
            }
        }
    }

    /** d0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object d0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg2);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    iA2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).z(arg3, iA2);
                case 6:
                    return o1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.L1;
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
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).getVm();
        ((api.S2.ProxyServerEditViewModel) o0).h();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).O();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).currentProxy = savedInstanceState;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    savedInstanceState = ((api.I0.OutboundProxy) savedInstanceState).getSettings();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 2:
                    savedInstanceState = ((api.I0.OutboundProxy$a) savedInstanceState).getProxyMode();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.Companion;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b$a) o0).a(savedInstanceState);
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    savedInstanceState = null;
                case 5:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).selectedOutboundProxyType = savedInstanceState;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).a0(view);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).U(view);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).getVm();
                    savedInstanceState = ((api.S2.ProxyServerEditViewModel) savedInstanceState).e();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$l) o2).$init(self);
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$n) o3).$init(o2);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, o3);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment) self).getVm();
                    savedInstanceState = ((api.S2.ProxyServerEditViewModel) savedInstanceState).f();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$m) o1).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$n) view).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    return;
            }
        }
    }
}
