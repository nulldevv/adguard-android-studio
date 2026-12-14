package androidx.navigation;

/** NavController.kt */
final class NavController$clearBackStackInternal$restored$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavController$clearBackStackInternal$restored$1 INSTANCE;

    static {
        androidx.navigation.NavController$clearBackStackInternal$restored$1 item = new androidx.navigation.NavController$clearBackStackInternal$restored$1();
        INSTANCE = item;
    }

    public NavController$clearBackStackInternal$restored$1() {
        super(1);
    }

    public Object invoke(Object object) {
        androidx.navigation.NavOptionsBuilder navOptionsBuilder = (androidx.navigation.NavOptionsBuilder) object;
        this.invoke(navOptionsBuilder);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.NavOptionsBuilder navOptionsBuilder) {
        kotlin.jvm.internal.p.f((Object) navOptionsBuilder, "$this$navOptions");
        navOptionsBuilder.setRestoreState(true);
    }
}
