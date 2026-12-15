package lowered.com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistFragment.kt (com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) */
public final class TvDialogAllowlistFragment {
    /** LL3/o; */
    public Object recyclerAssistant;
    /** Lm6/g; */
    public Object k;
    /** Landroid/widget/Button; */
    public Object removeButton;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$f) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$g) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$h) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogAllowlistViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$i) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$j) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).k = o0;
        return;
    }

    /** A(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object A(Object self, Object recyclerView, Object holder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e) o0).$init(holder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.L3.LinearRecyclerPackager$l.b(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment.z(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;)LL3/o; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) arg1).recyclerView;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;)Lb2/l; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) arg1).getVm();
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;LL3/o;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object w(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) arg1).A(arg2, arg3);
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Lb2/l$b;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) arg1).B(arg2);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Landroid/view/View;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.M1;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.G3.TvDialogFragment.q(arg1, iA1, o0, i1, o0);
        return;
    }

    /** B(Lb2/l$b;)V */
    public static void B(Object self, Object configuration) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    configuration = ((api.b2.TvDialogAllowlistViewModel$b) configuration).a();
                    iA1 = ((api.java.util.Collection) configuration).isEmpty();
                    i0 = 1;
                    iA1 = iA1 ^ i0;
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    configuration = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).removeButton;
                    if (configuration == null) { block = 5; continue; }
                case 2:
                    api.T3.VisibilityExtensions.c(configuration);
                    block = 5; continue;
                case 3:
                    configuration = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).removeButton;
                    if (configuration == null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.T3.VisibilityExtensions.b(configuration, i1, i0, o2);
                case 5:
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).recyclerView;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.o;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).getVm();
        ((api.b2.TvDialogAllowlistViewModel) o0).h();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.m1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).recyclerView = savedInstanceState;
                    iA2 = api.e.e.o1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    iA2 = 0;
                    savedInstanceState = null;
                    if (view == null) { block = 2; continue; }
                case 1:
                    o0 = api.L1.e.$allocate();
                    ((api.L1.e) o0).$init(self);
                    ((api.android.view.View) view).setOnClickListener(o0);
                    block = 3; continue;
                case 2:
                    view = savedInstanceState;
                case 3:
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).removeButton = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).getVm();
                    view = ((api.b2.TvDialogAllowlistViewModel) view).f();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$c) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$d) o2).$init(o1);
                    ((api.c4.RealTimeLiveData) view).observe(o0, o2);
                    view = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).recyclerView;
                    if (view == null) { block = 5; continue; }
                case 4:
                    o0 = api.U1.ScrollUpFinishHelper.$allocate();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    ((api.U1.ScrollUpFinishHelper) o0).$init(i1, i2, savedInstanceState);
                    ((api.androidx.recyclerview.widget.RecyclerView) view).addOnScrollListener(o0);
                case 5:
                    return;
            }
        }
    }

    /** y()Lb2/l; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment) self).k;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogAllowlistViewModel.class);
        return o0;
    }
}
