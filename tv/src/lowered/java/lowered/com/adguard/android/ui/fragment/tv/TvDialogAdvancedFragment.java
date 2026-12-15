package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogAdvancedFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) */
public final class TvDialogAdvancedFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS; */
    public Object includeGateway;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$d) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogAdvancedViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogAdvancedFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) arg1).includeGateway;
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogAdvancedFragment;)Lb2/i; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) arg1).getVm();
        return arg1;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) self).includeGateway;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.n;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.E0;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) self).includeGateway = view;
        view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) self).getVm();
        view = ((api.b2.TvDialogAdvancedViewModel) view).b();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$a) o0).$init(self);
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$b) o1).$init(o0);
        ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o1);
        view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) self).getVm();
        ((api.b2.TvDialogAdvancedViewModel) view).c();
        return;
    }

    /** t()Lb2/i; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogAdvancedViewModel.class);
        return o0;
    }
}
