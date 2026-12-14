package androidx.navigation;

/** NavDestination.kt */
final class NavDestination$Companion$hierarchy$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavDestination$Companion$hierarchy$1 INSTANCE;

    static {
        androidx.navigation.NavDestination$Companion$hierarchy$1 item = new androidx.navigation.NavDestination$Companion$hierarchy$1();
        INSTANCE = item;
    }

    public NavDestination$Companion$hierarchy$1() {
        super(1);
    }

    public final androidx.navigation.NavDestination invoke(androidx.navigation.NavDestination it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        androidx.navigation.NavGraph navGraph = it.getParent();
        return navGraph;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavDestination navDestination = (androidx.navigation.NavDestination) object;
        androidx.navigation.NavDestination navDestination2 = this.invoke(navDestination);
        return navDestination2;
    }
}
