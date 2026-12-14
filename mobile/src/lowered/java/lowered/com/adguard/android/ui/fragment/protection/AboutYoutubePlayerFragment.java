package lowered.com.adguard.android.ui.fragment.protection;

/** com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment */
public final class AboutYoutubePlayerFragment {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$b) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment$c) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.c.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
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
        o0 = api.z.e.HowToBlockAdOnYoutubeScreen;
        return o0;
    }

    /** C()LI2/c; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.c.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) self).B();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.a0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AboutYoutubePlayerFragment) self).C();
        iA2 = 0;
        arg2 = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, arg2, i0, arg2);
        return;
    }
}
