package lowered.androidx.navigation.ui;

/** AppBarConfiguration.kt (androidx.navigation.ui.AppBarConfiguration$Builder) */
public final class AppBarConfiguration$Builder {
    /** Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener; */
    public Object fallbackOnNavigateUpListener;
    /** Landroidx/customview/widget/Openable; */
    public Object openableLayout;
    /** Ljava/util/Set; */
    public Object topLevelDestinations;

    /** <init>(Landroid/view/Menu;)V */
    public static void initialize(Object self, Object topLevelMenu) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "topLevelMenu";
                    api.kotlin.jvm.internal.Intrinsics.f(topLevelMenu, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).topLevelDestinations = o0;
                    i0 = ((api.android.view.Menu) topLevelMenu).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.Menu) topLevelMenu).getItem(i1);
                    o3 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).topLevelDestinations;
                    i2 = ((api.android.view.MenuItem) o2).getItemId();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Set) o3).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Landroidx/navigation/NavGraph;)V */
    public static void initialize$2(Object self, Object navGraph) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "navGraph";
        api.kotlin.jvm.internal.Intrinsics.f(navGraph, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).topLevelDestinations = o0;
        o1 = api.androidx.navigation.NavGraph.Companion;
        navGraph = ((api.androidx.navigation.NavGraph$Companion) o1).findStartDestination(navGraph);
        iA1 = ((api.androidx.navigation.NavDestination) navGraph).getId();
        navGraph = api.java.lang.Integer.valueOf(iA1);
        ((api.java.util.Set) o0).add(navGraph);
        return;
    }

    /** <init>(Ljava/util/Set;)V */
    public static void initialize$3(Object self, Object topLevelDestinationIds) throws Throwable {
        Object o0 = null;
        o0 = "topLevelDestinationIds";
        api.kotlin.jvm.internal.Intrinsics.f(topLevelDestinationIds, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).topLevelDestinations = o0;
        ((api.java.util.Set) o0).addAll(topLevelDestinationIds);
        return;
    }

    /** <init>([I)V */
    public static void initialize$4(Object self, Object topLevelDestinationIds) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "topLevelDestinationIds";
                    api.kotlin.jvm.internal.Intrinsics.f(topLevelDestinationIds, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).topLevelDestinations = o0;
                    i0 = java.lang.reflect.Array.getLength(topLevelDestinationIds);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) topLevelDestinationIds)[i1];
                    o3 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).topLevelDestinations;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Set) o3).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** build()Landroidx/navigation/ui/AppBarConfiguration; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        o0 = api.androidx.navigation.ui.AppBarConfiguration.$allocate();
        o1 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).topLevelDestinations;
        o2 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).openableLayout;
        o3 = ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).fallbackOnNavigateUpListener;
        i4 = 0;
        o4 = null;
        ((api.androidx.navigation.ui.AppBarConfiguration) o0).$init(o1, o2, o3, o4);
        return o0;
    }

    /** setDrawerLayout(Landroidx/drawerlayout/widget/DrawerLayout;)Landroidx/navigation/ui/AppBarConfiguration$Builder; */
    public static Object setDrawerLayout(Object self, Object drawerLayout) throws Throwable {
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).openableLayout = drawerLayout;
        return self;
    }

    /** setFallbackOnNavigateUpListener(Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;)Landroidx/navigation/ui/AppBarConfiguration$Builder; */
    public static Object setFallbackOnNavigateUpListener(Object self, Object fallbackOnNavigateUpListener) throws Throwable {
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).fallbackOnNavigateUpListener = fallbackOnNavigateUpListener;
        return self;
    }

    /** setOpenableLayout(Landroidx/customview/widget/Openable;)Landroidx/navigation/ui/AppBarConfiguration$Builder; */
    public static Object setOpenableLayout(Object self, Object openableLayout) throws Throwable {
        ((api.androidx.navigation.ui.AppBarConfiguration$Builder) self).openableLayout = openableLayout;
        return self;
    }
}
