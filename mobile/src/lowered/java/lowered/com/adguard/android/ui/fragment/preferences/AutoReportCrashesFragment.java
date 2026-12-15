package lowered.com.adguard.android.ui.fragment.preferences;

/** AutoReportCrashesFragment.kt (com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) */
public final class AutoReportCrashesFragment {
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object settingsManager;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).settingsManager = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;)La1/a; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) arg1).getSettingsManager();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Z)V */
    public static void C(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) arg1).G(arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;Landroid/widget/ImageView;Z)V */
    public static void D(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) arg1).H(arg2, arg3);
        return;
    }

    /** E()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** F()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** G(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Z)V */
    public static void G(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.e.e.q0;
                    api.p5.StartImage$a.a(arg1, arg2, i2, i1, o0);
                    block = 3; continue;
                case 2:
                    arg2 = api.e.e.r0;
                    api.p5.StartImage$a.a(arg1, arg2, i2, i1, o0);
                case 3:
                    return;
            }
        }
    }

    /** H(Landroid/widget/ImageView;Z)V */
    public static void H(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.e.e.s0;
                    ((api.android.widget.ImageView) arg1).setImageResource(arg2);
                    block = 3; continue;
                case 2:
                    arg2 = api.e.e.t0;
                    ((api.android.widget.ImageView) arg1).setImageResource(arg2);
                case 3:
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
        iA3 = api.e.g.u1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.V5;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
                    i0 = api.e.f.A6;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).getSettingsManager();
                    i1 = ((api.a1.SettingsManager) o1).getAutomaticCrashReporting();
                    api.kotlin.jvm.internal.Intrinsics.d(savedInstanceState);
                    ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).H(savedInstanceState, i1);
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).G(o0, i1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$a) o2).$init(self, savedInstanceState, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).w(i1, o2);
                    iA2 = api.e.f.D6;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.TextView.class);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 6; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(savedInstanceState);
                    i1 = api.e.l.lj;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).getLinks();
                    o3 = "auto_report_crashes";
                    o2 = ((api.D1.Links) o2).m(o3);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    savedInstanceState = o0;
                    block = 4; continue;
                case 3:
                    i3 = 1;
                    o2 = api.java.util.Arrays.copyOf(o2, i3);
                    savedInstanceState = ((api.android.content.Context) savedInstanceState).getString(i1, o2);
                    i1 = 63;
                    savedInstanceState = api.androidx.core.text.HtmlCompat.fromHtml(savedInstanceState, i1);
                case 4:
                    if (savedInstanceState == null) { block = 6; continue; }
                case 5:
                    o0 = api.com.adguard.android.extension.CharSequenceExtensionsKt.a(savedInstanceState);
                case 6:
                    ((api.android.widget.TextView) view).setText(o0);
                    savedInstanceState = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) view).setMovementMethod(savedInstanceState);
                    return;
            }
        }
    }
}
