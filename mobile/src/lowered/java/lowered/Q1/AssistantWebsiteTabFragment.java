package lowered.Q1;

/** AssistantWebsiteTabFragment.kt (Q1.p) */
public final class AssistantWebsiteTabFragment {
    /** Le7/g; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Q1.AssistantFragment) self).$init();
        o0 = api.Q1.FragmentExtensions$f$p$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Q1.FragmentExtensions$f$p$f) o0).$init(o1);
        o2 = api.I2.AssistantViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.Q1.FragmentViewModelLazy$g$p$g.$allocate();
        ((api.Q1.FragmentViewModelLazy$g$p$g) o3).$init(self);
        o4 = api.Q1.FragmentViewModelLazy$h$p$h.$allocate();
        ((api.Q1.FragmentViewModelLazy$h$p$h) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.Q1.AssistantWebsiteTabFragment) self).k = o0;
        return;
    }

    /** A(LQ1/p;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object A(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.Q1.AssistantWebsiteTabFragment) arg1).C(arg2, arg3);
        return arg1;
    }

    /** B()LI2/m; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q1.AssistantWebsiteTabFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AssistantViewModel.class);
        return o0;
    }

    /** C(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object C(Object self, Object recyclerView, Object websites) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.Q1.AssistantWebsiteTabFragment$e.$allocate();
        ((api.Q1.AssistantWebsiteTabFragment$e) o0).$init(websites, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** y(LQ1/p;)LI2/m; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.Q1.AssistantWebsiteTabFragment) arg1).getVm();
        return arg1;
    }

    /** z(LQ1/p;ILandroid/os/Bundle;)V */
    public static void z(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.o0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        i0 = api.e.f.x7;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        o0 = ((api.Q1.AssistantWebsiteTabFragment) self).getVm();
        o0 = ((api.I2.AssistantViewModel) o0).getLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.Q1.AssistantWebsiteTabFragment$c.$allocate();
        ((api.Q1.AssistantWebsiteTabFragment$c) o2).$init(self, savedInstanceState, view);
        view = api.Q1.AssistantWebsiteTabFragment$d.$allocate();
        ((api.Q1.AssistantWebsiteTabFragment$d) view).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, view);
        view = ((api.Q1.AssistantWebsiteTabFragment) self).getVm();
        ((api.I2.AssistantViewModel) view).D();
        return;
    }
}
