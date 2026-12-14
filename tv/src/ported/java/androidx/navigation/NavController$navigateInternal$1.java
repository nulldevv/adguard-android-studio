package androidx.navigation;

/** NavController.kt */
final class NavController$navigateInternal$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavController$navigateInternal$1 INSTANCE;

    static {
        androidx.navigation.NavController$navigateInternal$1 item = new androidx.navigation.NavController$navigateInternal$1();
        INSTANCE = item;
    }

    public NavController$navigateInternal$1() {
        super(1);
    }

    public Object invoke(Object object) {
        androidx.navigation.NavBackStackEntry navBackStackEntry = (androidx.navigation.NavBackStackEntry) object;
        this.invoke(navBackStackEntry);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.NavBackStackEntry it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
    }
}
