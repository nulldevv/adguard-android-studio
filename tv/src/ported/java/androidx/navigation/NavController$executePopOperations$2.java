package androidx.navigation;

/** NavController.kt */
final class NavController$executePopOperations$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavController$executePopOperations$2 INSTANCE;

    static {
        androidx.navigation.NavController$executePopOperations$2 item = new androidx.navigation.NavController$executePopOperations$2();
        INSTANCE = item;
    }

    public NavController$executePopOperations$2() {
        super(1);
    }

    public final androidx.navigation.NavDestination invoke(androidx.navigation.NavDestination destination) {
        kotlin.jvm.internal.p.f((Object) destination, "destination");
        androidx.navigation.NavGraph navGraph = destination.getParent();
        if (navGraph == null) {
            return null;
        }
        int value = navGraph.getStartDestinationId();
        int value2 = destination.getId();
        if (value != value2) {
            return null;
        }
        androidx.navigation.NavGraph navGraph2 = destination.getParent();
        return navGraph2;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavDestination navDestination = (androidx.navigation.NavDestination) object;
        androidx.navigation.NavDestination navDestination2 = this.invoke(navDestination);
        return navDestination2;
    }
}
