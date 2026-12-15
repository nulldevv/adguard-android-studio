package lowered.androidx.navigation;

/** NavGraph.kt (androidx.navigation.NavGraph$Companion) */
public final class NavGraph$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavGraph$Companion) self).$init();
        return;
    }

    /** findStartDestination(Landroidx/navigation/NavGraph;)Landroidx/navigation/NavDestination; */
    public static Object findStartDestination(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = ((api.androidx.navigation.NavGraph) arg1).getStartDestinationId();
        arg1 = ((api.androidx.navigation.NavGraph) arg1).findNode(i0);
        o0 = api.androidx.navigation.NavGraph$Companion$findStartDestination$1.INSTANCE;
        arg1 = api.U7.k.i(arg1, o0);
        arg1 = api.U7.k.x(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavDestination.class);
        return arg1;
    }
}
