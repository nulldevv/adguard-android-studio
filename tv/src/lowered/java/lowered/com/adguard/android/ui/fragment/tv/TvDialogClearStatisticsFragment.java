package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogClearStatisticsFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) */
public final class TvDialogClearStatisticsFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object clear;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$b) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$c) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogClearStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$d) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$e) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogClearStatisticsFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment.u(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogClearStatisticsFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment.v(arg1, arg2);
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogClearStatisticsFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) arg1).getVm();
        ((api.b2.TvDialogClearStatisticsViewModel) arg2).d();
        ((api.G3.TvDialogFragment) arg1).dismiss();
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogClearStatisticsFragment;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.G3.TvDialogFragment) arg1).dismiss();
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) self).clear;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.q;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.T;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o0 = api.G1.o.$allocate();
        ((api.G1.o) o0).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) self).clear = savedInstanceState;
        iA2 = api.e.e.R;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        savedInstanceState = api.G1.p.$allocate();
        ((api.G1.p) savedInstanceState).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener(savedInstanceState);
        return;
    }

    /** t()Lb2/m; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogClearStatisticsViewModel.class);
        return o0;
    }
}
