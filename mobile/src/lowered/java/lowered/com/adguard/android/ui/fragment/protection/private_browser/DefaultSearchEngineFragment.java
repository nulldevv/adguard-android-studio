package lowered.com.adguard.android.ui.fragment.protection.private_browser;

/** DefaultSearchEngineFragment.kt (com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) */
public final class DefaultSearchEngineFragment {
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$e) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$f) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$g) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.DefaultSearchEngineViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$h) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$i) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;)LI2/r; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) arg1).getVm();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;LN4/Q;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) arg1).G(arg2, arg3);
        return arg1;
    }

    /** G(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object G(Object self, Object view, Object configurationHolder) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i1 = api.e.f.U7;
        o3 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d) o3).$init(configurationHolder, self);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = view;
        view = api.N4.LinearRecyclerPackager$K.c(o0, i1, o2, o3, i4, o5);
        return view;
    }

    /** F()LI2/r; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.DefaultSearchEngineViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.z0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        i0 = api.e.f.U7;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o1 = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) self).getVm();
        o1 = ((api.I2.DefaultSearchEngineViewModel) o1).c();
        o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o3 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        o3 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$b) o3).$init(self, view, savedInstanceState, o0);
        view = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$c) view).$init(o3);
        ((api.g5.RealTimeLiveData) o1).observe(o2, view);
        view = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment) self).getVm();
        ((api.I2.DefaultSearchEngineViewModel) view).d();
        return;
    }
}
