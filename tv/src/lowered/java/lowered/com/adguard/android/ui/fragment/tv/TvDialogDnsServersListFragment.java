package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) */
public final class TvDialogDnsServersListFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$b; */
    public static Object n;
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object localization;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** LL3/o; */
    public Object assistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$o) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$p) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$q) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogDnsServersListViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$r) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$s) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).j = o0;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$n) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/o;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).assistant = arg2;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object B(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).J(arg2, arg3);
        return arg1;
    }

    /** E()LB4/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).localization;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.Localization.class);
        return o0;
    }

    /** J(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object J(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$m) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.L3.LinearRecyclerPackager$l.b(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;)Ljava/util/List; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).C(arg2);
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)LL3/o; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).assistant;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;)Ljava/util/List; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).D(arg2);
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)LB4/f; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).getLocalization();
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;)Ljava/util/List; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).F(arg2);
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).recyclerView;
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;Z)Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h; */
    public static Object x(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).G(arg2, arg3);
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)Lb2/o; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).getVm();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V */
    public static void z(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) arg1).I();
        return;
    }

    /** C(Lb2/o$c;)Ljava/util/List; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel$c) arg1).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.b2.TvDialogDnsServersListViewModel$e.class);
                    o6 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c.$allocate();
                    o7 = ((api.b2.TvDialogDnsServersListViewModel$e) o4).a();
                    o8 = api.y4.Holder.$allocate();
                    i4 = ((api.b2.TvDialogDnsServersListViewModel$e) o4).b();
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    ((api.y4.Holder) o8).$init(o4);
                    o4 = ((api.b2.TvDialogDnsServersListViewModel$c) arg1).a();
                    i4 = ((api.java.util.List) o4).size();
                    i9 = 1;
                    i4 = i4 - i9;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i9 = i2;
                case 7:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c) o6).$init(self, o7, o8, i9);
                    ((api.java.util.Collection) o1).add(o6);
                    i3 = i5;
                    block = 1; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** D(Lb2/o$c;)Ljava/util/List; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel$c) arg1).c();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.b2.TvDialogDnsServersListViewModel$d.class);
                    o3 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e.$allocate();
                    o4 = ((api.b2.TvDialogDnsServersListViewModel$d) o2).b();
                    o5 = api.y4.Holder.$allocate();
                    i6 = ((api.b2.TvDialogDnsServersListViewModel$d) o2).a();
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    ((api.y4.Holder) o5).$init(o6);
                    o6 = api.y4.Holder.$allocate();
                    o2 = ((api.b2.TvDialogDnsServersListViewModel$d) o2).b();
                    o7 = ((api.b2.TvDialogDnsServersListViewModel$c) arg1).d();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o7);
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.y4.Holder) o6).$init(o2);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e) o3).$init(self, o4, o5, o6);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** F(Lb2/o$c;)Ljava/util/List; */
    public static Object F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel$c) arg1).e();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.b2.TvDialogDnsServersListViewModel$e.class);
                    o6 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c.$allocate();
                    o7 = ((api.b2.TvDialogDnsServersListViewModel$e) o4).a();
                    o8 = api.y4.Holder.$allocate();
                    i4 = ((api.b2.TvDialogDnsServersListViewModel$e) o4).b();
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    ((api.y4.Holder) o8).$init(o4);
                    o4 = ((api.b2.TvDialogDnsServersListViewModel$c) arg1).e();
                    i4 = ((api.java.util.List) o4).size();
                    i9 = 1;
                    i4 = i4 - i9;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i9 = i2;
                case 7:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c) o6).$init(self, o7, o8, i9);
                    ((api.java.util.Collection) o1).add(o6);
                    i3 = i5;
                    block = 1; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** G(Lb2/o$c;Z)Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h; */
    public static Object G(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h.$allocate();
        o1 = api.y4.Holder.$allocate();
        arg1 = ((api.b2.TvDialogDnsServersListViewModel$c) arg1).b();
        iA1 = ((api.b2.TvDialogDnsServersListViewModel$b) arg1).a();
        arg1 = api.java.lang.Boolean.valueOf(iA1);
        ((api.y4.Holder) o1).$init(arg1);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h) o0).$init(self, o1, arg2);
        return o0;
    }

    /** H()Lb2/o; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogDnsServersListViewModel.class);
        return o0;
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).recyclerView;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapter();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).recyclerView;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i0 = i0 + -1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).scrollToPosition(i0);
                case 4:
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).recyclerView;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.s;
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
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).assistant = o0;
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).getVm();
        ((api.b2.TvDialogDnsServersListViewModel) o0).j();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = "tv-add-dns-server";
                    iA2 = ((api.android.os.BaseBundle) savedInstanceState).getBoolean(o0);
                    savedInstanceState = api.java.lang.Boolean.valueOf(iA2);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    savedInstanceState = null;
                case 3:
                    i0 = api.e.e.m1;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).recyclerView = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment) self).getVm();
                    view = ((api.b2.TvDialogDnsServersListViewModel) view).getConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$k) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$l) o2).$init(o1);
                    ((api.c4.RealTimeLiveData) view).observe(o0, o2);
                    view = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(savedInstanceState, view);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    view = api.android.os.Bundle.$allocate();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    ((api.android.os.Bundle) view).$init(savedInstanceState);
                    iA2 = api.e.e.p;
                    ((api.W3.NavigationFragment) self).h(iA2, view);
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (view == null) { block = 6; continue; }
                case 5:
                    ((api.android.os.Bundle) view).clear();
                case 6:
                    return;
            }
        }
    }
}
