package lowered.com.adguard.android.ui.fragment.tv.protection.adblocking;

/** com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment */
public final class TvAdBlockingFragment {
    /** Lm6/g; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.e) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$d) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.b.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) arg1).o();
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o3, arg1);
                    i4 = api.e.g.G;
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    arg1 = "tv_user_filter_mode";
                    o0 = api.c2.a.HttpsFilter;
                    ((api.android.os.Bundle) o6).putSerializable(arg1, o0);
                    arg1 = api.m6.E.a;
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    o1 = "User rules";
                    i5 = 0;
                    o5 = null;
                    o7 = arg2;
                    api.G3.d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** o()Lb2/b; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.b.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.H;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.e.q1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o2 = arg2;
        o2 = bridge.Runtime.cast(o2, api.android.widget.ScrollView.class);
        iA2 = api.e.e.e1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o1 = arg2;
        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        iA2 = api.e.e.w;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o3 = arg2;
        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.J;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o4 = arg2;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.C;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o5 = arg2;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.Z1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o6 = arg2;
        o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        iA2 = api.e.e.r0;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o7 = arg2;
        o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        iA2 = api.e.e.t0;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg2 = api.L1.a.$allocate();
        ((api.L1.a) arg2).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) self).o();
        arg1 = ((api.b2.b) arg1).b();
        arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o9 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a.$allocate();
        o0 = o9;
        o8 = self;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$b) o0).$init(o9);
        ((api.c4.h) arg1).observe(arg2, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment) self).o();
        ((api.b2.b) arg1).c();
        return;
    }
}
