package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) */
public final class FilterRequestsFragment {
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object iconCache;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Landroid/view/View; */
    public Object resetButton;
    /** LC5/b; */
    public Object connectionGroupStateHolder;
    /** LC5/b; */
    public Object firewallSubItemCheckedHolder;
    /** LC5/b; */
    public Object connectionSubItemCheckedHolder;
    /** LC5/b; */
    public Object webRequestGroupStateHolder;
    /** Ljava/util/Map; */
    public Object resourceTypeCheckedHolders;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.FilterRequestsViewModel$k.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).iconCache = o0;
        o0 = api.C5.OptionalHolder.$allocate();
        i2 = 1;
        ((api.C5.OptionalHolder) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).connectionGroupStateHolder = o0;
        o0 = api.C5.OptionalHolder.$allocate();
        ((api.C5.OptionalHolder) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).firewallSubItemCheckedHolder = o0;
        o0 = api.C5.OptionalHolder.$allocate();
        ((api.C5.OptionalHolder) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).connectionSubItemCheckedHolder = o0;
        o0 = api.C5.OptionalHolder.$allocate();
        ((api.C5.OptionalHolder) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).webRequestGroupStateHolder = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).resourceTypeCheckedHolders = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.V(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.W(arg1, arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).connectionGroupStateHolder;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).connectionSubItemCheckedHolder;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).firewallSubItemCheckedHolder;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)Lx5/n; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).getIconCache();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LN4/Q; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)Ljava/util/Map; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).resourceTypeCheckedHolders;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/f;)I */
    public static int J(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).S(arg2);
        return iA0;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/g;)I */
    public static int K(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).T(arg2);
        return iA0;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).getVm();
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).webRequestGroupStateHolder;
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V */
    public static void N(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).Y();
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V */
    public static void O(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).Z();
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object P(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).a0(arg2);
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object Q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).b0(arg2);
        return arg1;
    }

    /** R()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** V(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).getVm();
        ((api.V2.FilterRequestsViewModel$k) arg2).b();
        arg1 = api.androidx.navigation.fragment.FragmentKt.findNavController(arg1);
        ((api.androidx.navigation.NavController) arg1).popBackStack();
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o7 = null;
        int i2 = 0, i6 = 0, i7 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).getVm();
                    ((api.V2.FilterRequestsViewModel$k) arg3).q();
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) arg1).recyclerAssistant;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.N4.RecyclerAssistant) arg1).a();
                case 2:
                    o0 = api.h5.Animation.a;
                    o1 = new api.android.view.View[] {(api.android.view.View) arg2};
                    o5 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$d) o5).$init(arg2);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i2 = 1;
                    l3 = 0L;
                    api.h5.Animation.l(o0, o1, i2, l3, o5, i6, o7);
                    return;
            }
        }
    }

    /** S(LG/f;)I */
    public static int S(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$c.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.P7;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.O7;
                case 5:
                    return iA1;
            }
        }
    }

    /** T(LG/g;)I */
    public static int T(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA1 = api.e.l.U7;
                    block = 9; continue;
                case 3:
                    iA1 = api.e.l.S7;
                    block = 9; continue;
                case 4:
                    iA1 = api.e.l.X7;
                    block = 9; continue;
                case 5:
                    iA1 = api.e.l.V7;
                    block = 9; continue;
                case 6:
                    iA1 = api.e.l.T7;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.l.R7;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.l.W7;
                case 9:
                    return iA1;
            }
        }
    }

    /** U()LV2/k; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.FilterRequestsViewModel$k.class);
        return o0;
    }

    /** X(Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object X(Object self, Object recyclerView) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e) o0).$init(self);
        i1 = 2;
        i2 = 0;
        o2 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o2, o0, i1, o2);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).recyclerAssistant = recyclerView;
        return recyclerView;
    }

    /** Y()V */
    public static void Y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).getVm();
                    o1 = ((api.V2.FilterRequestsViewModel$k) o1).k();
                    o4 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f) o4).$init(o1, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Add app to RecentActivity filter";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** Z()V */
    public static void Z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).getVm();
                    o1 = ((api.V2.FilterRequestsViewModel$k) o1).c();
                    o4 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g) o4).$init(o1, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Add company to RecentActivity filter";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** a0(LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object a0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.V2.FilterRequestsViewModel$i) arg1).b();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.V2.FilterRequestsViewModel$i) arg1).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    block = 7; continue;
                case 3:
                    i0 = ((api.V2.FilterRequestsViewModel$i) arg1).b();
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.V2.FilterRequestsViewModel$i) arg1).a();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Unchecked;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                case 7:
                    return arg1;
            }
        }
    }

    /** b0(LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$c.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Unchecked;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                case 7:
                    return arg1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.K0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).recyclerAssistant = o0;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).resetButton = o0;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).connectionGroupStateHolder;
        ((api.C5.OptionalHolder) o0).d();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).firewallSubItemCheckedHolder;
        ((api.C5.OptionalHolder) o0).d();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).connectionSubItemCheckedHolder;
        ((api.C5.OptionalHolder) o0).d();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).webRequestGroupStateHolder;
        ((api.C5.OptionalHolder) o0).d();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).resourceTypeCheckedHolders;
        ((api.java.util.Map) o0).clear();
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.f8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).X(o0);
                    i1 = api.e.f.I1;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = new api.android.view.View[] {(api.android.view.View) o1};
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    api.W4.ShadowExtensions$o.f(o0, o1, o3, i2, o3);
                case 2:
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i2 = api.e.f.l2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o2 = api.e7.Tuples$t.a(o1, o2);
                    o2 = api.f7.L.e(o2);
                    i3 = api.e.f.z9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = api.f7.q.e(o3);
                    o1 = api.e7.Tuples$t.a(o1, o3);
                    o1 = api.f7.L.e(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o0).i(o2, o1);
                case 4:
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).resetButton = savedInstanceState;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment) self).getVm();
                    i0 = ((api.V2.FilterRequestsViewModel$k) o0).p();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) savedInstanceState).setVisibility(i0);
                    block = 7; continue;
                case 6:
                    i0 = 8;
                    ((api.android.view.View) savedInstanceState).setVisibility(i0);
                case 7:
                    i0 = api.e.f.i1;
                    view = ((api.android.view.View) view).findViewById(i0);
                    if (view == null) { block = 9; continue; }
                case 8:
                    o0 = api.l2.N.$allocate();
                    ((api.l2.N) o0).$init(self);
                    ((api.android.view.View) view).setOnClickListener(o0);
                case 9:
                    if (savedInstanceState == null) { block = 11; continue; }
                case 10:
                    view = api.l2.O.$allocate();
                    ((api.l2.O) view).$init(self, savedInstanceState);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(view);
                case 11:
                    return;
            }
        }
    }
}
