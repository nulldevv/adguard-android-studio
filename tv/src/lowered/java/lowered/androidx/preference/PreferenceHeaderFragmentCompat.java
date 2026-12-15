package lowered.androidx.preference;

/** PreferenceHeaderFragmentCompat.kt (androidx.preference.PreferenceHeaderFragmentCompat) */
public abstract class PreferenceHeaderFragmentCompat {
    /** Landroidx/activity/OnBackPressedCallback; */
    public Object onBackPressedCallback;

    /** onCreatePreferenceHeader()Landroidx/preference/PreferenceFragmentCompat; */
    public abstract Object onCreatePreferenceHeader();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$init();
        return;
    }

    /** access$getOnBackPressedCallback$p(Landroidx/preference/PreferenceHeaderFragmentCompat;)Landroidx/activity/OnBackPressedCallback; */
    public static Object access$getOnBackPressedCallback$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.preference.PreferenceHeaderFragmentCompat) arg1).onBackPressedCallback;
        return arg1;
    }

    /** b(Landroidx/preference/PreferenceHeaderFragmentCompat;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.preference.PreferenceHeaderFragmentCompat.onViewCreated$lambda$u002d10(arg1);
        return;
    }

    /** buildContentView(Landroid/view/LayoutInflater;)Landroidx/slidingpanelayout/widget/SlidingPaneLayout; */
    public static Object buildContentView(Object self, Object inflater) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.$allocate();
        o1 = ((api.android.view.LayoutInflater) inflater).getContext();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).$init(o1);
        i1 = api.androidx.preference.R$id.preferences_sliding_pane_layout;
        ((api.android.view.View) o0).setId(i1);
        o1 = api.androidx.fragment.app.FragmentContainerView.$allocate();
        o2 = ((api.android.view.LayoutInflater) inflater).getContext();
        ((api.androidx.fragment.app.FragmentContainerView) o1).$init(o2);
        i2 = api.androidx.preference.R$id.preferences_header;
        ((api.android.view.View) o1).setId(i2);
        o2 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.$allocate();
        o3 = ((api.androidx.fragment.app.Fragment) self).getResources();
        i4 = api.androidx.preference.R$dimen.preferences_header_width;
        i3 = ((api.android.content.res.Resources) o3).getDimensionPixelSize(i4);
        i4 = -1;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o2).$init(i3, i4);
        o3 = ((api.androidx.fragment.app.Fragment) self).getResources();
        i5 = api.androidx.preference.R$integer.preferences_header_pane_weight;
        i3 = ((api.android.content.res.Resources) o3).getInteger(i5);
        i3 = Float.floatToRawIntBits((float) i3);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o2).weight = Float.intBitsToFloat(i3);
        ((api.android.view.ViewGroup) o0).addView(o1, o2);
        o1 = api.androidx.fragment.app.FragmentContainerView.$allocate();
        inflater = ((api.android.view.LayoutInflater) inflater).getContext();
        ((api.androidx.fragment.app.FragmentContainerView) o1).$init(inflater);
        iA1 = api.androidx.preference.R$id.preferences_detail;
        ((api.android.view.View) o1).setId(iA1);
        inflater = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.$allocate();
        o2 = ((api.androidx.fragment.app.Fragment) self).getResources();
        i3 = api.androidx.preference.R$dimen.preferences_detail_width;
        i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) inflater).$init(i2, i4);
        o2 = ((api.androidx.fragment.app.Fragment) self).getResources();
        i3 = api.androidx.preference.R$integer.preferences_detail_pane_weight;
        i2 = ((api.android.content.res.Resources) o2).getInteger(i3);
        i2 = Float.floatToRawIntBits((float) i2);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) inflater).weight = Float.intBitsToFloat(i2);
        ((api.android.view.ViewGroup) o0).addView(o1, inflater);
        return o0;
    }

    /** onViewCreated$lambda-10(Landroidx/preference/PreferenceHeaderFragmentCompat;)V */
    public static void onViewCreated$lambda$u002d10(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.preference.PreferenceHeaderFragmentCompat) arg1).onBackPressedCallback;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getChildFragmentManager();
                    iA0 = ((api.androidx.fragment.app.FragmentManager) arg1).getBackStackEntryCount();
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    ((api.androidx.activity.OnBackPressedCallback) o0).setIsEnabled(iA0);
                    return;
            }
        }
    }

    /** openPreferenceHeader(Landroid/content/Intent;)V */
    public static void openPreferenceHeader(Object self, Object intent) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (intent != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.fragment.app.Fragment) self).startActivity(intent);
                    return;
            }
        }
    }

    /** openPreferenceHeader(Landroidx/preference/Preference;)V */
    public static void openPreferenceHeader2(Object self, Object header) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) header).getFragment();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    header = ((api.androidx.preference.Preference) header).getIntent();
                    ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).openPreferenceHeader(header);
                    return;
                case 2:
                    o0 = ((api.androidx.preference.Preference) header).getFragment();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getFragmentFactory();
                    o2 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o2 = ((api.android.content.Context) o2).getClassLoader();
                    o0 = ((api.androidx.fragment.app.FragmentFactory) o1).instantiate(o2, o0);
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    header = ((api.androidx.preference.Preference) header).getExtras();
                    ((api.androidx.fragment.app.Fragment) o0).setArguments(header);
                case 8:
                    header = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    iA1 = ((api.androidx.fragment.app.FragmentManager) header).getBackStackEntryCount();
                    i1 = 1;
                    if (iA1 <= 0) { block = 10; continue; }
                case 9:
                    header = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    i2 = 0;
                    o2 = null;
                    header = ((api.androidx.fragment.app.FragmentManager) header).getBackStackEntryAt(i2);
                    o2 = "childFragmentManager.getBackStackEntryAt(0)";
                    api.kotlin.jvm.internal.Intrinsics.e(header, o2);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    iA1 = ((api.androidx.fragment.app.FragmentManager$BackStackEntry) header).getId();
                    ((api.androidx.fragment.app.FragmentManager) o2).popBackStack(iA1, i1);
                case 10:
                    header = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o2 = "childFragmentManager";
                    api.kotlin.jvm.internal.Intrinsics.e(header, o2);
                    header = ((api.androidx.fragment.app.FragmentManager) header).beginTransaction();
                    o2 = "beginTransaction()";
                    api.kotlin.jvm.internal.Intrinsics.e(header, o2);
                    ((api.androidx.fragment.app.FragmentTransaction) header).setReorderingAllowed(i1);
                    i1 = api.androidx.preference.R$id.preferences_detail;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.androidx.fragment.app.FragmentTransaction) header).replace(i1, o0);
                    o0 = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).getSlidingPaneLayout();
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).isOpen();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = 4099;
                    ((api.androidx.fragment.app.FragmentTransaction) header).setTransition(i0);
                case 12:
                    o0 = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).getSlidingPaneLayout();
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).openPane();
                    ((api.androidx.fragment.app.FragmentTransaction) header).commit();
                    return;
            }
        }
    }

    /** getSlidingPaneLayout()Landroidx/slidingpanelayout/widget/SlidingPaneLayout; */
    public static Object getSlidingPaneLayout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).requireView();
        o0 = bridge.Runtime.cast(o0, api.androidx.slidingpanelayout.widget.SlidingPaneLayout.class);
        return o0;
    }

    /** onAttach(Landroid/content/Context;)V */
    public static void onAttach(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onAttach(context);
        context = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
        o0 = "parentFragmentManager";
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        context = ((api.androidx.fragment.app.FragmentManager) context).beginTransaction();
        o0 = "beginTransaction()";
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        ((api.androidx.fragment.app.FragmentTransaction) context).setPrimaryNavigationFragment(self);
        ((api.androidx.fragment.app.FragmentTransaction) context).commit();
        return;
    }

    /** onCreateInitialDetailFragment()Landroidx/fragment/app/Fragment; */
    public static Object onCreateInitialDetailFragment(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    i1 = api.androidx.preference.R$id.preferences_header;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(i1);
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat.class);
                    o1 = ((api.androidx.preference.PreferenceFragmentCompat) o0).getPreferenceScreen();
                    i1 = ((api.androidx.preference.PreferenceGroup) o1).getPreferenceCount();
                    i2 = 0;
                    o2 = null;
                    if (i1 > 0) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o1 = ((api.androidx.preference.PreferenceFragmentCompat) o0).getPreferenceScreen();
                    i1 = ((api.androidx.preference.PreferenceGroup) o1).getPreferenceCount();
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (i3 >= i1) { block = 10; continue; }
                case 5:
                    i4 = i3 + 1;
                    o5 = ((api.androidx.preference.PreferenceFragmentCompat) o0).getPreferenceScreen();
                    o3 = ((api.androidx.preference.PreferenceGroup) o5).getPreference(i3);
                    o5 = "headerFragment.preferenc\u2026reen.getPreference(index)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o5);
                    o5 = ((api.androidx.preference.Preference) o3).getFragment();
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    i3 = i4;
                    block = 4; continue;
                case 7:
                    o0 = ((api.androidx.preference.Preference) o3).getFragment();
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getFragmentFactory();
                    o2 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o2 = ((api.android.content.Context) o2).getClassLoader();
                    o2 = ((api.androidx.fragment.app.FragmentFactory) o1).instantiate(o2, o0);
                case 10:
                    return o2;
                case 11:
                    o0 = api.java.lang.NullPointerException.$allocate();
                    o1 = "null cannot be cast to non-null type androidx.preference.PreferenceFragmentCompat";
                    ((api.java.lang.NullPointerException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    container = "inflater";
                    api.kotlin.jvm.internal.Intrinsics.f(inflater, container);
                    inflater = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).buildContentView(inflater);
                    container = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    iA3 = api.androidx.preference.R$id.preferences_header;
                    container = ((api.androidx.fragment.app.FragmentManager) container).findFragmentById(iA3);
                    if (container != null) { block = 2; continue; }
                case 1:
                    container = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).onCreatePreferenceHeader();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o0 = "childFragmentManager";
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    savedInstanceState = ((api.androidx.fragment.app.FragmentManager) savedInstanceState).beginTransaction();
                    o0 = "beginTransaction()";
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentTransaction) savedInstanceState).setReorderingAllowed(i0);
                    i0 = api.androidx.preference.R$id.preferences_header;
                    ((api.androidx.fragment.app.FragmentTransaction) savedInstanceState).add(i0, container);
                    ((api.androidx.fragment.app.FragmentTransaction) savedInstanceState).commit();
                case 2:
                    iA2 = 3;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) inflater).setLockMode(iA2);
                    return inflater;
            }
        }
    }

    /** onPreferenceStartFragment(Landroidx/preference/PreferenceFragmentCompat;Landroidx/preference/Preference;)Z */
    public static int onPreferenceStartFragment(Object self, Object caller, Object pref) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "caller";
                    api.kotlin.jvm.internal.Intrinsics.f(caller, o0);
                    o0 = "pref";
                    api.kotlin.jvm.internal.Intrinsics.f(pref, o0);
                    i0 = ((api.androidx.fragment.app.Fragment) caller).getId();
                    i1 = api.androidx.preference.R$id.preferences_header;
                    i2 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).openPreferenceHeader2(pref);
                    return i2;
                case 2:
                    iA1 = ((api.androidx.fragment.app.Fragment) caller).getId();
                    i0 = api.androidx.preference.R$id.preferences_detail;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    caller = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    caller = ((api.androidx.fragment.app.FragmentManager) caller).getFragmentFactory();
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o0 = ((api.android.content.Context) o0).getClassLoader();
                    o1 = ((api.androidx.preference.Preference) pref).getFragment();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    caller = ((api.androidx.fragment.app.FragmentFactory) caller).instantiate(o0, o1);
                    o0 = "childFragmentManager.fra\u2026.fragment!!\n            )";
                    api.kotlin.jvm.internal.Intrinsics.e(caller, o0);
                    pref = ((api.androidx.preference.Preference) pref).getExtras();
                    ((api.androidx.fragment.app.Fragment) caller).setArguments(pref);
                    pref = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o0 = "childFragmentManager";
                    api.kotlin.jvm.internal.Intrinsics.e(pref, o0);
                    pref = ((api.androidx.fragment.app.FragmentManager) pref).beginTransaction();
                    o0 = "beginTransaction()";
                    api.kotlin.jvm.internal.Intrinsics.e(pref, o0);
                    ((api.androidx.fragment.app.FragmentTransaction) pref).setReorderingAllowed(i2);
                    i0 = api.androidx.preference.R$id.preferences_detail;
                    ((api.androidx.fragment.app.FragmentTransaction) pref).replace(i0, caller);
                    iA1 = 4099;
                    ((api.androidx.fragment.app.FragmentTransaction) pref).setTransition(iA1);
                    iA1 = 0;
                    caller = null;
                    ((api.androidx.fragment.app.FragmentTransaction) pref).addToBackStack(caller);
                    ((api.androidx.fragment.app.FragmentTransaction) pref).commit();
                    return i2;
                case 4:
                    iA1 = 0;
                    caller = null;
                    return iA1;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    view = api.androidx.preference.PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback.$allocate();
                    ((api.androidx.preference.PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback) view).$init(self);
                    ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).onBackPressedCallback = view;
                    view = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).getSlidingPaneLayout();
                    iA2 = api.androidx.core.view.ViewCompat.isLaidOut(view);
                    if (iA2 == 0) { block = 7; continue; }
                case 1:
                    iA2 = ((api.android.view.View) view).isLayoutRequested();
                    if (iA2 != 0) { block = 7; continue; }
                case 2:
                    view = api.androidx.preference.PreferenceHeaderFragmentCompat.access$getOnBackPressedCallback$p(self);
                    api.kotlin.jvm.internal.Intrinsics.c(view);
                    savedInstanceState = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).getSlidingPaneLayout();
                    iA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) savedInstanceState).isSlideable();
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    savedInstanceState = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).getSlidingPaneLayout();
                    iA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) savedInstanceState).isOpen();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    iA2 = 1;
                    block = 6; continue;
                case 5:
                    iA2 = 0;
                    savedInstanceState = null;
                case 6:
                    ((api.androidx.activity.OnBackPressedCallback) view).setIsEnabled(iA2);
                    block = 8; continue;
                case 7:
                    savedInstanceState = api.androidx.preference.PreferenceHeaderFragmentCompat$onViewCreated$$inlined$doOnLayout$1.$allocate();
                    ((api.androidx.preference.PreferenceHeaderFragmentCompat$onViewCreated$$inlined$doOnLayout$1) savedInstanceState).$init(self);
                    ((api.android.view.View) view).addOnLayoutChangeListener(savedInstanceState);
                case 8:
                    view = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    savedInstanceState = api.androidx.preference.a.$allocate();
                    ((api.androidx.preference.a) savedInstanceState).$init(self);
                    ((api.androidx.fragment.app.FragmentManager) view).addOnBackStackChangedListener(savedInstanceState);
                    view = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    iA2 = (view instanceof api.androidx.activity.OnBackPressedDispatcherOwner ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    view = bridge.Runtime.cast(view, api.androidx.activity.OnBackPressedDispatcherOwner.class);
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    view = null;
                case 11:
                    if (view != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    view = ((api.androidx.activity.OnBackPressedDispatcherOwner) view).getOnBackPressedDispatcher();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).onBackPressedCallback;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.androidx.activity.OnBackPressedDispatcher) view).addCallback(savedInstanceState, o0);
                case 14:
                    return;
            }
        }
    }

    /** onViewStateRestored(Landroid/os/Bundle;)V */
    public static void onViewStateRestored(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewStateRestored(savedInstanceState);
                    if (savedInstanceState != null) { block = 4; continue; }
                case 1:
                    savedInstanceState = ((api.androidx.preference.PreferenceHeaderFragmentCompat) self).onCreateInitialDetailFragment();
                    if (savedInstanceState != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o1 = "childFragmentManager";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = "beginTransaction()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentTransaction) o0).setReorderingAllowed(i1);
                    i1 = api.androidx.preference.R$id.preferences_detail;
                    ((api.androidx.fragment.app.FragmentTransaction) o0).replace(i1, savedInstanceState);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                case 4:
                    return;
            }
        }
    }
}
