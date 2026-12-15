package lowered.com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt (com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) */
public final class PermissionsForAutoUpdateFragment {
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object o;
    /** LJ5/a; */
    public Object permissionStateBox;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Landroid/widget/LinearLayout; */
    public Object container;
    /** Landroid/widget/LinearLayout; */
    public Object containerSuccess;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$m.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$m) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$n) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$o) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$p) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$q) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.PermissionsForAutoUpdateViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$r) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$s) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).o = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** B(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.M(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)Landroid/widget/LinearLayout; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg1).containerSuccess;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LD1/h; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg1).getLinks();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LJ5/a; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg1).permissionStateBox;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg1).preloader;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LI2/O; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View; */
    public static Object H(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg1).L(arg2, arg3, arg4);
        return arg1;
    }

    /** J()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** M(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = "$permission";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
                    arg5 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
                    arg5 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
                    arg5 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$c.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) arg5)[iA0];
                    iA4 = 1;
                    if (iA0 == iA4) { block = 4; continue; }
                case 1:
                    iA4 = 2;
                    if (iA0 == iA4) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(arg4);
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg2).P(arg3, arg4);
                    block = 5; continue;
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(arg4);
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) arg2).O(arg3, arg4);
                case 5:
                    return;
            }
        }
    }

    /** I()Lz/e; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.AutomaticFiltersUpdate;
        return o0;
    }

    /** K()LI2/O; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).o;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.PermissionsForAutoUpdateViewModel.class);
        return o0;
    }

    /** L(ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View; */
    public static Object L(Object self, int layout, Object activity, Object permission) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.view.LayoutInflater.from(activity);
                    o1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).container;
                    i2 = 0;
                    o2 = null;
                    oA1 = ((api.android.view.LayoutInflater) o0).inflate(layout, o1, i2);
                    i0 = api.e.f.k6;
                    o0 = ((api.android.view.View) oA1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) permission).getTitle();
                    ((api.android.widget.TextView) o0).setText(i1);
                case 2:
                    i0 = api.e.f.j6;
                    o0 = ((api.android.view.View) oA1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a) permission).getSummary();
                    ((api.android.widget.TextView) o0).setText(i1);
                case 4:
                    i0 = api.e.f.i6;
                    o0 = ((api.android.view.View) oA1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.n2.a.$allocate();
                    ((api.n2.a) o1).$init(permission, self, activity, oA1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    return oA1;
            }
        }
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel) o0).getPermissionsLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$d) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$g) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** O(Landroid/app/Activity;Landroid/view/View;)V */
    public static void O(Object self, Object activity, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        ((api.I2.PermissionsForAutoUpdateViewModel) o0).i();
        o1 = api.g5.Navigation.a;
        o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e) o3).$init(self, view);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o2 = activity;
        api.g5.Navigation.i(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** P(Landroid/app/Activity;Landroid/view/View;)V */
    public static void P(Object self, Object activity, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        o1 = api.z.EventName.AllowRunInBackgroundClick;
        o2 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).I();
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        o1 = api.z.EventRefererPage.RunInBackground;
        o2 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).I();
        ((api.M5.TelemetryViewModel) o0).b(o1, o2);
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        ((api.I2.PermissionsForAutoUpdateViewModel) o0).i();
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getBus();
        o1 = api.I2.PermissionsForAutoUpdateViewModel$a.$allocate();
        o2 = api.z.EventName.AllowRunBatteryClick;
        o3 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).I();
        ((api.I2.PermissionsForAutoUpdateViewModel$a) o1).$init(o2, o3);
        o2 = api.I2.PermissionsForAutoUpdateViewModel$a.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        ((api.m3.Bus$e) o0).a(o2, o1);
        o0 = api.g5.Navigation.a;
        o1 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) o1).$init(self, view, activity);
        ((api.g5.Navigation) o0).j(activity, o1);
        return;
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).container;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.J5.StateBoxBuilder.$allocate();
                    o3 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o3).$init();
                    ((api.J5.StateBoxBuilder) o2).$init(o3);
                    o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$b.AllDisabled;
                    o4 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) o4).$init(o1, self, o0);
                    o2 = ((api.J5.StateBoxBuilder) o2).a(o3, o4);
                    o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$b.AlarmDisabled;
                    o4 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$i) o4).$init(o1, self, o0);
                    o2 = ((api.J5.StateBoxBuilder) o2).a(o3, o4);
                    o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$b.BatteryDisabled;
                    o4 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$j) o4).$init(o1, self, o0);
                    o0 = ((api.J5.StateBoxBuilder) o2).a(o3, o4);
                    o2 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$b.AllEnabled;
                    o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$k) o3).$init(o1, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
                    o2 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$b.InProgress;
                    o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$l) o3).$init(o1, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
                    o0 = ((api.J5.StateBoxBuilder) o0).c(o2);
                    ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).permissionStateBox = o0;
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).I();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.o1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
                    o0 = ((api.I2.PermissionsForAutoUpdateViewModel) o0).getPermissionsLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    ((api.androidx.lifecycle.LiveData) o0).removeObservers(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).container;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 2:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        ((api.I2.PermissionsForAutoUpdateViewModel) o0).i();
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        l1 = 1000L;
        ((api.I2.PermissionsForAutoUpdateViewModel) o0).e(l1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).preloader = savedInstanceState;
        iA2 = api.e.f.s2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.LinearLayout.class);
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).container = savedInstanceState;
        iA2 = api.e.f.t2;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.android.widget.LinearLayout.class);
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).containerSuccess = view;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).Q();
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).N();
        view = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
