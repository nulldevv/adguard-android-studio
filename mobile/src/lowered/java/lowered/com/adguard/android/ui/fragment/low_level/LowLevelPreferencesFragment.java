package lowered.com.adguard.android.ui.fragment.low_level;

/** com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment */
public final class LowLevelPreferencesFragment {
    /** Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$b; */
    public static Object q;
    /** Le7/g; */
    public static Object r;
    /** Le7/g; */
    public Object m;
    /** Lo2/u; */
    public Object n;
    /** LN4/Q; */
    public Object o;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.q = o0;
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$a.e;
        o0 = api.e7.h.b(o0);
        api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.r = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i4 = 0, i6 = 0, i7 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$j) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$k) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$l) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.P2.e.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$m) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$n) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).m = o0;
        o0 = api.o2.u.$allocate();
        o3 = api.p2.d.$allocate();
        ((api.p2.d) o3).$init(self);
        o5 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$d) o5).$init(self);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        o2 = self;
        ((api.o2.u) o1).$init(o2, o3, o4, o5, i6, o7);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).n = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.M(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) arg1).o;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;)Lo2/u; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) arg1).n;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) arg1).p;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;)LP2/e; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) arg1).K();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;ILandroid/os/Bundle;)V */
    public static void G(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) arg1).o = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) arg1).N(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;Landroid/view/View;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) arg1).O(arg2);
        return;
    }

    /** L(Landroid/view/View;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.m;
        o1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g) o1).$init(arg1, self);
        o0 = api.L4.f.a(arg1, i0, o1);
        o1 = api.T1.d.$allocate();
        ((api.T1.d) o1).$init(o0);
        ((api.android.view.View) arg1).setOnClickListener(o1);
        return;
    }

    /** M(LL4/b;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.L4.b) arg1).show();
        return;
    }

    /** N(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i1 = api.e.f.U7;
        o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h) o3).$init(arg2, self, arg1);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = arg1;
        arg1 = api.N4.K.c(o0, i1, o2, o3, i4, o5);
        return arg1;
    }

    /** k()Le7/g; */
    public static Object k() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.r;
        return o0;
    }

    /** K()LP2/e; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.P2.e.class);
        return o0;
    }

    /** O(Landroid/view/View;)V */
    public static void O(Object self, Object arg1) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Reset to default dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = arg1;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.C1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).o = o0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 12; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).p;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getLayoutManager();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).onSaveInstanceState();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o2 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o2, o1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 10; continue; }
                case 8:
                    i2 = api.e.f.m2;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).o();
                    block = 11; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                case 11:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o2 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o2, o1);
                case 12:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.navigation.NavController) arg2).getPreviousBackStackEntry();
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg2 = ((api.androidx.navigation.NavBackStackEntry) arg2).getSavedStateHandle();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o0 = "recent_list_state";
                    arg2 = ((api.androidx.lifecycle.SavedStateHandle) arg2).get(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.android.os.Parcelable.class);
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    arg2 = null;
                case 5:
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).p = o0;
                    i0 = api.e.f.i7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).L(o0);
                case 7:
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i2 = api.e.f.l2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o2 = api.e7.t.a(o1, o2);
                    o2 = api.f7.L.e(o2);
                    i3 = api.e.f.z9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = api.f7.q.e(o3);
                    o1 = api.e7.t.a(o1, o3);
                    o1 = api.f7.L.e(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o0).i(o2, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).K();
                    o1 = ((api.I2.p) o1).c();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e) o3).$init(self, arg1, arg2, o0);
                    arg1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$f) arg1).$init(o3);
                    ((api.g5.l) o1).observe(o2, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment) self).K();
                    ((api.I2.p) arg1).f();
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o1 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                case 4:
                    i0 = ((api.Z4.k) self).$parent$v();
                    return i0;
            }
        }
    }
}
