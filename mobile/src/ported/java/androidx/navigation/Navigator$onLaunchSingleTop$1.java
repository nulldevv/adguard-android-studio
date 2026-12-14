package androidx.navigation;

/** Navigator.kt */
final class Navigator$onLaunchSingleTop$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.Navigator$onLaunchSingleTop$1 INSTANCE;

    static {
        androidx.navigation.Navigator$onLaunchSingleTop$1 item = new androidx.navigation.Navigator$onLaunchSingleTop$1();
        INSTANCE = item;
    }

    public Navigator$onLaunchSingleTop$1() {
        super(1);
    }

    public Object invoke(Object object) {
        androidx.navigation.NavOptionsBuilder navOptionsBuilder = (androidx.navigation.NavOptionsBuilder) object;
        this.invoke(navOptionsBuilder);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.NavOptionsBuilder navOptionsBuilder) {
        kotlin.jvm.internal.p.g((Object) navOptionsBuilder, "$this$navOptions");
        navOptionsBuilder.setLaunchSingleTop(true);
    }
}
