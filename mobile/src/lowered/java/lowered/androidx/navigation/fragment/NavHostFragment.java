package lowered.androidx.navigation.fragment;

/** NavHostFragment.kt (androidx.navigation.fragment.NavHostFragment) */
public final class NavHostFragment {
    /** Landroidx/navigation/fragment/NavHostFragment$Companion; */
    public static Object Companion;
    public static final String KEY_DEFAULT_NAV_HOST = "android-support-nav:fragment:defaultHost";
    public static final String KEY_GRAPH_ID = "android-support-nav:fragment:graphId";
    public static final String KEY_NAV_CONTROLLER_STATE = "android-support-nav:fragment:navControllerState";
    public static final String KEY_START_DESTINATION_ARGS = "android-support-nav:fragment:startDestinationArgs";
    public boolean defaultNavHost;
    public int graphId;
    /** Le7/g; */
    public Object navHostController;
    /** Landroid/view/View; */
    public Object viewParent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.fragment.NavHostFragment$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.fragment.NavHostFragment$Companion) o0).$init(o1);
        api.androidx.navigation.fragment.NavHostFragment.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$init();
        o0 = api.androidx.navigation.fragment.NavHostFragment$navHostController$2.$allocate();
        ((api.androidx.navigation.fragment.NavHostFragment$navHostController$2) o0).$init(self);
        o0 = api.e7.h.b(o0);
        ((api.androidx.navigation.fragment.NavHostFragment) self).navHostController = o0;
        return;
    }

    /** access$getGraphId$p(Landroidx/navigation/fragment/NavHostFragment;)I */
    public static int access$getGraphId$p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.navigation.fragment.NavHostFragment) arg1).graphId;
        return iA0;
    }

    /** access$setGraphId$p(Landroidx/navigation/fragment/NavHostFragment;I)V */
    public static void access$setGraphId$p(Object arg1, int arg2) throws Throwable {
        ((api.androidx.navigation.fragment.NavHostFragment) arg1).graphId = arg2;
        return;
    }

    /** create(I)Landroidx/navigation/fragment/NavHostFragment; */
    public static Object create(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.navigation.fragment.NavHostFragment.Companion;
        oA0 = ((api.androidx.navigation.fragment.NavHostFragment$Companion) o0).create(arg1);
        return oA0;
    }

    /** create(ILandroid/os/Bundle;)Landroidx/navigation/fragment/NavHostFragment; */
    public static Object create$2(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.navigation.fragment.NavHostFragment.Companion;
        oA0 = ((api.androidx.navigation.fragment.NavHostFragment$Companion) o0).create(arg1, arg2);
        return oA0;
    }

    /** findNavController(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController; */
    public static Object findNavController(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.fragment.NavHostFragment.Companion;
        arg1 = ((api.androidx.navigation.fragment.NavHostFragment$Companion) o0).findNavController(arg1);
        return arg1;
    }

    /** getContainerId()I */
    public static int getContainerId(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).getId();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i1 = -1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = api.androidx.navigation.fragment.R$id.nav_host_fragment_container;
                case 4:
                    return i0;
            }
        }
    }

    /** createFragmentNavigator()Landroidx/navigation/Navigator; */
    public static Object createFragmentNavigator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.androidx.navigation.fragment.FragmentNavigator.$allocate();
        o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        o2 = "requireContext()";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
        o3 = "childFragmentManager";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        i3 = ((api.androidx.navigation.fragment.NavHostFragment) self).getContainerId();
        ((api.androidx.navigation.fragment.FragmentNavigator) o0).$init(o1, o2, i3);
        return o0;
    }

    /** getNavController()Landroidx/navigation/NavController; */
    public static Object getNavController(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.NavHostFragment) self).getNavHostController();
        return o0;
    }

    /** getNavHostController$navigation_fragment_release()Landroidx/navigation/NavHostController; */
    public static Object getNavHostController(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.NavHostFragment) self).navHostController;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavHostController.class);
        return o0;
    }

    /** onAttach(Landroid/content/Context;)V */
    public static void onAttach(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onAttach(context);
                    iA1 = ((api.androidx.navigation.fragment.NavHostFragment) self).defaultNavHost;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    context = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    context = ((api.androidx.fragment.app.FragmentManager) context).beginTransaction();
                    context = ((api.androidx.fragment.app.FragmentTransaction) context).setPrimaryNavigationFragment(self);
                    ((api.androidx.fragment.app.FragmentTransaction) context).commit();
                case 2:
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.navigation.fragment.NavHostFragment) self).getNavHostController();
                    if (savedInstanceState == null) { block = 3; continue; }
                case 1:
                    o0 = "android-support-nav:fragment:defaultHost";
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.os.BaseBundle) savedInstanceState).getBoolean(o0, i1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.navigation.fragment.NavHostFragment) self).defaultNavHost = i0;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o0).setPrimaryNavigationFragment(self);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                case 3:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onCreate(savedInstanceState);
                    return;
            }
        }
    }

    /** onCreateNavController(Landroidx/navigation/NavController;)V */
    public static void onCreateNavController(Object self, Object navController) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.g(navController, o0);
        o0 = ((api.androidx.navigation.NavController) navController).getNavigatorProvider();
        o1 = api.androidx.navigation.fragment.DialogFragmentNavigator.$allocate();
        o2 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        o3 = "requireContext()";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        o3 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
        o4 = "childFragmentManager";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
        ((api.androidx.navigation.fragment.DialogFragmentNavigator) o1).$init(o2, o3);
        ((api.androidx.navigation.NavigatorProvider) o0).addNavigator(o1);
        navController = ((api.androidx.navigation.NavController) navController).getNavigatorProvider();
        o0 = ((api.androidx.navigation.fragment.NavHostFragment) self).createFragmentNavigator();
        ((api.androidx.navigation.NavigatorProvider) navController).addNavigator(o0);
        return;
    }

    /** onCreateNavHostController(Landroidx/navigation/NavHostController;)V */
    public static void onCreateNavHostController(Object self, Object navHostController) throws Throwable {
        Object o0 = null;
        o0 = "navHostController";
        api.kotlin.jvm.internal.Intrinsics.g(navHostController, o0);
        ((api.androidx.navigation.fragment.NavHostFragment) self).onCreateNavController(navHostController);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object container, Object savedInstanceState) throws Throwable {
        int iA1 = 0;
        container = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, container);
        container = api.androidx.fragment.app.FragmentContainerView.$allocate();
        arg1 = ((api.android.view.LayoutInflater) arg1).getContext();
        savedInstanceState = "inflater.context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, savedInstanceState);
        ((api.androidx.fragment.app.FragmentContainerView) container).$init(arg1);
        iA1 = ((api.androidx.navigation.fragment.NavHostFragment) self).getContainerId();
        ((api.android.view.View) container).setId(iA1);
        return container;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.androidx.navigation.fragment.NavHostFragment) self).viewParent;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o2 = api.androidx.navigation.Navigation.findNavController(o0);
                    o3 = ((api.androidx.navigation.fragment.NavHostFragment) self).getNavHostController();
                    if (o2 != o3) { block = 3; continue; }
                case 2:
                    api.androidx.navigation.Navigation.setViewNavController(o0, o1);
                case 3:
                    ((api.androidx.navigation.fragment.NavHostFragment) self).viewParent = o1;
                    return;
            }
        }
    }

    /** onInflate(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V */
    public static void onInflate(Object self, Object arg1, Object attrs, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.Intrinsics.g(attrs, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onInflate(arg1, attrs, savedInstanceState);
                    savedInstanceState = api.androidx.navigation.R$styleable.NavHost;
                    savedInstanceState = ((api.android.content.Context) arg1).obtainStyledAttributes(attrs, savedInstanceState);
                    o0 = "context.obtainStyledAttr\u2026yleable.NavHost\n        )";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    i0 = api.androidx.navigation.R$styleable.NavHost_navGraph;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.content.res.TypedArray) savedInstanceState).getResourceId(i0, i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.fragment.NavHostFragment) self).graphId = i0;
                case 2:
                    o0 = api.e7.Unit.a;
                    ((api.android.content.res.TypedArray) savedInstanceState).recycle();
                    savedInstanceState = api.androidx.navigation.fragment.R$styleable.NavHostFragment;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(attrs, savedInstanceState);
                    attrs = "context.obtainStyledAttr\u2026tyleable.NavHostFragment)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, attrs);
                    iA2 = api.androidx.navigation.fragment.R$styleable.NavHostFragment_defaultNavHost;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i1);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 1;
                    ((api.androidx.navigation.fragment.NavHostFragment) self).defaultNavHost = iA2;
                case 4:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.Intrinsics.g(outState, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(outState);
                    i0 = ((api.androidx.navigation.fragment.NavHostFragment) self).defaultNavHost;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "android-support-nav:fragment:defaultHost";
                    i1 = 1;
                    ((api.android.os.BaseBundle) outState).putBoolean(o0, i1);
                case 2:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, savedInstanceState);
                    iA2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (iA2 == 0) { block = 5; continue; }
                case 1:
                    savedInstanceState = ((api.androidx.navigation.fragment.NavHostFragment) self).getNavHostController();
                    api.androidx.navigation.Navigation.setViewNavController(arg1, savedInstanceState);
                    savedInstanceState = ((api.android.view.View) arg1).getParent();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    savedInstanceState = "null cannot be cast to non-null type android.view.View";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, savedInstanceState);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    ((api.androidx.navigation.fragment.NavHostFragment) self).viewParent = arg1;
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    iA1 = ((api.android.view.View) arg1).getId();
                    iA2 = ((api.androidx.fragment.app.Fragment) self).getId();
                    if (iA1 != iA2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.navigation.fragment.NavHostFragment) self).viewParent;
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    savedInstanceState = ((api.androidx.navigation.fragment.NavHostFragment) self).getNavHostController();
                    api.androidx.navigation.Navigation.setViewNavController(arg1, savedInstanceState);
                case 4:
                    return;
                case 5:
                    savedInstanceState = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) savedInstanceState).$init();
                    o0 = "created host view ";
                    ((api.java.lang.StringBuilder) savedInstanceState).append(o0);
                    ((api.java.lang.StringBuilder) savedInstanceState).append$2(arg1);
                    arg1 = " is not a ViewGroup";
                    ((api.java.lang.StringBuilder) savedInstanceState).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) savedInstanceState).$toString();
                    savedInstanceState = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) savedInstanceState).$init(arg1);
                    throw (Throwable) savedInstanceState;
            }
        }
    }
}
