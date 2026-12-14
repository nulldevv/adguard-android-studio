package lowered.androidx.navigation.ui;

/** androidx.navigation.ui.AppBarConfiguration */
public final class AppBarConfiguration {
    /** Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener; */
    public Object fallbackOnNavigateUpListener;
    /** Landroidx/customview/widget/Openable; */
    public Object openableLayout;
    /** Ljava/util/Set; */
    public Object topLevelDestinations;

    /** <init>(Ljava/util/Set;Landroidx/customview/widget/Openable;Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.ui.AppBarConfiguration) self).topLevelDestinations = arg1;
        ((api.androidx.navigation.ui.AppBarConfiguration) self).openableLayout = arg2;
        ((api.androidx.navigation.ui.AppBarConfiguration) self).fallbackOnNavigateUpListener = arg3;
        return;
    }

    /** <init>(Ljava/util/Set;Landroidx/customview/widget/Openable;Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.navigation.ui.AppBarConfiguration) self).$init(arg1, arg2, arg3);
        return;
    }

    /** getDrawerLayout()Landroidx/drawerlayout/widget/DrawerLayout; */
    public static Object getDrawerLayout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ui.AppBarConfiguration) self).openableLayout;
                    i1 = (o0 instanceof api.androidx.drawerlayout.widget.DrawerLayout ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getFallbackOnNavigateUpListener()Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener; */
    public static Object getFallbackOnNavigateUpListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ui.AppBarConfiguration) self).fallbackOnNavigateUpListener;
        return o0;
    }

    /** getOpenableLayout()Landroidx/customview/widget/Openable; */
    public static Object getOpenableLayout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ui.AppBarConfiguration) self).openableLayout;
        return o0;
    }

    /** getTopLevelDestinations()Ljava/util/Set; */
    public static Object getTopLevelDestinations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ui.AppBarConfiguration) self).topLevelDestinations;
        return o0;
    }

    /** isTopLevelDestination(Landroidx/navigation/NavDestination;)Z */
    public static int isTopLevelDestination(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).getHierarchy(arg1);
                    o0 = ((api.U7.h) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavDestination.class);
                    o2 = ((api.androidx.navigation.ui.AppBarConfiguration) self).topLevelDestinations;
                    i3 = ((api.androidx.navigation.NavDestination) o1).getId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i2 = ((api.java.util.Set) o2).contains(o3);
                    i3 = 1;
                    if (i2 != i3) { block = 1; continue; }
                case 3:
                    i2 = (o1 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    i2 = ((api.androidx.navigation.NavDestination) arg1).getId();
                    o4 = api.androidx.navigation.NavGraph.Companion;
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavGraph.class);
                    o1 = ((api.androidx.navigation.NavGraph$Companion) o4).findStartDestination(o1);
                    i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                    if (i2 != i1) { block = 1; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i3 = 0;
                    o3 = null;
                case 7:
                    return i3;
            }
        }
    }
}
