package lowered.androidx.navigation.fragment;

/** androidx.navigation.fragment.AbstractListDetailFragment */
public abstract class AbstractListDetailFragment {
    /** Landroidx/navigation/fragment/NavHostFragment; */
    public Object _detailPaneNavHostFragment;
    public int graphId;
    /** Landroidx/activity/OnBackPressedCallback; */
    public Object onBackPressedCallback;

    /** onCreateListPaneView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public abstract Object onCreateListPaneView(Object arg1, Object arg2, Object arg3);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$init();
        return;
    }

    /** access$getOnBackPressedCallback$p(Landroidx/navigation/fragment/AbstractListDetailFragment;)Landroidx/activity/OnBackPressedCallback; */
    public static Object access$getOnBackPressedCallback$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) arg1).onBackPressedCallback;
        return arg1;
    }

    /** getDetailPaneNavHostFragment()Landroidx/navigation/fragment/NavHostFragment; */
    public static Object getDetailPaneNavHostFragment(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self)._detailPaneNavHostFragment;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " was called before onCreateView().";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** getSlidingPaneLayout()Landroidx/slidingpanelayout/widget/SlidingPaneLayout; */
    public static Object getSlidingPaneLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).requireView();
        o1 = "null cannot be cast to non-null type androidx.slidingpanelayout.widget.SlidingPaneLayout";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.slidingpanelayout.widget.SlidingPaneLayout.class);
        return o0;
    }

    /** onCreateDetailPaneNavHostFragment()Landroidx/navigation/fragment/NavHostFragment; */
    public static Object onCreateDetailPaneNavHostFragment(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).graphId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.navigation.fragment.NavHostFragment.Companion;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.androidx.navigation.fragment.NavHostFragment$Companion.create$default(o1, i0, o3, i2, o3);
                    return o0;
                case 2:
                    o0 = api.androidx.navigation.fragment.NavHostFragment.$allocate();
                    ((api.androidx.navigation.fragment.NavHostFragment) o0).$init();
                    return o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "inflater";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg2 = "android-support-nav:fragment:graphId";
                    iA2 = ((api.android.os.BaseBundle) arg3).getInt(arg2);
                    ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).graphId = iA2;
                case 2:
                    arg2 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.$allocate();
                    o0 = ((api.android.view.LayoutInflater) arg1).getContext();
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg2).$init(o0);
                    i0 = api.androidx.navigation.fragment.R$id.sliding_pane_layout;
                    ((api.android.view.View) arg2).setId(i0);
                    arg3 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).onCreateListPaneView(arg1, arg2, arg3);
                    i0 = api.kotlin.jvm.internal.p.b(arg3, arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.android.view.View) arg3).getParent();
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) arg2).addView(arg3);
                case 5:
                    arg3 = api.androidx.fragment.app.FragmentContainerView.$allocate();
                    o0 = ((api.android.view.LayoutInflater) arg1).getContext();
                    o1 = "inflater.context";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.androidx.fragment.app.FragmentContainerView) arg3).$init(o0);
                    i0 = api.androidx.navigation.fragment.R$id.sliding_pane_detail_container;
                    ((api.android.view.View) arg3).setId(i0);
                    arg1 = ((api.android.view.LayoutInflater) arg1).getContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    i0 = api.androidx.navigation.fragment.R$dimen.sliding_pane_detail_pane_width;
                    iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
                    o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.$allocate();
                    i1 = -1;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).$init(iA1, i1);
                    iA1 = 0x3f800000;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).weight = Float.intBitsToFloat(iA1);
                    ((api.android.view.ViewGroup) arg2).addView(arg3, o0);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    iA3 = api.androidx.navigation.fragment.R$id.sliding_pane_detail_container;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).findFragmentById(iA3);
                    iA3 = 1;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.fragment.NavHostFragment.class);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).onCreateDetailPaneNavHostFragment();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o1 = "childFragmentManager";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = "beginTransaction()";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).setReorderingAllowed(iA3);
                    i1 = api.androidx.navigation.fragment.R$id.sliding_pane_detail_container;
                    ((api.androidx.fragment.app.FragmentTransaction) o0).add(i1, arg1);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                case 8:
                    ((api.androidx.navigation.fragment.AbstractListDetailFragment) self)._detailPaneNavHostFragment = arg1;
                    arg1 = api.androidx.navigation.fragment.AbstractListDetailFragment$InnerOnBackPressedCallback.$allocate();
                    ((api.androidx.navigation.fragment.AbstractListDetailFragment$InnerOnBackPressedCallback) arg1).$init(arg2);
                    ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).onBackPressedCallback = arg1;
                    iA1 = api.androidx.core.view.ViewCompat.isLaidOut(arg2);
                    if (iA1 == 0) { block = 15; continue; }
                case 9:
                    iA1 = ((api.android.view.View) arg2).isLayoutRequested();
                    if (iA1 != 0) { block = 15; continue; }
                case 10:
                    arg1 = api.androidx.navigation.fragment.AbstractListDetailFragment.access$getOnBackPressedCallback$p(self);
                    api.kotlin.jvm.internal.p.d(arg1);
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg2).isSlideable();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg2).isOpen();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    iA3 = 0;
                    arg3 = null;
                case 14:
                    ((api.androidx.activity.OnBackPressedCallback) arg1).setEnabled(iA3);
                    block = 16; continue;
                case 15:
                    arg1 = api.androidx.navigation.fragment.AbstractListDetailFragment$onCreateView$$inlined$doOnLayout$1.$allocate();
                    ((api.androidx.navigation.fragment.AbstractListDetailFragment$onCreateView$$inlined$doOnLayout$1) arg1).$init(self, arg2);
                    ((api.android.view.View) arg2).addOnLayoutChangeListener(arg1);
                case 16:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).requireActivity();
                    arg1 = ((api.androidx.activity.ComponentActivity) arg1).getOnBackPressedDispatcher();
                    arg3 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "viewLifecycleOwner";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).onBackPressedCallback;
                    api.kotlin.jvm.internal.p.d(o0);
                    ((api.androidx.activity.OnBackPressedDispatcher) arg1).addCallback(arg3, o0);
                    return arg2;
            }
        }
    }

    /** onInflate(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V */
    public static void onInflate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onInflate(arg1, arg2, arg3);
                    arg3 = api.androidx.navigation.R$styleable.NavHost;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, arg3);
                    arg2 = "context.obtainStyledAttr\u2026yleable.NavHost\n        )";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    iA2 = api.androidx.navigation.R$styleable.NavHost_navGraph;
                    iA3 = 0;
                    arg3 = null;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA2, iA3);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).graphId = iA2;
                case 2:
                    arg2 = api.e7.E.a;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** onListPaneViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onListPaneViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "view";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(arg1);
                    i0 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).graphId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = "android-support-nav:fragment:graphId";
                    ((api.android.os.BaseBundle) arg1).putInt(o1, i0);
                case 2:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        arg1 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).getSlidingPaneLayout();
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
        o0 = "listPaneView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).onListPaneViewCreated(arg1, arg2);
        return;
    }

    /** onViewStateRestored(Landroid/os/Bundle;)V */
    public static void onViewStateRestored(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewStateRestored(arg1);
                    arg1 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).onBackPressedCallback;
                    api.kotlin.jvm.internal.p.d(arg1);
                    o0 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).getSlidingPaneLayout();
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).isSlideable();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.fragment.AbstractListDetailFragment) self).getSlidingPaneLayout();
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).isOpen();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.androidx.activity.OnBackPressedCallback) arg1).setEnabled(i0);
                    return;
            }
        }
    }
}
