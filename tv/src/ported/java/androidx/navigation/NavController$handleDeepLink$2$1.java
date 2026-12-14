package androidx.navigation;

/** NavController.kt */
final class NavController$handleDeepLink$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavController$handleDeepLink$2$1 INSTANCE;

    static {
        androidx.navigation.NavController$handleDeepLink$2$1 item = new androidx.navigation.NavController$handleDeepLink$2$1();
        INSTANCE = item;
    }

    public NavController$handleDeepLink$2$1() {
        super(1);
    }

    public Object invoke(Object object) {
        androidx.navigation.AnimBuilder animBuilder = (androidx.navigation.AnimBuilder) object;
        this.invoke(animBuilder);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.AnimBuilder animBuilder) {
        kotlin.jvm.internal.p.f((Object) animBuilder, "$this$anim");
        animBuilder.setEnter(0);
        animBuilder.setExit(0);
    }
}
