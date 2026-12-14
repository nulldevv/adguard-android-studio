package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment */
public final class TvDialogClearStatisticsFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$b) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment$c) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.m.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) arg1).t();
        ((api.b2.m) arg2).d();
        ((api.G3.b) arg1).dismiss();
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogClearStatisticsFragment;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.G3.b) arg1).dismiss();
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) self).k;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.q;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.e.T;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o0 = api.G1.o.$allocate();
        ((api.G1.o) o0).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) self).k = arg2;
        iA2 = api.e.e.R;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg2 = api.G1.p.$allocate();
        ((api.G1.p) arg2).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(arg2);
        return;
    }

    /** t()Lb2/m; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogClearStatisticsFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.m.class);
        return o0;
    }
}
