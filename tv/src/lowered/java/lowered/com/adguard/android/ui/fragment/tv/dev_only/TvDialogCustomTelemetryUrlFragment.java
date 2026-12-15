package lowered.com.adguard.android.ui.fragment.tv.dev_only;

/** TvDialogCustomTelemetryUrlFragment.kt (com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) */
public final class TvDialogCustomTelemetryUrlFragment {
    /** Lm6/g; */
    public Object devSettingsManager;
    /** Lf4/e; */
    public Object softInputAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object input;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).devSettingsManager = o0;
        o0 = api.f4.TvSoftInputModeAssistant.$allocate();
        ((api.f4.TvSoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).softInputAssistant = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDialogCustomTelemetryUrlFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment.t(arg1, arg2);
        return;
    }

    /** s()Lt/a; */
    public static Object getDevSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).devSettingsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.t.DevSettingsManager.class);
        return o0;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDialogCustomTelemetryUrlFragment;Landroid/view/View;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) arg1).getDevSettingsManager();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) arg1).input;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    ((api.t.DevSettingsManager) arg2).d(o0);
                    ((api.G3.TvDialogFragment) arg1).n();
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).input;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.O;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).softInputAssistant;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.f4.TvSoftInputModeAssistant) savedInstanceState).g(o0);
                    iA2 = api.e.e.F0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).input = savedInstanceState;
                    iA2 = api.e.e.N;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).input;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).getDevSettingsManager();
                    o0 = ((api.t.DevSettingsManager) o0).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).setText(o0);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).getEditTextView();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i5 = 3;
                    i6 = 0;
                    o6 = null;
                    l2 = 0L;
                    i4 = 0;
                    o4 = null;
                    api.T3.RequestFocusExtensions.e(o1, l2, i4, i5, o6);
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$a) o0).$init(self, view);
                    api.T3.ConstructLEITExtensions.a(savedInstanceState, o0);
                case 4:
                    if (view == null) { block = 6; continue; }
                case 5:
                    savedInstanceState = api.I1.g.$allocate();
                    ((api.I1.g) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 6:
                    return;
            }
        }
    }
}
