package lowered.Z4;

/** BottomNavigationFragmentActivity.kt (Z4.d) */
public final class BottomNavigationFragmentActivity {
    /** Ljava/util/Set; */
    public Object destinationsWithoutBottomNav;
    /** Ljava/util/Set; */
    public Object destinationsWithCustomWindowInsets;
    /** Lcom/google/android/material/bottomnavigation/BottomNavigationView; */
    public Object bottomNavigationView;
    /** Landroid/view/View; */
    public Object bottomSelectionIndicatorView;
    /** Landroid/view/View; */
    public Object bottomDivLine;
    /** Lu4/b; */
    public Object bottomSelectionListener;
    /** Le7/g; */
    public Object G;
    /** LT4/d$a; */
    public Object edgeToEdgeParams;
    public int layoutId;
    public int bottomNavigationViewId;
    public int bottomSelectionIndicatorId;
    /** Ljava/lang/Integer; */
    public Object bottomDivLineId;
    public int initialMenu;

    /** <init>(IIIIILjava/lang/Integer;ILjava/util/Set;Ljava/util/Set;)V */
    public static void initialize(Object self, int navGraphId, int navHostId, int layoutId, int bottomNavigationViewId, int bottomSelectionIndicatorId, Object bottomDivLineId, int initialMenu, Object hideBottomNavFor, Object destinationsWithCustomWindowInsets) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        o0 = "hideBottomNavFor";
        o9 = hideBottomNavFor;
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "destinationsWithCustomWindowInsets";
        o10 = destinationsWithCustomWindowInsets;
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o2 = api.Z4.BottomNavigationFragmentActivity$a.$allocate();
        i0 = navGraphId;
        ((api.Z4.BottomNavigationFragmentActivity$a) o2).$init(navGraphId);
        o1 = self;
        i3 = navHostId;
        i4 = layoutId;
        i5 = bottomNavigationViewId;
        i6 = bottomSelectionIndicatorId;
        o7 = bottomDivLineId;
        i8 = initialMenu;
        ((api.Z4.BottomNavigationFragmentActivity) o1).$init(o2, i3, i4, i5, i6, o7, i8, o9, o10);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;IIIILjava/lang/Integer;ILjava/util/Set;Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object navGraphIdLambda, int navHostId, int layoutId, int bottomNavigationViewId, int bottomSelectionIndicatorId, Object bottomDivLineId, int initialMenu, Object destinationsWithoutBottomNav, Object destinationsWithCustomWindowInsets) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA6 = 0, iA8 = 0;
        o0 = self;
        o1 = destinationsWithoutBottomNav;
        o2 = destinationsWithCustomWindowInsets;
        o3 = "navGraphIdLambda";
        o4 = navGraphIdLambda;
        api.kotlin.jvm.internal.Intrinsics.g(navGraphIdLambda, o3);
        o3 = "destinationsWithoutBottomNav";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o3);
        o3 = "destinationsWithCustomWindowInsets";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o3);
        ((api.Z4.NavigationFragmentActivity) self).$init(navGraphIdLambda, navHostId);
        i3 = layoutId;
        ((api.Z4.BottomNavigationFragmentActivity) o0).layoutId = i3;
        i3 = bottomNavigationViewId;
        ((api.Z4.BottomNavigationFragmentActivity) o0).bottomNavigationViewId = i3;
        i3 = bottomSelectionIndicatorId;
        ((api.Z4.BottomNavigationFragmentActivity) o0).bottomSelectionIndicatorId = i3;
        o3 = bottomDivLineId;
        ((api.Z4.BottomNavigationFragmentActivity) o0).bottomDivLineId = o3;
        i3 = initialMenu;
        ((api.Z4.BottomNavigationFragmentActivity) o0).initialMenu = i3;
        ((api.Z4.BottomNavigationFragmentActivity) o0).destinationsWithoutBottomNav = o1;
        ((api.Z4.BottomNavigationFragmentActivity) o0).destinationsWithCustomWindowInsets = o2;
        o1 = api.v3.ActivityExtensions.$allocate();
        i2 = 0;
        o2 = null;
        ((api.v3.ActivityExtensions) o1).$init(o2);
        o3 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o4 = api.u4.BottomNavigationViewModel.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
        o5 = api.v3.ActivityViewModelLazy$a.$allocate();
        ((api.v3.ActivityViewModelLazy$a) o5).$init(self);
        o6 = api.v3.ActivityViewModelLazy$b.$allocate();
        ((api.v3.ActivityViewModelLazy$b) o6).$init(o2, self);
        ((api.androidx.lifecycle.ViewModelLazy) o3).$init(o4, o5, o1, o6);
        ((api.Z4.BottomNavigationFragmentActivity) o0).G = o3;
        o1 = api.T4.SymbioticActivity$a.$allocate();
        i2 = 61;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        navGraphIdLambda = o1;
        navHostId = i4;
        layoutId = i5;
        bottomNavigationViewId = i6;
        bottomSelectionIndicatorId = i7;
        iA6 = i8;
        initialMenu = i9;
        iA8 = i2;
        destinationsWithCustomWindowInsets = o3;
        ((api.T4.SymbioticActivity$a) navGraphIdLambda).$init(navHostId, layoutId, bottomNavigationViewId, bottomSelectionIndicatorId, iA6, initialMenu, iA8, destinationsWithCustomWindowInsets);
        ((api.Z4.BottomNavigationFragmentActivity) o0).edgeToEdgeParams = o1;
        return;
    }

    /** R(LZ4/d;Landroid/view/View;IIIIIIII)V */
    public static void R(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        api.Z4.BottomNavigationFragmentActivity.V(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** S(LZ4/d;Landroid/view/MenuItem;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        api.Z4.BottomNavigationFragmentActivity.U(arg1, arg2);
        return;
    }

    /** T(LZ4/d;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void T(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.Z4.BottomNavigationFragmentActivity.W(arg1, arg2, arg3, arg4);
        return;
    }

    /** U(LZ4/d;Landroid/view/MenuItem;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "item";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.Z4.NavigationFragmentActivity) arg1).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.android.view.MenuItem) arg2).getItemId();
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = ((api.Z4.NavigationFragmentActivity) arg1).getNavController();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    api.androidx.navigation.ui.NavigationUI.onNavDestinationSelected(arg2, arg1, i0);
                case 6:
                    return;
            }
        }
    }

    /** V(LZ4/d;Landroid/view/View;IIIIIIII)V */
    public static void V(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg5 = arg5 - arg3;
                    arg9 = arg9 - arg7;
                    if (arg5 == arg9) { block = 3; continue; }
                case 1:
                    arg2 = ((api.Z4.BottomNavigationFragmentActivity) arg1).bottomSelectionListener;
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.Z4.NavigationFragmentActivity) arg1).getNavController();
                    ((api.u4.BottomSelectionIndicatorListener) arg2).e(arg1);
                case 3:
                    return;
            }
        }
    }

    /** W(LZ4/d;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void W(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg2 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    arg2 = ((api.Z4.BottomNavigationFragmentActivity) arg1).destinationsWithoutBottomNav;
                    iA3 = ((api.androidx.navigation.NavDestination) arg3).getId();
                    arg4 = api.java.lang.Integer.valueOf(iA3);
                    iA1 = ((api.java.util.Set) arg2).contains(arg4);
                    arg4 = ((api.Z4.BottomNavigationFragmentActivity) arg1).getBottomNavigationView();
                    i0 = iA1 ^ 1;
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.android.view.View) arg4).setVisibility(i0);
                    arg4 = ((api.Z4.BottomNavigationFragmentActivity) arg1).getBottomSelectionIndicatorView();
                    i0 = iA1 ^ 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    ((api.android.view.View) arg4).setVisibility(i0);
                    arg4 = ((api.Z4.BottomNavigationFragmentActivity) arg1).bottomDivLine;
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    ((api.android.view.View) arg4).setVisibility(i1);
                case 11:
                    arg2 = ((api.Z4.BottomNavigationFragmentActivity) arg1).destinationsWithCustomWindowInsets;
                    iA2 = ((api.androidx.navigation.NavDestination) arg3).getId();
                    arg3 = api.java.lang.Integer.valueOf(iA2);
                    iA1 = ((api.java.util.Set) arg2).contains(arg3);
                    ((api.T4.SymbioticActivity) arg1).setUseCustomWindowInsets(iA1);
                    return;
            }
        }
    }

    /** X(LZ4/d;)Lu4/a; */
    public static Object X(Object arg1) throws Throwable {
        arg1 = ((api.Z4.BottomNavigationFragmentActivity) arg1).getVm();
        return arg1;
    }

    /** C()LT4/d$a; */
    public static Object getEdgeToEdgeParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.BottomNavigationFragmentActivity) self).edgeToEdgeParams;
        return o0;
    }

    /** Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView; */
    public static Object getBottomNavigationView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).bottomNavigationView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "bottomNavigationView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** Z()Landroid/view/View; */
    public static Object getBottomSelectionIndicatorView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).bottomSelectionIndicatorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "bottomSelectionIndicatorView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** a0()Lu4/b; */
    public static Object getBottomSelectionListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.BottomNavigationFragmentActivity) self).bottomSelectionListener;
        return o0;
    }

    /** b0()Lu4/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.BottomNavigationFragmentActivity) self).G;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.u4.BottomNavigationViewModel.class);
        return o0;
    }

    /** c0(I)V */
    public static void c0(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getVm();
                    ((api.u4.BottomNavigationViewModel) o0).c(id);
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    i0 = ((api.com.google.android.material.navigation.NavigationBarView) o0).getSelectedItemId();
                    o1 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.navigation.NavController) o1).getCurrentDestination();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    o2 = ((api.com.google.android.material.navigation.NavigationBarView) o2).getMenu();
                    ((api.android.view.Menu) o2).clear();
                    o2 = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    ((api.com.google.android.material.navigation.NavigationBarView) o2).inflateMenu(id);
                    oA1 = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    o2 = api.Z4.BottomNavigationFragmentActivity$c.$allocate();
                    ((api.Z4.BottomNavigationFragmentActivity$c) o2).$init(self, i0, o1);
                    api.W4.ListenerExtensions.b(oA1, o2);
                    return;
            }
        }
    }

    /** d0(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V */
    public static void setBottomNavigationView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.Z4.BottomNavigationFragmentActivity) self).bottomNavigationView = arg1;
        return;
    }

    /** e0(Landroid/view/View;)V */
    public static void setBottomSelectionIndicatorView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.Z4.BottomNavigationFragmentActivity) self).bottomSelectionIndicatorView = arg1;
        return;
    }

    /** f0(Lu4/b;)V */
    public static void setBottomSelectionListener(Object self, Object arg1) throws Throwable {
        ((api.Z4.BottomNavigationFragmentActivity) self).bottomSelectionListener = arg1;
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    iA1 = ((api.Z4.BottomNavigationFragmentActivity) self).layoutId;
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                    iA1 = ((api.Z4.BottomNavigationFragmentActivity) self).bottomNavigationViewId;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.google.android.material.bottomnavigation.BottomNavigationView.class);
                    ((api.Z4.BottomNavigationFragmentActivity) self).setBottomNavigationView(savedInstanceState);
                    savedInstanceState = ((api.Z4.BottomNavigationFragmentActivity) self).bottomDivLineId;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Number) savedInstanceState).intValue();
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    savedInstanceState = null;
                case 3:
                    ((api.Z4.BottomNavigationFragmentActivity) self).bottomDivLine = savedInstanceState;
                    savedInstanceState = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (savedInstanceState == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    i2 = 0;
                    o2 = null;
                    api.androidx.navigation.ui.NavigationUI.setupWithNavController(o1, savedInstanceState, i2);
                case 5:
                    savedInstanceState = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    o1 = api.Z4.a.$allocate();
                    ((api.Z4.a) o1).$init(self);
                    ((api.com.google.android.material.navigation.NavigationBarView) savedInstanceState).setOnItemReselectedListener(o1);
                    savedInstanceState = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    i1 = ((api.Z4.BottomNavigationFragmentActivity) self).bottomSelectionIndicatorId;
                    savedInstanceState = ((api.android.view.View) savedInstanceState).findViewById(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    ((api.Z4.BottomNavigationFragmentActivity) self).setBottomSelectionIndicatorView(savedInstanceState);
                    savedInstanceState = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    o0 = api.Z4.b.$allocate();
                    ((api.Z4.b) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).addOnLayoutChangeListener(o0);
                    savedInstanceState = ((api.Z4.BottomNavigationFragmentActivity) self).destinationsWithoutBottomNav;
                    iA1 = ((api.java.util.Collection) savedInstanceState).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    savedInstanceState = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (savedInstanceState == null) { block = 8; continue; }
                case 7:
                    o0 = api.Z4.c.$allocate();
                    ((api.Z4.c) o0).$init(self);
                    ((api.androidx.navigation.NavController) savedInstanceState).addOnDestinationChangedListener(o0);
                case 8:
                    return;
            }
        }
    }

    /** u(Landroid/os/Bundle;)V */
    public static void u(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "savedInstanceState";
                    api.kotlin.jvm.internal.Intrinsics.g(savedInstanceState, o0);
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getVm();
                    i0 = ((api.u4.BottomNavigationViewModel) o0).a();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getVm();
                    i1 = ((api.Z4.BottomNavigationFragmentActivity) self).initialMenu;
                    ((api.u4.BottomNavigationViewModel) o0).c(i1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getVm();
                    i0 = ((api.u4.BottomNavigationViewModel) o0).a();
                    i1 = ((api.Z4.BottomNavigationFragmentActivity) self).initialMenu;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getVm();
                    i0 = ((api.u4.BottomNavigationViewModel) o0).a();
                    ((api.Z4.BottomNavigationFragmentActivity) self).c0(i0);
                case 4:
                    ((api.Z4.NavigationFragmentActivity) self).$parent$u(savedInstanceState);
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.Z4.NavigationFragmentActivity) self).$parent$v();
        o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
        o1 = api.Z4.BottomNavigationFragmentActivity$b.$allocate();
        ((api.Z4.BottomNavigationFragmentActivity$b) o1).$init(self);
        api.W4.ListenerExtensions.b(o0, o1);
        return;
    }
}
