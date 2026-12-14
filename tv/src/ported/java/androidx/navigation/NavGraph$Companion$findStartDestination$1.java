package androidx.navigation;

/** NavGraph.kt */
final class NavGraph$Companion$findStartDestination$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavGraph$Companion$findStartDestination$1 INSTANCE;

    static {
        androidx.navigation.NavGraph$Companion$findStartDestination$1 item = new androidx.navigation.NavGraph$Companion$findStartDestination$1();
        INSTANCE = item;
    }

    public NavGraph$Companion$findStartDestination$1() {
        super(1);
    }

    public final androidx.navigation.NavDestination invoke(androidx.navigation.NavDestination it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof androidx.navigation.NavGraph;
        if (!flag) {
            return null;
        }
        androidx.navigation.NavGraph navGraph = (androidx.navigation.NavGraph) it;
        int value = navGraph.getStartDestinationId();
        androidx.navigation.NavDestination navDestination = navGraph.findNode(value);
        return navDestination;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavDestination navDestination = (androidx.navigation.NavDestination) object;
        androidx.navigation.NavDestination navDestination2 = this.invoke(navDestination);
        return navDestination2;
    }
}
