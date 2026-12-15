package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) */
public final class FiltersFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$a; */
    public static Object t;
    /** Lo2/u; */
    public Object catalogHost;
    /** Le7/g; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object collapsedSearchView;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o7 = api.o2.FragmentSettingHost.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).M();
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$d) o4).$init(self);
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.FragmentSettingHost) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).catalogHost = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FiltersViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).n = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)V */
    public static void B(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).K();
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Ljava/lang/String;LN4/S;)Z */
    public static int C(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).L(arg2, arg3);
        return iA0;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)Lo2/u; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).catalogHost;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)LN4/Q; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).searchView;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;ILandroid/os/Bundle;)V */
    public static void G(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q; */
    public static Object I(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).O(arg2, arg3, arg4);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Ljava/util/List;LC5/b;)Ljava/util/List; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) arg1).P(arg2, arg3);
        return arg1;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "filter_ids";
                    i2 = 0;
                    o2 = null;
                    ((api.android.os.Bundle) o0).putIntegerArrayList(o1, o2);
                case 2:
                    return;
            }
        }
    }

    /** L(Ljava/lang/String;LN4/S;)Z */
    public static int L(Object self, Object query, Object recyclerEntity) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (recyclerEntity instanceof api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i0 = (recyclerEntity instanceof api.o2.SettingRow ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    recyclerEntity = bridge.Runtime.cast(recyclerEntity, api.o2.SettingRow.class);
                    o0 = ((api.o2.SettingRow) recyclerEntity).b();
                    o0 = ((api.o2.SettingDescriptor) o0).getKey();
                    i0 = (o0 instanceof api.o2.SettingKey$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = api.X1.FiltersScreenSearch.a;
                    iA1 = ((api.X1.FiltersScreenSearch) o0).c(recyclerEntity, query);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = i2;
                case 7:
                    return i1;
            }
        }
    }

    /** M()Lz/e; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.FiltersScreen;
        return o0;
    }

    /** N()LI2/A; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FiltersViewModel.class);
        return o0;
    }

    /** O(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q; */
    public static Object O(Object self, Object recyclerView, Object searchView, Object holder) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h) o0).$init(searchView, holder, self);
        iA2 = 2;
        iA3 = 0;
        holder = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, holder, o0, iA2, holder);
        return recyclerView;
    }

    /** P(Ljava/util/List;LC5/b;)Ljava/util/List; */
    public static Object P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 39; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.N4.RecyclerEntities$S.class);
                    o2 = ((api.C5.OptionalHolder) arg2).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.FiltersViewModel$a.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o1 = api.f7.q.m();
                    block = 38; continue;
                case 4:
                    i3 = (o1 instanceof api.o2.SettingRow ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingRow.class);
                    block = 7; continue;
                case 6:
                    o1 = o4;
                case 7:
                    if (o1 == null) { block = 10; continue; }
                case 8:
                    o1 = ((api.o2.SettingRow) o1).b();
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.o2.SettingDescriptor) o1).getKey();
                    block = 11; continue;
                case 10:
                    o1 = o4;
                case 11:
                    i3 = (o1 instanceof api.o2.SettingKey$c ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingKey$c.class);
                    block = 14; continue;
                case 13:
                    o1 = o4;
                case 14:
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    o1 = api.f7.q.m();
                    block = 38; continue;
                case 16:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o5 = ((api.I2.FiltersViewModel$a) o2).b();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 17:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 20; continue; }
                case 18:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.o2.CatalogRow.class);
                    o7 = ((api.o2.CatalogRow) o7).a();
                    o7 = ((api.o2.SettingDescriptor) o7).getKey();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o1);
                    if (i7 == 0) { block = 17; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o6 = o4;
                case 21:
                    o6 = bridge.Runtime.cast(o6, api.o2.CatalogRow.class);
                    if (o6 == null) { block = 24; continue; }
                case 22:
                    o5 = ((api.o2.CatalogRow) o6).a();
                    if (o5 == null) { block = 24; continue; }
                case 23:
                    o5 = ((api.o2.SettingDescriptor) o5).getTitle();
                    block = 25; continue;
                case 24:
                    o5 = o4;
                case 25:
                    i6 = (o5 instanceof api.o2.SettingText$g ? 1 : 0);
                    if (i6 == 0) { block = 27; continue; }
                case 26:
                    o4 = o5;
                    o4 = bridge.Runtime.cast(o4, api.o2.SettingText$g.class);
                case 27:
                    if (o4 == null) { block = 29; continue; }
                case 28:
                    o5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c.$allocate();
                    i4 = ((api.o2.SettingText$g) o4).getResId();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c) o5).$init(i4);
                    ((api.java.util.ArrayList) o3).add(o5);
                case 29:
                    o2 = ((api.I2.FiltersViewModel$a) o2).b();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 30:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 34; continue; }
                case 31:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.o2.CatalogRow.class);
                    o7 = ((api.o2.CatalogRow) o6).a();
                    o7 = ((api.o2.SettingDescriptor) o7).getCategory();
                    o7 = ((api.o2.SettingCategory) o7).getEntryKey();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o1);
                    if (i7 == 0) { block = 30; continue; }
                case 32:
                    o6 = ((api.o2.CatalogRow) o6).a();
                    o6 = ((api.o2.SettingDescriptor) o6).getKey();
                    i6 = (o6 instanceof api.o2.SettingKey$b ? 1 : 0);
                    if (i6 == 0) { block = 30; continue; }
                case 33:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 30; continue;
                case 34:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o4, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.java.lang.Iterable) o4).iterator();
                case 35:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.o2.CatalogRow.class);
                    o5 = ((api.o2.CatalogRow) o4).a();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).catalogHost;
                    o4 = ((api.o2.CatalogRow) o4).b();
                    o4 = api.o2.EntityAdapter.a(o5, o6, o4);
                    ((api.java.util.Collection) o1).add(o4);
                    block = 35; continue;
                case 37:
                    ((api.java.util.ArrayList) o3).addAll(o1);
                    o1 = o3;
                case 38:
                    api.f7.q.C(o0, o1);
                    block = 1; continue;
                case 39:
                    return o0;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).M();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.M0;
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
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).recyclerAssistant = o0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).recyclerView = o0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i8 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o2 = view;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).softInputModeAssistant;
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o3 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o0).A(o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i8 = 0;
                    o8 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = "filter_ids";
                    o0 = ((api.android.os.Bundle) o0).getIntegerArrayList(o1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.f7.q.Z0(o0);
                    block = 4; continue;
                case 3:
                    o0 = o8;
                case 4:
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).recyclerView = o5;
                    i1 = api.e.f.z8;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).searchView = o1;
                    i1 = api.e.f.k2;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).collapsedSearchView = o1;
                    i1 = api.e.f.u7;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i1 = api.e.f.K8;
                    o4 = ((api.android.view.View) o2).findViewById(i1);
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i15 = 1;
                    ((api.com.google.android.material.appbar.AppBarLayout) o6).setExpanded(i15);
                    o9 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).searchView;
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).collapsedSearchView;
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i10 = api.e.f.z9;
                    o10 = api.java.lang.Integer.valueOf(i10);
                    i13 = api.e.f.V5;
                    o13 = api.java.lang.Integer.valueOf(i13);
                    i14 = api.e.f.K8;
                    o14 = api.java.lang.Integer.valueOf(i14);
                    o10 = new api.java.lang.Integer[] {(api.java.lang.Integer) o10, (api.java.lang.Integer) o13, (api.java.lang.Integer) o14};
                    o10 = api.f7.q.p(o10);
                    o10 = api.e7.Tuples$t.a(o1, o10);
                    o13 = api.f7.L.e(o10);
                    i10 = api.e.f.k2;
                    o10 = api.java.lang.Integer.valueOf(i10);
                    i14 = api.e.f.l2;
                    o14 = api.java.lang.Integer.valueOf(i14);
                    o10 = new api.java.lang.Integer[] {(api.java.lang.Integer) o10, (api.java.lang.Integer) o14};
                    o10 = api.f7.q.p(o10);
                    o1 = api.e7.Tuples$t.a(o1, o10);
                    o14 = api.f7.L.e(o1);
                    o10 = o6;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o9).a(o10, o11, o12, o13, o14);
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).searchView;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o9 = api.X1.FiltersScreenSearch.a;
                    o0 = ((api.X1.FiltersScreenSearch) o9).a(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).setText(o0);
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).getVm();
                    o9 = ((api.I2.FiltersViewModel) o0).g();
                    o10 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o0);
                    o11 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e.$allocate();
                    o0 = o11;
                    o1 = self;
                    o2 = view;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e) o0).$init(o1, o2, o3, o4, o5, o6);
                    o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$g) o0).$init(o11);
                    ((api.g5.RealTimeLiveData) o9).observe(o10, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).searchView;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) o7).collapsedSearchView;
                    o0 = new api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT[] {(api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1};
                    o0 = api.f7.q.r(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$f) o2).$init(o7, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).setEndIconClickListener(o2);
                    block = 10; continue;
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).getVm();
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(o7, o0, o8, i15, o8);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).getVm();
                    ((api.I2.CatalogViewModel) o0).f();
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
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).K();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).searchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersFragment) self).collapsedSearchView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }
}
