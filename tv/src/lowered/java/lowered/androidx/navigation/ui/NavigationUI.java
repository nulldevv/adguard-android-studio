package lowered.androidx.navigation.ui;

/** NavigationUI.kt (androidx.navigation.ui.NavigationUI) */
public final class NavigationUI {
    /** Landroidx/navigation/ui/NavigationUI; */
    public static Object INSTANCE;
    public static final String TAG = "NavigationUI";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.ui.NavigationUI.$allocate();
        ((api.androidx.navigation.ui.NavigationUI) o0).$init();
        api.androidx.navigation.ui.NavigationUI.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/navigation/NavController;Lcom/google/android/material/navigation/NavigationView;Landroid/view/MenuItem;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.navigation.ui.NavigationUI.setupWithNavController$lambda$3(arg1, arg2, arg3);
        return iA0;
    }

    /** b(Landroidx/navigation/NavController;ZLandroid/view/MenuItem;)Z */
    public static int b(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.navigation.ui.NavigationUI.setupWithNavController$lambda$8(arg1, arg2, arg3);
        return iA0;
    }

    /** c(Landroidx/navigation/NavController;ZLcom/google/android/material/navigation/NavigationView;Landroid/view/MenuItem;)Z */
    public static int c(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.navigation.ui.NavigationUI.setupWithNavController$lambda$5(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** d(Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.navigation.ui.NavigationUI.setupWithNavController$lambda$1(arg1, arg2, arg3);
        return;
    }

    /** e(Landroidx/navigation/NavController;Landroid/view/MenuItem;)Z */
    public static int e(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.navigation.ui.NavigationUI.setupWithNavController$lambda$6(arg1, arg2);
        return iA0;
    }

    /** f(Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;Landroid/view/View;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.navigation.ui.NavigationUI.setupWithNavController$lambda$2(arg1, arg2, arg3);
        return;
    }

    /** findBottomSheetBehavior(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public static Object findBottomSheetBehavior(Object view) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = ((api.android.view.View) view).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    view = ((api.android.view.View) view).getParent();
                    i0 = (view instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    view = bridge.Runtime.cast(view, api.android.view.View.class);
                    o2 = api.androidx.navigation.ui.NavigationUI.findBottomSheetBehavior(view);
                case 3:
                    return o2;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    view = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).getBehavior();
                    i0 = (view instanceof api.com.google.android.material.bottomsheet.BottomSheetBehavior ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = view;
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.bottomsheet.BottomSheetBehavior.class);
                case 7:
                    return o2;
            }
        }
    }

    /** matchDestination$navigation_ui_release(Landroidx/navigation/NavDestination;I)Z */
    public static int matchDestination(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    arg1 = ((api.androidx.navigation.NavDestination$Companion) o0).getHierarchy(arg1);
                    arg1 = ((api.U7.Sequence) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    if (i0 != arg2) { block = 1; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** navigateUp(Landroidx/navigation/NavController;Landroidx/customview/widget/Openable;)Z */
    public static int navigateUp(Object navController, Object openableLayout) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = api.androidx.navigation.ui.AppBarConfiguration$Builder.$allocate();
        o1 = ((api.androidx.navigation.NavController) navController).getGraph();
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).$init(o1);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).setOpenableLayout(openableLayout);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) openableLayout).build();
        iA0 = api.androidx.navigation.ui.NavigationUI.navigateUp(navController, openableLayout);
        return iA0;
    }

    /** navigateUp(Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;)Z */
    public static int navigateUp2(Object navController, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navController";
                    api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
                    o0 = ((api.androidx.navigation.ui.AppBarConfiguration) configuration).getOpenableLayout();
                    o1 = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                    i2 = 1;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.navigation.ui.AppBarConfiguration) configuration).isTopLevelDestination(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.customview.widget.Openable) o0).open();
                    return i2;
                case 4:
                    iA0 = ((api.androidx.navigation.NavController) navController).navigateUp();
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    navController = ((api.androidx.navigation.ui.AppBarConfiguration) configuration).getFallbackOnNavigateUpListener();
                    if (navController == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) navController).onNavigateUp();
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    return i2;
            }
        }
    }

    /** onNavDestinationSelected(Landroid/view/MenuItem;Landroidx/navigation/NavController;)Z */
    public static int onNavDestinationSelected(Object item, Object navController) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "item";
                    api.kotlin.jvm.internal.Intrinsics.f(item, o0);
                    o0 = "navController";
                    api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
                    o0 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) o0).$init();
                    i1 = 1;
                    o0 = ((api.androidx.navigation.NavOptions$Builder) o0).setLaunchSingleTop(i1);
                    o0 = ((api.androidx.navigation.NavOptions$Builder) o0).setRestoreState(i1);
                    o2 = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o2 = ((api.androidx.navigation.NavDestination) o2).getParent();
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    i3 = ((api.android.view.MenuItem) item).getItemId();
                    o2 = ((api.androidx.navigation.NavGraph) o2).findNode(i3);
                    i2 = (o2 instanceof api.androidx.navigation.ActivityNavigator$Destination ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = api.androidx.navigation.ui.R$anim.nav_default_enter_anim;
                    o2 = ((api.androidx.navigation.NavOptions$Builder) o0).setEnterAnim(i2);
                    i3 = api.androidx.navigation.ui.R$anim.nav_default_exit_anim;
                    o2 = ((api.androidx.navigation.NavOptions$Builder) o2).setExitAnim(i3);
                    i3 = api.androidx.navigation.ui.R$anim.nav_default_pop_enter_anim;
                    o2 = ((api.androidx.navigation.NavOptions$Builder) o2).setPopEnterAnim(i3);
                    i3 = api.androidx.navigation.ui.R$anim.nav_default_pop_exit_anim;
                    ((api.androidx.navigation.NavOptions$Builder) o2).setPopExitAnim(i3);
                    block = 3; continue;
                case 2:
                    i2 = api.androidx.navigation.ui.R$animator.nav_default_enter_anim;
                    o2 = ((api.androidx.navigation.NavOptions$Builder) o0).setEnterAnim(i2);
                    i3 = api.androidx.navigation.ui.R$animator.nav_default_exit_anim;
                    o2 = ((api.androidx.navigation.NavOptions$Builder) o2).setExitAnim(i3);
                    i3 = api.androidx.navigation.ui.R$animator.nav_default_pop_enter_anim;
                    o2 = ((api.androidx.navigation.NavOptions$Builder) o2).setPopEnterAnim(i3);
                    i3 = api.androidx.navigation.ui.R$animator.nav_default_pop_exit_anim;
                    ((api.androidx.navigation.NavOptions$Builder) o2).setPopExitAnim(i3);
                case 3:
                    i2 = ((api.android.view.MenuItem) item).getOrder();
                    i3 = 0x30000;
                    i2 = i2 & i3;
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    o2 = api.androidx.navigation.NavGraph.Companion;
                    o4 = ((api.androidx.navigation.NavController) navController).getGraph();
                    o2 = ((api.androidx.navigation.NavGraph$Companion) o2).findStartDestination(o4);
                    i2 = ((api.androidx.navigation.NavDestination) o2).getId();
                    ((api.androidx.navigation.NavOptions$Builder) o0).setPopUpTo(i2, i3, i1);
                case 5:
                    o0 = ((api.androidx.navigation.NavOptions$Builder) o0).build();
                case 6:
                    try {
                        i2 = ((api.android.view.MenuItem) item).getItemId();
                        i4 = 0;
                        o4 = null;
                        ((api.androidx.navigation.NavController) navController).navigate(i2, o4, o0);
                        o0 = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                        if (o0 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.android.view.MenuItem) item).getItemId();
                        iA0 = api.androidx.navigation.ui.NavigationUI.matchDestination(o0, i2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    if (iA0 != i1) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i1 = i3;
                    block = 12; continue;
                case 11:
                    o0 = caughtError;
                    block = 13; continue;
                case 12:
                    i3 = i1;
                    block = 14; continue;
                case 13:
                    o1 = api.androidx.navigation.NavDestination.Companion;
                    o2 = ((api.androidx.navigation.NavController) navController).getContext();
                    iA0 = ((api.android.view.MenuItem) item).getItemId();
                    item = ((api.androidx.navigation.NavDestination$Companion) o1).getDisplayName(o2, iA0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Ignoring onNavDestinationSelected for MenuItem ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(item);
                    item = " as it cannot be found from the current destination ";
                    ((api.java.lang.StringBuilder) o1).append(item);
                    item = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                    ((api.java.lang.StringBuilder) o1).append$2(item);
                    item = ((api.java.lang.StringBuilder) o1).$toString();
                    navController = "NavigationUI";
                    api.android.util.Log.i(navController, item, o0);
                case 14:
                    return i3;
            }
        }
    }

    /** onNavDestinationSelected(Landroid/view/MenuItem;Landroidx/navigation/NavController;Z)Z */
    public static int onNavDestinationSelected2(Object item, Object navController, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "item";
                    api.kotlin.jvm.internal.Intrinsics.f(item, o0);
                    o0 = "navController";
                    api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
                    i0 = 1;
                    arg3 = arg3 ^ i0;
                    if (arg3 == 0) { block = 16; continue; }
                case 1:
                    oA2 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) oA2).$init();
                    oA2 = ((api.androidx.navigation.NavOptions$Builder) oA2).setLaunchSingleTop(i0);
                    o1 = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = ((api.androidx.navigation.NavDestination) o1).getParent();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    i2 = ((api.android.view.MenuItem) item).getItemId();
                    o1 = ((api.androidx.navigation.NavGraph) o1).findNode(i2);
                    i1 = (o1 instanceof api.androidx.navigation.ActivityNavigator$Destination ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = api.androidx.navigation.ui.R$anim.nav_default_enter_anim;
                    o1 = ((api.androidx.navigation.NavOptions$Builder) oA2).setEnterAnim(i1);
                    i2 = api.androidx.navigation.ui.R$anim.nav_default_exit_anim;
                    o1 = ((api.androidx.navigation.NavOptions$Builder) o1).setExitAnim(i2);
                    i2 = api.androidx.navigation.ui.R$anim.nav_default_pop_enter_anim;
                    o1 = ((api.androidx.navigation.NavOptions$Builder) o1).setPopEnterAnim(i2);
                    i2 = api.androidx.navigation.ui.R$anim.nav_default_pop_exit_anim;
                    ((api.androidx.navigation.NavOptions$Builder) o1).setPopExitAnim(i2);
                    block = 4; continue;
                case 3:
                    i1 = api.androidx.navigation.ui.R$animator.nav_default_enter_anim;
                    o1 = ((api.androidx.navigation.NavOptions$Builder) oA2).setEnterAnim(i1);
                    i2 = api.androidx.navigation.ui.R$animator.nav_default_exit_anim;
                    o1 = ((api.androidx.navigation.NavOptions$Builder) o1).setExitAnim(i2);
                    i2 = api.androidx.navigation.ui.R$animator.nav_default_pop_enter_anim;
                    o1 = ((api.androidx.navigation.NavOptions$Builder) o1).setPopEnterAnim(i2);
                    i2 = api.androidx.navigation.ui.R$animator.nav_default_pop_exit_anim;
                    ((api.androidx.navigation.NavOptions$Builder) o1).setPopExitAnim(i2);
                case 4:
                    i1 = ((api.android.view.MenuItem) item).getOrder();
                    i2 = 0x30000;
                    i1 = i1 & i2;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = api.androidx.navigation.NavGraph.Companion;
                    o2 = ((api.androidx.navigation.NavController) navController).getGraph();
                    o1 = ((api.androidx.navigation.NavGraph$Companion) o1).findStartDestination(o2);
                    i2 = ((api.androidx.navigation.NavDestination) o1).getId();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = oA2;
                    api.androidx.navigation.NavOptions$Builder.setPopUpTo$default(o1, i2, i3, i4, i5, o6);
                case 6:
                    oA2 = ((api.androidx.navigation.NavOptions$Builder) oA2).build();
                    i1 = 0;
                    o1 = null;
                case 7:
                    try {
                        i2 = ((api.android.view.MenuItem) item).getItemId();
                        i3 = 0;
                        o3 = null;
                        ((api.androidx.navigation.NavController) navController).navigate(i2, o3, oA2);
                        oA2 = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                        if (oA2 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        i2 = ((api.android.view.MenuItem) item).getItemId();
                        iA0 = api.androidx.navigation.ui.NavigationUI.matchDestination(oA2, i2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    if (iA0 != i0) { block = 11; continue; }
                case 10:
                    block = 13; continue;
                case 11:
                    i0 = i1;
                    block = 13; continue;
                case 12:
                    oA2 = caughtError;
                    block = 14; continue;
                case 13:
                    i1 = i0;
                    block = 15; continue;
                case 14:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o2 = ((api.androidx.navigation.NavController) navController).getContext();
                    iA0 = ((api.android.view.MenuItem) item).getItemId();
                    item = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(o2, iA0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Ignoring onNavDestinationSelected for MenuItem ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(item);
                    item = " as it cannot be found from the current destination ";
                    ((api.java.lang.StringBuilder) o0).append(item);
                    item = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                    ((api.java.lang.StringBuilder) o0).append$2(item);
                    item = ((api.java.lang.StringBuilder) o0).$toString();
                    navController = "NavigationUI";
                    api.android.util.Log.i(navController, item, oA2);
                case 15:
                    return i1;
                case 16:
                    item = api.java.lang.IllegalStateException.$allocate();
                    navController = "Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default";
                    navController = ((api.java.lang.Object) navController).$toString();
                    ((api.java.lang.IllegalStateException) item).$init(navController);
                    throw (Throwable) item;
            }
        }
    }

    /** setupActionBarWithNavController(Landroidx/appcompat/app/AppCompatActivity;Landroidx/navigation/NavController;)V */
    public static void setupActionBarWithNavController(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 0;
        o0 = null;
        i1 = 4;
        api.androidx.navigation.ui.NavigationUI.setupActionBarWithNavController$default(arg1, arg2, o0, i1, o0);
        return;
    }

    /** setupActionBarWithNavController(Landroidx/appcompat/app/AppCompatActivity;Landroidx/navigation/NavController;Landroidx/customview/widget/Openable;)V */
    public static void setupActionBarWithNavController2(Object activity, Object navController, Object openableLayout) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = api.androidx.navigation.ui.AppBarConfiguration$Builder.$allocate();
        o1 = ((api.androidx.navigation.NavController) navController).getGraph();
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).$init(o1);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).setOpenableLayout(openableLayout);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) openableLayout).build();
        api.androidx.navigation.ui.NavigationUI.setupActionBarWithNavController(activity, navController, openableLayout);
        return;
    }

    /** setupActionBarWithNavController(Landroidx/appcompat/app/AppCompatActivity;Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void setupActionBarWithNavController3(Object activity, Object navController, Object configuration) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
        o0 = api.androidx.navigation.ui.ActionBarOnDestinationChangedListener.$allocate();
        ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) o0).$init(activity, configuration);
        ((api.androidx.navigation.NavController) navController).addOnDestinationChangedListener(o0);
        return;
    }

    /** setupActionBarWithNavController$default(Landroidx/appcompat/app/AppCompatActivity;Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;ILjava/lang/Object;)V */
    public static void setupActionBarWithNavController$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.navigation.ui.AppBarConfiguration$Builder.$allocate();
                    oA3 = ((api.androidx.navigation.NavController) arg2).getGraph();
                    ((api.androidx.navigation.ui.AppBarConfiguration$Builder) arg3).$init(oA3);
                    arg3 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) arg3).build();
                case 2:
                    api.androidx.navigation.ui.NavigationUI.setupActionBarWithNavController(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** setupWithNavController(Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;)V */
    public static void setupWithNavController(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 0;
        o0 = null;
        i1 = 4;
        api.androidx.navigation.ui.NavigationUI.setupWithNavController$default(arg1, arg2, o0, i1, o0);
        return;
    }

    /** setupWithNavController(Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;Landroidx/customview/widget/Openable;)V */
    public static void setupWithNavController2(Object toolbar, Object navController, Object openableLayout) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.f(toolbar, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = api.androidx.navigation.ui.AppBarConfiguration$Builder.$allocate();
        o1 = ((api.androidx.navigation.NavController) navController).getGraph();
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).$init(o1);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).setOpenableLayout(openableLayout);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) openableLayout).build();
        api.androidx.navigation.ui.NavigationUI.setupWithNavController(toolbar, navController, openableLayout);
        return;
    }

    /** setupWithNavController(Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void setupWithNavController3(Object toolbar, Object navController, Object configuration) throws Throwable {
        Object o0 = null;
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.f(toolbar, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
        o0 = api.androidx.navigation.ui.ToolbarOnDestinationChangedListener.$allocate();
        ((api.androidx.navigation.ui.ToolbarOnDestinationChangedListener) o0).$init(toolbar, configuration);
        ((api.androidx.navigation.NavController) navController).addOnDestinationChangedListener(o0);
        o0 = api.androidx.navigation.ui.b.$allocate();
        ((api.androidx.navigation.ui.b) o0).$init(navController, configuration);
        ((api.androidx.appcompat.widget.Toolbar) toolbar).setNavigationOnClickListener(o0);
        return;
    }

    /** setupWithNavController(Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;)V */
    public static void setupWithNavController$4(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "collapsingToolbarLayout";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        api.androidx.navigation.ui.NavigationUI.setupWithNavController$default(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** setupWithNavController(Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;Landroidx/customview/widget/Openable;)V */
    public static void setupWithNavController4(Object collapsingToolbarLayout, Object toolbar, Object navController, Object openableLayout) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "collapsingToolbarLayout";
        api.kotlin.jvm.internal.Intrinsics.f(collapsingToolbarLayout, o0);
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.f(toolbar, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = api.androidx.navigation.ui.AppBarConfiguration$Builder.$allocate();
        o1 = ((api.androidx.navigation.NavController) navController).getGraph();
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).$init(o1);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) o0).setOpenableLayout(openableLayout);
        openableLayout = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) openableLayout).build();
        api.androidx.navigation.ui.NavigationUI.setupWithNavController(collapsingToolbarLayout, toolbar, navController, openableLayout);
        return;
    }

    /** setupWithNavController(Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void setupWithNavController5(Object collapsingToolbarLayout, Object toolbar, Object navController, Object configuration) throws Throwable {
        Object o0 = null;
        o0 = "collapsingToolbarLayout";
        api.kotlin.jvm.internal.Intrinsics.f(collapsingToolbarLayout, o0);
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.f(toolbar, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
        o0 = api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener.$allocate();
        ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) o0).$init(collapsingToolbarLayout, toolbar, configuration);
        ((api.androidx.navigation.NavController) navController).addOnDestinationChangedListener(o0);
        collapsingToolbarLayout = api.androidx.navigation.ui.d.$allocate();
        ((api.androidx.navigation.ui.d) collapsingToolbarLayout).$init(navController, configuration);
        ((api.androidx.appcompat.widget.Toolbar) toolbar).setNavigationOnClickListener(collapsingToolbarLayout);
        return;
    }

    /** setupWithNavController(Lcom/google/android/material/navigation/NavigationBarView;Landroidx/navigation/NavController;)V */
    public static void setupWithNavController6(Object navigationBarView, Object navController) throws Throwable {
        Object o0 = null;
        o0 = "navigationBarView";
        api.kotlin.jvm.internal.Intrinsics.f(navigationBarView, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = api.androidx.navigation.ui.e.$allocate();
        ((api.androidx.navigation.ui.e) o0).$init(navController);
        ((api.com.google.android.material.navigation.NavigationBarView) navigationBarView).setOnItemSelectedListener(o0);
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(navigationBarView);
        navigationBarView = api.androidx.navigation.ui.NavigationUI$setupWithNavController$9.$allocate();
        ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$9) navigationBarView).$init(o0, navController);
        ((api.androidx.navigation.NavController) navController).addOnDestinationChangedListener(navigationBarView);
        return;
    }

    /** setupWithNavController(Lcom/google/android/material/navigation/NavigationBarView;Landroidx/navigation/NavController;Z)V */
    public static void setupWithNavController7(Object navigationBarView, Object navController, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navigationBarView";
                    api.kotlin.jvm.internal.Intrinsics.f(navigationBarView, o0);
                    o0 = "navController";
                    api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
                    i0 = arg3 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.navigation.ui.a.$allocate();
                    ((api.androidx.navigation.ui.a) o0).$init(navController, arg3);
                    ((api.com.google.android.material.navigation.NavigationBarView) navigationBarView).setOnItemSelectedListener(o0);
                    oA2 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) oA2).$init(navigationBarView);
                    navigationBarView = api.androidx.navigation.ui.NavigationUI$setupWithNavController$12.$allocate();
                    ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$12) navigationBarView).$init(oA2, navController);
                    ((api.androidx.navigation.NavController) navController).addOnDestinationChangedListener(navigationBarView);
                    return;
                case 2:
                    navigationBarView = api.java.lang.IllegalStateException.$allocate();
                    navController = "Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default";
                    navController = ((api.java.lang.Object) navController).$toString();
                    ((api.java.lang.IllegalStateException) navigationBarView).$init(navController);
                    throw (Throwable) navigationBarView;
            }
        }
    }

    /** setupWithNavController(Lcom/google/android/material/navigation/NavigationView;Landroidx/navigation/NavController;)V */
    public static void setupWithNavController8(Object navigationView, Object navController) throws Throwable {
        Object o0 = null;
        o0 = "navigationView";
        api.kotlin.jvm.internal.Intrinsics.f(navigationView, o0);
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = api.androidx.navigation.ui.f.$allocate();
        ((api.androidx.navigation.ui.f) o0).$init(navController, navigationView);
        ((api.com.google.android.material.navigation.NavigationView) navigationView).setNavigationItemSelectedListener(o0);
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(navigationView);
        navigationView = api.androidx.navigation.ui.NavigationUI$setupWithNavController$4.$allocate();
        ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$4) navigationView).$init(o0, navController);
        ((api.androidx.navigation.NavController) navController).addOnDestinationChangedListener(navigationView);
        return;
    }

    /** setupWithNavController(Lcom/google/android/material/navigation/NavigationView;Landroidx/navigation/NavController;Z)V */
    public static void setupWithNavController9(Object navigationView, Object navController, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navigationView";
                    api.kotlin.jvm.internal.Intrinsics.f(navigationView, o0);
                    o0 = "navController";
                    api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
                    i0 = arg3 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.navigation.ui.c.$allocate();
                    ((api.androidx.navigation.ui.c) o0).$init(navController, arg3, navigationView);
                    ((api.com.google.android.material.navigation.NavigationView) navigationView).setNavigationItemSelectedListener(o0);
                    oA2 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) oA2).$init(navigationView);
                    navigationView = api.androidx.navigation.ui.NavigationUI$setupWithNavController$7.$allocate();
                    ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$7) navigationView).$init(oA2, navController);
                    ((api.androidx.navigation.NavController) navController).addOnDestinationChangedListener(navigationView);
                    return;
                case 2:
                    navigationView = api.java.lang.IllegalStateException.$allocate();
                    navController = "Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default";
                    navController = ((api.java.lang.Object) navController).$toString();
                    ((api.java.lang.IllegalStateException) navigationView).$init(navController);
                    throw (Throwable) navigationView;
            }
        }
    }

    /** setupWithNavController$default(Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;ILjava/lang/Object;)V */
    public static void setupWithNavController$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.navigation.ui.AppBarConfiguration$Builder.$allocate();
                    oA3 = ((api.androidx.navigation.NavController) arg2).getGraph();
                    ((api.androidx.navigation.ui.AppBarConfiguration$Builder) arg3).$init(oA3);
                    arg3 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) arg3).build();
                case 2:
                    api.androidx.navigation.ui.NavigationUI.setupWithNavController(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** setupWithNavController$default(Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;ILjava/lang/Object;)V */
    public static void setupWithNavController$default$2(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.androidx.navigation.ui.AppBarConfiguration$Builder.$allocate();
                    oA4 = ((api.androidx.navigation.NavController) arg3).getGraph();
                    ((api.androidx.navigation.ui.AppBarConfiguration$Builder) arg4).$init(oA4);
                    arg4 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) arg4).build();
                case 2:
                    api.androidx.navigation.ui.NavigationUI.setupWithNavController(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** setupWithNavController$lambda$1(Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;Landroid/view/View;)V */
    public static void setupWithNavController$lambda$1(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "$navController";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
        arg3 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
        api.androidx.navigation.ui.NavigationUI.navigateUp(arg1, arg2);
        return;
    }

    /** setupWithNavController$lambda$2(Landroidx/navigation/NavController;Landroidx/navigation/ui/AppBarConfiguration;Landroid/view/View;)V */
    public static void setupWithNavController$lambda$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "$navController";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
        arg3 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
        api.androidx.navigation.ui.NavigationUI.navigateUp(arg1, arg2);
        return;
    }

    /** setupWithNavController$lambda$3(Landroidx/navigation/NavController;Lcom/google/android/material/navigation/NavigationView;Landroid/view/MenuItem;)Z */
    public static int setupWithNavController$lambda$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$navController";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$navigationView";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "item";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    iA0 = api.androidx.navigation.ui.NavigationUI.onNavDestinationSelected(arg3, arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    arg3 = ((api.android.view.View) arg2).getParent();
                    i0 = (arg3 instanceof api.androidx.customview.widget.Openable ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.customview.widget.Openable.class);
                    ((api.androidx.customview.widget.Openable) arg3).close();
                    block = 5; continue;
                case 3:
                    arg2 = api.androidx.navigation.ui.NavigationUI.findBottomSheetBehavior(arg2);
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    iA2 = 5;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg2).setState(iA2);
                case 5:
                    return iA0;
            }
        }
    }

    /** setupWithNavController$lambda$5(Landroidx/navigation/NavController;ZLcom/google/android/material/navigation/NavigationView;Landroid/view/MenuItem;)Z */
    public static int setupWithNavController$lambda$5(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$navController";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$navigationView";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "item";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    iA0 = api.androidx.navigation.ui.NavigationUI.onNavDestinationSelected(arg4, arg1, arg2);
                    if (iA0 == 0) { block = 5; continue; }
                case 1:
                    oA1 = ((api.android.view.View) arg3).getParent();
                    iA3 = (oA1 instanceof api.androidx.customview.widget.Openable ? 1 : 0);
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.customview.widget.Openable.class);
                    ((api.androidx.customview.widget.Openable) oA1).close();
                    block = 5; continue;
                case 3:
                    oA1 = api.androidx.navigation.ui.NavigationUI.findBottomSheetBehavior(arg3);
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    iA2 = 5;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) oA1).setState(iA2);
                case 5:
                    return iA0;
            }
        }
    }

    /** setupWithNavController$lambda$6(Landroidx/navigation/NavController;Landroid/view/MenuItem;)Z */
    public static int setupWithNavController$lambda$6(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$navController";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "item";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        iA0 = api.androidx.navigation.ui.NavigationUI.onNavDestinationSelected(arg2, arg1);
        return iA0;
    }

    /** setupWithNavController$lambda$8(Landroidx/navigation/NavController;ZLandroid/view/MenuItem;)Z */
    public static int setupWithNavController$lambda$8(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$navController";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "item";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        iA0 = api.androidx.navigation.ui.NavigationUI.onNavDestinationSelected(arg3, arg1, arg2);
        return iA0;
    }
}
