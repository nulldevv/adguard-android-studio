package lowered.com.adguard.android.ui.fragment.protection;

/** BrowsingSecurityFragment.kt (com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) */
public final class BrowsingSecurityFragment {
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object links;
    /** LJ5/a; */
    public Object stateBox;
    /** Landroid/widget/ImageView; */
    public Object browsingSecurityIcon;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object mainSwitch;
    /** Landroid/widget/TextView; */
    public Object contentMessageTextView;
    /** Landroid/view/View; */
    public Object settingsWrapper;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$l.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$l) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$m) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$n) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.BrowsingSecurityViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$o) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$p) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).links = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).mainSwitch;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).preloader;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Landroid/view/View; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).settingsWrapper;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LJ5/a; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).stateBox;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LA2/b; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LI2/o; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;LX4/a;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).T(arg2);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).U(arg2);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V */
    public static void J(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) arg1).V();
        return;
    }

    /** O()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** S(Landroid/view/View;)V */
    public static void S(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).getVm();
        o0 = ((api.Q2.PlusStateViewModel) o0).c();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) o2).$init(self, view);
        view = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$f) view).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, view);
        return;
    }

    /** K(LJ5/b;)LJ5/b; */
    public static Object K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$a.FullFunctionalityAvailable;
        o1 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$b) o1).$init(self);
        arg1 = ((api.J5.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** L(LJ5/b;)LJ5/b; */
    public static Object L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$a.FullFunctionalityUnavailable;
        o1 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$c) o1).$init(self);
        arg1 = ((api.J5.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** M(LJ5/b;)LJ5/b; */
    public static Object M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$a.Waiting;
        o1 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$d) o1).$init(self);
        arg1 = ((api.J5.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** N()Lz/e; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.BrowserSecurityScreen;
        return o0;
    }

    /** P()LI2/o; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.BrowsingSecurityViewModel.class);
        return o0;
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J5.StateBoxBuilder.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.J5.StateBoxBuilder) o0).$init(o1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).M(o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).K(o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).L(o0);
        o1 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$a.Waiting;
        o0 = ((api.J5.StateBoxBuilder) o0).c(o1);
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).stateBox = o0;
        return;
    }

    /** R(Landroid/view/View;)V */
    public static void R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.B1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).browsingSecurityIcon = o0;
                    i0 = api.e.f.A6;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).mainSwitch = o0;
                    i0 = api.e.f.K8;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).settingsWrapper = o0;
                    i0 = api.e.f.u7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).preloader = o0;
                    i0 = api.e.f.v2;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o1 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = api.e.l.Bt;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).getLinks();
                    o4 = "browsing_security_screen";
                    o3 = ((api.D1.Links) o3).v(o4);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o1 = o0;
                    block = 4; continue;
                case 3:
                    i4 = 1;
                    o3 = api.java.util.Arrays.copyOf(o3, i4);
                    o1 = ((api.android.content.Context) o1).getString(i2, o3);
                    i2 = 63;
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(o1, i2);
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o0 = api.com.adguard.android.extension.CharSequenceExtensionsKt.a(o1);
                case 6:
                    ((api.android.widget.TextView) arg1).setText(o0);
                    o0 = api.j5.BoundsFixedLinkMovementMethod.a;
                    ((api.android.widget.TextView) arg1).setMovementMethod(o0);
                    block = 8; continue;
                case 7:
                    arg1 = o0;
                case 8:
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).contentMessageTextView = arg1;
                    return;
            }
        }
    }

    /** T(LX4/a;)V */
    public static void T(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).browsingSecurityIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.X4.ViewColorStrategyExtensions.g(o0, colorStrategy);
                case 2:
                    return;
            }
        }
    }

    /** U(Landroid/view/View;)V */
    public static void U(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i2 = 0, i3 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o5 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$g) o5).$init(self);
                    o0 = api.A2.TransitiveWarningBundle.$allocate();
                    o1 = ((api.android.view.View) view).getContext();
                    i2 = api.e.l.Ct;
                    o2 = ((api.android.content.Context) o1).getText(i2);
                    o1 = ((api.android.view.View) view).getContext();
                    i3 = api.e.l.Dt;
                    o3 = ((api.android.content.Context) o1).getText(i3);
                    o6 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$h) o6).$init(self);
                    o8 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$i) o8).$init(self);
                    i12 = 928;
                    i13 = 0;
                    o13 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = o0;
                    o4 = o5;
                    ((api.A2.TransitiveWarningBundle) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9, i10, i11, i12, o13);
                    o0 = api.f7.q.e(o0);
                    o1 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o1).$init(view, o0);
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).transitiveWarningHandler = o1;
                    return;
            }
        }
    }

    /** V()V */
    public static void V(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).preloader;
        i2 = 1;
        o2 = new api.android.view.View[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o1;
        o1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).settingsWrapper;
        o3 = new api.android.view.View[] {(api.android.view.View) o1};
        o5 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$j) o5).$init(self);
        i4 = 1;
        i6 = 1;
        o1 = o2;
        i2 = i4;
        i4 = i6;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).N();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.t0;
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).getVm();
        ((api.Q2.PlusStateViewModel) o0).d();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).R(view);
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).Q();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).S(view);
        view = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
