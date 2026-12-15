package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDisableIntegrationFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment) */
public final class TvDialogDisableIntegrationFragment {
    /** Lm6/g; */
    public Object j;
    /** Landroid/view/View; */
    public Object disable;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$b) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$c) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogDisableIntegrationViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$d) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment$e) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogDisableIntegrationFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment.v(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogDisableIntegrationFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment.u(arg1, arg2);
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogDisableIntegrationFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment) arg1).getVm();
        ((api.b2.TvDialogDisableIntegrationViewModel) arg2).b();
        ((api.G3.TvDialogFragment) arg1).dismiss();
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogDisableIntegrationFragment;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.G3.TvDialogFragment) arg1).dismiss();
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment) self).disable;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.r;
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
        iA2 = api.e.e.m0;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o0 = api.G1.q.$allocate();
        ((api.G1.q) o0).$init(self);
        ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment) self).disable = savedInstanceState;
        iA2 = api.e.e.R;
        view = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = api.G1.r.$allocate();
        ((api.G1.r) savedInstanceState).$init(self);
        ((api.android.view.View) view).setOnClickListener(savedInstanceState);
        return;
    }

    /** t()Lb2/n; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDisableIntegrationFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogDisableIntegrationViewModel.class);
        return o0;
    }
}
