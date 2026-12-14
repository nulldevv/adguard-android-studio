package lowered.androidx.navigation;

/** androidx.navigation.NoOpNavigator */
public final class NoOpNavigator {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.navigation.Navigator) self).$init();
        return;
    }

    /** createDestination()Landroidx/navigation/NavDestination; */
    public static Object createDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDestination.$allocate();
        ((api.androidx.navigation.NavDestination) o0).$init(self);
        return o0;
    }

    /** navigate(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Landroidx/navigation/NavDestination; */
    public static Object navigate(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg2 = "destination";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** popBackStack()Z */
    public static int popBackStack(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
