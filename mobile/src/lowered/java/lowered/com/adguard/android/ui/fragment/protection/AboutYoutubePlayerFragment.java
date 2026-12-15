package lowered.com.adguard.android.ui.fragment.protection;

/** AboutYoutubePlayerFragment.kt (com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) */
public final class AboutYoutubePlayerFragment {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$b) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$c) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AboutYoutubePlayerViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$d) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$e) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) self).m = o0;
        return;
    }

    /** B()Lz/e; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.HowToBlockAdOnYoutubeScreen;
        return o0;
    }

    /** C()LI2/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AboutYoutubePlayerViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) self).B();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.a0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        view = ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
