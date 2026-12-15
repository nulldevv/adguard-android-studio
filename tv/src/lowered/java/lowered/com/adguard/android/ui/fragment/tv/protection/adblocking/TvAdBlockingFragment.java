package lowered.com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvAdBlockingFragment.kt (com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) */
public final class TvAdBlockingFragment {
    /** Lm6/g; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.NavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$d) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvAdBlockingViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) self).j = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;Landroid/view/View;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment.p(arg1, arg2);
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;)Lb2/b; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) arg1).getVm();
        return arg1;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;Landroid/view/View;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, arg1);
                    i4 = api.e.g.G;
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    arg1 = "tv_user_filter_mode";
                    o0 = api.c2.UserFilterType.HttpsFilter;
                    ((api.android.os.Bundle) o6).putSerializable(arg1, o0);
                    arg1 = api.m6.Unit.a;
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    o1 = "User rules";
                    i5 = 0;
                    o5 = null;
                    o7 = arg2;
                    api.G3.TvDialog$d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** o()Lb2/b; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvAdBlockingViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.H;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.q1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o2 = savedInstanceState;
        o2 = bridge.Runtime.cast(o2, api.android.widget.ScrollView.class);
        iA2 = api.e.e.e1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o1 = savedInstanceState;
        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        iA2 = api.e.e.w;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o3 = savedInstanceState;
        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.J;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o4 = savedInstanceState;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.C;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o5 = savedInstanceState;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.Z1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o6 = savedInstanceState;
        o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.r0;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o7 = savedInstanceState;
        o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        iA2 = api.e.e.t0;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        savedInstanceState = api.L1.a.$allocate();
        ((api.L1.a) savedInstanceState).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener(savedInstanceState);
        view = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) self).getVm();
        view = ((api.b2.TvAdBlockingViewModel) view).b();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
        o9 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a.$allocate();
        o0 = o9;
        o8 = self;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$b) o0).$init(o9);
        ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o0);
        view = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) self).getVm();
        ((api.b2.TvAdBlockingViewModel) view).c();
        return;
    }
}
