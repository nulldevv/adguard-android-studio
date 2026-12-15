package lowered.Q1;

/** AssistantAppTabFragment.kt (Q1.h) */
public final class AssistantAppTabFragment {
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object iconCache;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Q1.AssistantFragment) self).$init();
        o0 = api.Q1.FragmentExtensions$f$h$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Q1.FragmentExtensions$f$h$f) o0).$init(o1);
        o2 = api.I2.AssistantViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.Q1.FragmentViewModelLazy$g$h$g.$allocate();
        ((api.Q1.FragmentViewModelLazy$g$h$g) o3).$init(self);
        o4 = api.Q1.FragmentViewModelLazy$h$h$h.$allocate();
        ((api.Q1.FragmentViewModelLazy$h$h$h) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.Q1.AssistantAppTabFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.Q1.h$i.$allocate();
        ((api.Q1.h$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.Q1.AssistantAppTabFragment) self).iconCache = o0;
        return;
    }

    /** A(LQ1/h;ILandroid/os/Bundle;)V */
    public static void A(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** B(LQ1/h;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object B(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.Q1.AssistantAppTabFragment) arg1).E(arg2, arg3);
        return arg1;
    }

    /** C()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q1.AssistantAppTabFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** D()LI2/m; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q1.AssistantAppTabFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AssistantViewModel.class);
        return o0;
    }

    /** y(LQ1/h;)Lx5/n; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.Q1.AssistantAppTabFragment) arg1).getIconCache();
        return arg1;
    }

    /** z(LQ1/h;)LI2/m; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.Q1.AssistantAppTabFragment) arg1).getVm();
        return arg1;
    }

    /** E(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object E(Object self, Object recyclerView, Object apps) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.Q1.AssistantAppTabFragment$e.$allocate();
        ((api.Q1.AssistantAppTabFragment$e) o0).$init(apps, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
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
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        i0 = api.e.f.x7;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        o1 = ((api.Q1.AssistantAppTabFragment) self).getVm();
        o1 = ((api.I2.AssistantViewModel) o1).getLiveData();
        o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o3 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        o3 = api.Q1.AssistantAppTabFragment$c.$allocate();
        ((api.Q1.AssistantAppTabFragment$c) o3).$init(self, o0, savedInstanceState);
        savedInstanceState = api.Q1.AssistantAppTabFragment$d.$allocate();
        ((api.Q1.AssistantAppTabFragment$d) savedInstanceState).$init(o3);
        ((api.g5.RealTimeLiveData) o1).observe(o2, savedInstanceState);
        savedInstanceState = ((api.Q1.AssistantAppTabFragment) self).getVm();
        ((api.I2.AssistantViewModel) savedInstanceState).D();
        savedInstanceState = ((api.android.view.View) view).getContext();
        o0 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        i0 = api.e.b.c;
        iA2 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(savedInstanceState, i0));
        o0 = api.W4.MakeRoundedExtensions$l.Bottom;
        api.W4.MakeRoundedExtensions$g.b(view, Float.intBitsToFloat(iA2), o0);
        return;
    }
}
