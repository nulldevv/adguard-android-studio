package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) */
public final class AdBlockingFragment {
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object assistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$i) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$j) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AdBlockingViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$k) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$l) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;LI2/d$a;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) arg1).J(arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) arg1).assistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)LI2/d; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) arg1).getVm();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;ILandroid/os/Bundle;)V */
    public static void E(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;[IILandroid/os/Bundle;)V */
    public static void F(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Landroid/widget/ImageView;Z)V */
    public static void G(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) arg1).M(arg2, arg3);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) arg1).assistant = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) arg1).N(arg2, arg3);
        return arg1;
    }

    /** N(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object N(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$g) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** J(Ljava/util/List;LI2/d$a;)V */
    public static void J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b.$allocate();
                    i1 = ((api.I2.AdBlockingViewModel$a) arg2).a();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b) o0).$init(self, i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a.$allocate();
                    i1 = ((api.I2.AdBlockingViewModel$a) arg2).b();
                    o2 = ((api.I2.AdBlockingViewModel$a) arg2).c();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a) o0).$init(self, i1, o2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c.$allocate();
                    i1 = ((api.I2.AdBlockingViewModel$a) arg2).d();
                    o2 = ((api.I2.AdBlockingViewModel$a) arg2).c();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c) o0).$init(self, i1, o2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.I2.AdBlockingViewModel$a) arg2).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d.$allocate();
                    o1 = ((api.I2.AdBlockingViewModel$a) arg2).e();
                    arg2 = ((api.I2.AdBlockingViewModel$a) arg2).c();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d) o0).$init(self, o1, arg2);
                    ((api.java.util.List) arg1).add(o0);
                    return;
            }
        }
    }

    /** K()Lz/e; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.AdBlockingProtectionScreen;
        return o0;
    }

    /** L()LI2/d; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AdBlockingViewModel.class);
        return o0;
    }

    /** M(Landroid/widget/ImageView;Z)V */
    public static void M(Object self, Object adBlockingIcon, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.h;
                    ((api.android.widget.ImageView) adBlockingIcon).setImageResource(enabled);
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.i;
                    ((api.android.widget.ImageView) adBlockingIcon).setImageResource(enabled);
                case 3:
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) self).K();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.Y1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) self).assistant = o0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) self).getVm();
        ((api.I2.AdBlockingViewModel) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.x7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i0 = api.e.f.U7;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.androidx.recyclerview.widget.RecyclerView.class);
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) self).getVm();
        o0 = ((api.I2.AdBlockingViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$e) o2).$init(self, view, savedInstanceState);
        view = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$f) view).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, view);
        view = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
