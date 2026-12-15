package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) */
public final class AllowListFragment {
    /** Le7/g; */
    public Object threading;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object collapsedSearchView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object collapsingView;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$l.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).threading = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$m) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$n) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$o) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AllowListViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$p) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$q) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).n = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.T(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;II)V */
    public static void C(Object arg1, int arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.X(arg1, arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Ly4/b;)V */
    public static void D(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).N(arg2, arg3, arg4);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;ZLkotlin/jvm/functions/Function1;Ly4/b;)V */
    public static void E(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).O(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LN4/Q; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)Lm3/N; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).getThreading();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LI2/g; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).getVm();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;LN4/Q;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/a;Lt7/a;LC5/b;)LN4/Q; */
    public static Object J(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).U(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).V(arg2, arg3);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V */
    public static void L(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).Y(arg2, arg3, arg4);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V */
    public static void M(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).Z();
        return;
    }

    /** Q()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** T(LL4/b;Landroid/view/View;)V */
    public static void T(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** X(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;II)V */
    public static void X(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "$it";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(arg2, arg3);
        return;
    }

    /** N(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Ly4/b;)V */
    public static void N(Object self, Object inputView, Object addExclusionToRecycler, Object dialog) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).getThreading();
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d) o1).$init(inputView, self, addExclusionToRecycler, dialog);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** O(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;ZLkotlin/jvm/functions/Function1;Ly4/b;)V */
    public static void O(Object self, Object exclusion, Object inputView, int enabled, Object editRuleInRecycler, Object dialog) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).getThreading();
        o0 = ((api.m3.Threading) o0).getBackground();
        o8 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$e.$allocate();
        o1 = o8;
        o2 = inputView;
        o3 = self;
        o4 = exclusion;
        i5 = enabled;
        o6 = editRuleInRecycler;
        o7 = dialog;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$e) o1).$init(o2, o3, o4, i5, o6, o7);
        ((api.m3.WorkExecutor$P) o0).d(o8);
        return;
    }

    /** P()Lz/e; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.WebsiteAllowListScreen;
        return o0;
    }

    /** R()LI2/g; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AllowListViewModel.class);
        return o0;
    }

    /** S(Landroid/widget/ImageView;)V */
    public static void S(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.y;
        o1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h) o1).$init(self, option);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.e2.d.$allocate();
        ((api.e2.d) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** U(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/a;Lt7/a;LC5/b;)LN4/Q; */
    public static Object U(Object self, Object recyclerView, Object searchView, Object showAddExclusionDialog, Object showEditExclusionDialog, Object removeExclusion, Object restoreExclusion, Object setExclusionState, Object allExclusions, Object disabledExclusions, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0;
        o11 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i.$allocate();
        o0 = o11;
        o1 = searchView;
        o2 = configurationHolder;
        o3 = disabledExclusions;
        o4 = self;
        o5 = setExclusionState;
        o6 = showAddExclusionDialog;
        o7 = allExclusions;
        o8 = removeExclusion;
        o9 = restoreExclusion;
        o10 = showEditExclusionDialog;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = recyclerView;
        o0 = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o11, i0, o1);
        return o0;
    }

    /** V(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void V(Object self, Object sourceView, Object addExclusionToRecycler) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) o4).$init(self, addExclusionToRecycler);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Add exclusion dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** W(Ljava/lang/ref/WeakReference;II)V */
    public static void W(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.e2.e.$allocate();
                    ((api.e2.e) o0).$init(arg1, arg2, arg3);
                    ((api.android.view.View) arg1).post(o0);
                case 2:
                    return;
            }
        }
    }

    /** Y(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V */
    public static void Y(Object self, Object arg1, int enabled, Object editRuleInRecycler) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k) o4).$init(arg1, self, enabled, editRuleInRecycler);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Edit exclusion";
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
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.l.z1;
                    o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = -1;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).P();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.Z1;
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
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o6).softInputModeAssistant;
                    i2 = api.e.f.U7;
                    o2 = ((api.android.view.View) o0).findViewById(i2);
                    o3 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o1).A(o2);
                    i1 = api.e.f.z8;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i1 = api.e.f.k2;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o6).collapsedSearchView = o1;
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o6).collapsingView = o1;
                    i1 = api.e.f.V5;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    i2 = api.e.f.A6;
                    o2 = ((api.android.view.View) o0).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    i3 = api.e.f.U7;
                    o3 = ((api.android.view.View) o0).findViewById(i3);
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView.class);
                    i3 = api.e.f.i7;
                    o0 = ((api.android.view.View) o0).findViewById(i3);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o6).S(o0);
                case 2:
                    o7 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o8 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o6).collapsingView;
                    o10 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) o6).collapsedSearchView;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i3 = api.e.f.z9;
                    o11 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.V5;
                    o12 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.m9;
                    o13 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.A6;
                    o14 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.X2;
                    o15 = api.java.lang.Integer.valueOf(i3);
                    i3 = api.e.f.z8;
                    o16 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Integer[] {(api.java.lang.Integer) o11, (api.java.lang.Integer) o12, (api.java.lang.Integer) o13, (api.java.lang.Integer) o14, (api.java.lang.Integer) o15, (api.java.lang.Integer) o16};
                    o3 = api.f7.q.p(o3);
                    o3 = api.e7.Tuples$t.a(o0, o3);
                    o11 = api.f7.L.e(o3);
                    i3 = api.e.f.k2;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i9 = api.e.f.l2;
                    o9 = api.java.lang.Integer.valueOf(i9);
                    o3 = new api.java.lang.Integer[] {(api.java.lang.Integer) o3, (api.java.lang.Integer) o9};
                    o3 = api.f7.q.p(o3);
                    o0 = api.e7.Tuples$t.a(o0, o3);
                    o12 = api.f7.L.e(o0);
                    o9 = o5;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o7).a(o8, o9, o10, o11, o12);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).getVm();
                    o7 = ((api.I2.AllowListViewModel) o0).getConfigurationLiveData();
                    o8 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
                    o9 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f.$allocate();
                    o0 = o9;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) o0).$init(o1, o2, o3, o4, o5);
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$g) o0).$init(o9);
                    ((api.g5.RealTimeLiveData) o7).observe(o8, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).getVm();
                    ((api.I2.AllowListViewModel) o0).r();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) self).getVm();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(o6, o0, o2, i1, o2);
                    return;
            }
        }
    }
}
