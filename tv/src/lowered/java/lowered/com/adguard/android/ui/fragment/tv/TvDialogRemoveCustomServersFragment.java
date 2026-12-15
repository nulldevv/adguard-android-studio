package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogRemoveCustomServersFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) */
public final class TvDialogRemoveCustomServersFragment {
    /** Lm6/g; */
    public Object j;
    /** LL3/o; */
    public Object recyclerAssistant;
    /** Landroid/widget/Button; */
    public Object closeButton;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$e) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$f) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$g) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogRemoveCustomServersViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$h) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$i) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.y(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.G3.TvDialogFragment) arg1).n();
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;)LL3/o; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;)Lb2/r; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) arg1).getVm();
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;LL3/o;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object w(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) arg1).z(arg2, arg3);
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.G3.TvDialogFragment) arg1).n();
        return;
    }

    /** z(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object z(Object self, Object recyclerView, Object holder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d) o0).$init(holder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.L3.LinearRecyclerPackager$l.b(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) self).closeButton;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.C;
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
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.V;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) self).closeButton = savedInstanceState;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.G1.C.$allocate();
                    ((api.G1.C) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 2:
                    iA2 = api.e.e.m1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.androidx.recyclerview.widget.RecyclerView.class);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) self).getVm();
                    savedInstanceState = ((api.b2.TvDialogRemoveCustomServersViewModel) savedInstanceState).c();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$b) o1).$init(self, view);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$c) o2).$init(o1);
                    ((api.c4.RealTimeLiveData) savedInstanceState).observe(o0, o2);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) self).getVm();
                    ((api.b2.TvDialogRemoveCustomServersViewModel) savedInstanceState).d();
                    savedInstanceState = api.U1.ScrollUpFinishHelper.$allocate();
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    ((api.U1.ScrollUpFinishHelper) savedInstanceState).$init(i2, i0, o1);
                    ((api.androidx.recyclerview.widget.RecyclerView) view).addOnScrollListener(savedInstanceState);
                    return;
            }
        }
    }

    /** x()Lb2/r; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogRemoveCustomServersViewModel.class);
        return o0;
    }
}
