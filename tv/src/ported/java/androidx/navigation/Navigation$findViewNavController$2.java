package androidx.navigation;

/** Navigation.kt */
final class Navigation$findViewNavController$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.Navigation$findViewNavController$2 INSTANCE;

    static {
        androidx.navigation.Navigation$findViewNavController$2 item = new androidx.navigation.Navigation$findViewNavController$2();
        INSTANCE = item;
    }

    public Navigation$findViewNavController$2() {
        super(1);
    }

    public final androidx.navigation.NavController invoke(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        androidx.navigation.Navigation navigation = androidx.navigation.Navigation.INSTANCE;
        return androidx.navigation.Navigation.access$getViewNavController(navigation, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.navigation.NavController navController = this.invoke(view);
        return navController;
    }
}
