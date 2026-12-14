package androidx.navigation;

/** NavController.kt */
final class NavController$handleDeepLink$2$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavController$handleDeepLink$2$2 INSTANCE;

    static {
        androidx.navigation.NavController$handleDeepLink$2$2 item = new androidx.navigation.NavController$handleDeepLink$2$2();
        INSTANCE = item;
    }

    public NavController$handleDeepLink$2$2() {
        super(1);
    }

    public Object invoke(Object object) {
        androidx.navigation.PopUpToBuilder popUpToBuilder = (androidx.navigation.PopUpToBuilder) object;
        this.invoke(popUpToBuilder);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.PopUpToBuilder popUpToBuilder) {
        kotlin.jvm.internal.p.g((Object) popUpToBuilder, "$this$popUpTo");
        popUpToBuilder.setSaveState(true);
    }
}
