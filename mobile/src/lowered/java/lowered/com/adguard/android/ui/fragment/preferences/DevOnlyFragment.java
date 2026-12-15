package lowered.com.adguard.android.ui.fragment.preferences;

/** DevOnlyFragment.kt (com.adguard.android.ui.fragment.preferences.DevOnlyFragment) */
public final class DevOnlyFragment {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object devName;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object customTelemetryUrl;
    /** Le7/g; */
    public Object devSettingsManager;
    /** Le7/g; */
    public Object settingsManager;
    /** Le7/g; */
    public Object updateManager;
    /** Le7/g; */
    public Object periodicUpdateJobFactory;
    /** Le7/g; */
    public Object threading;
    /** Le7/g; */
    public Object singleThread;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$j) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).devSettingsManager = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).settingsManager = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).updateManager = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$m) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).periodicUpdateJobFactory = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$n) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).threading = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$i) o0).$init(self);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).singleThread = o0;
        return;
    }

    /** B(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment.W(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment.Y(arg1, arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment.X(arg1, arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment.T(arg1, arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment.V(arg1, arg2);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment.U(arg1, arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).customTelemetryUrl;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).devName;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;)Lv/a; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).getDevSettingsManager();
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;)LJ0/a; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).getPeriodicUpdateJobFactory();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;)Lm3/N; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).getThreading();
        return arg1;
    }

    /** P()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** R()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** T(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void T(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).a0(arg2);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).Z(arg2);
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).b0(arg2);
        return;
    }

    /** W(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.g5.Clipboard.a;
        arg1 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        api.kotlin.jvm.internal.Intrinsics.d(arg3);
        arg2 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg2).getSettingsManager();
        arg2 = ((api.a1.SettingsManager) arg2).getApplicationId();
        i1 = api.e.l.Wy;
        ((api.g5.Clipboard) o0).a(arg1, arg3, arg2, i1);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).getUpdateManager();
        o0 = "filters-with-locales";
        o1 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$d.e;
        ((api.M3.UpdateManager) arg2).c(o0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).getUpdateManager();
        arg2 = "dns-filters-with-locales";
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$e.e;
        ((api.M3.UpdateManager) arg1).c(arg2, o0);
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;)V */
    public static void Y(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) arg1).M();
        return;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).getSingleThread();
        o1 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$b) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** N()Lv/a; */
    public static Object getDevSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).devSettingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.v.DevSettingsManager.class);
        return o0;
    }

    /** O()LJ0/a; */
    public static Object getPeriodicUpdateJobFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).periodicUpdateJobFactory;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J0.PeriodicUpdateJobFactory.class);
        return o0;
    }

    /** Q()Lm3/L; */
    public static Object getSingleThread(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).singleThread;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.SerialWorkExecutor$L.class);
        return o0;
    }

    /** S()Lk1/d; */
    public static Object getUpdateManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).updateManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.k1.UpdateManager.class);
        return o0;
    }

    /** Z(Landroid/view/View;)V */
    public static void Z(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$f) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Change custom telemetry url dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** a0(Landroid/view/View;)V */
    public static void a0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Change developer name dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** b0(Landroid/view/View;)V */
    public static void b0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h.e;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Crash dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.A0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.Q2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).getDevSettingsManager();
                    o1 = ((api.v.DevSettingsManager) o1).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) savedInstanceState).setMiddleSummary(o1);
                    o1 = api.W1.Y.$allocate();
                    ((api.W1.Y) o1).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o1);
                    block = 3; continue;
                case 2:
                    savedInstanceState = o0;
                case 3:
                    ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).devName = savedInstanceState;
                    iA2 = api.e.f.G2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (savedInstanceState == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).getDevSettingsManager();
                    o0 = ((api.v.DevSettingsManager) o0).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) savedInstanceState).setMiddleSummary(o0);
                    o0 = api.W1.Z.$allocate();
                    ((api.W1.Z) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                    o0 = savedInstanceState;
                case 5:
                    ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).customTelemetryUrl = o0;
                    iA2 = api.e.f.B2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (savedInstanceState == null) { block = 7; continue; }
                case 6:
                    o0 = api.W1.a0.$allocate();
                    ((api.W1.a0) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                case 7:
                    iA2 = api.e.f.O8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    if (savedInstanceState == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).getDevSettingsManager();
                    i0 = ((api.v.DevSettingsManager) o0).c();
                    o1 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$c) o1).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) savedInstanceState).w(i0, o1);
                case 9:
                    iA2 = api.e.f.g1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (savedInstanceState == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment) self).getSettingsManager();
                    o0 = ((api.a1.SettingsManager) o0).getApplicationId();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) savedInstanceState).setMiddleSummary(o0);
                    o0 = api.W1.b0.$allocate();
                    ((api.W1.b0) o0).$init(view, self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                case 11:
                    iA2 = api.e.f.S2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (savedInstanceState == null) { block = 13; continue; }
                case 12:
                    o0 = api.W1.c0.$allocate();
                    ((api.W1.c0) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                case 13:
                    iA2 = api.e.f.Y1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (view == null) { block = 15; continue; }
                case 14:
                    savedInstanceState = api.W1.d0.$allocate();
                    ((api.W1.d0) savedInstanceState).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener(savedInstanceState);
                case 15:
                    return;
            }
        }
    }
}
