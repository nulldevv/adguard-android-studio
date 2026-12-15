package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesKeepAliveFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) */
public final class LowLevelPreferencesKeepAliveFragment {
    /** Le7/g; */
    public Object protectionSettingsManager;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object idleTimeView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object timeoutView;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).protectionSettingsManager = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesKeepAliveFragment;)LY0/c; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) arg1).getProtectionSettingsManager();
        return arg1;
    }

    /** C()LY0/c; */
    public static Object getProtectionSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).protectionSettingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Y0.ProtectionSettingsManager.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.G1;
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
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).idleTimeView;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = api.N8.o.m(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).getProtectionSettingsManager();
                    ((api.Y0.ProtectionSettingsManager) o1).q7(i0);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).timeoutView;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = api.N8.o.m(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).getProtectionSettingsManager();
                    ((api.Y0.ProtectionSettingsManager) o1).c7(i0);
                case 8:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.z9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        i0 = api.e.l.Ep;
        ((api.android.widget.TextView) savedInstanceState).setText(i0);
        iA2 = api.e.f.m9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        i0 = api.e.l.Cp;
        ((api.android.widget.TextView) savedInstanceState).setText(i0);
        iA2 = api.e.f.A6;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        i0 = api.e.l.Ep;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) savedInstanceState).setMiddleTitle(i0);
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).getProtectionSettingsManager();
        i0 = ((api.Y0.ProtectionSettingsManager) o0).O();
        o1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$a) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) savedInstanceState).w(i0, o1);
        savedInstanceState = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$d.e;
        i0 = api.e.f.W5;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).getProtectionSettingsManager();
        i1 = ((api.Y0.ProtectionSettingsManager) o1).K0();
        o1 = api.java.lang.String.valueOf(i1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(o1);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        o1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$b) o1).$init(savedInstanceState, o0);
        ((api.p5.Edit) o0).k(o1);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).idleTimeView = o0;
        i0 = api.e.f.y9;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).getProtectionSettingsManager();
        i0 = ((api.Y0.ProtectionSettingsManager) o0).V();
        o0 = api.java.lang.String.valueOf(i0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view).setText(o0);
        api.kotlin.jvm.internal.Intrinsics.d(view);
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$c) o0).$init(savedInstanceState, view);
        ((api.p5.Edit) view).k(o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).timeoutView = view;
        return;
    }
}
