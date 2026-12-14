package androidx.navigation;

/** NavController.kt */
final class NavController$navInflater$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.navigation.NavController this$0;

    public NavController$navInflater$2(androidx.navigation.NavController navController) {
        super(0);
        this.this$0 = navController;
    }

    public final androidx.navigation.NavInflater invokeTyped() {
        androidx.navigation.NavController navController = this.this$0;
        androidx.navigation.NavInflater navInflater = androidx.navigation.NavController.access$getInflater$p(navController);
        if (navInflater != null) {
            return navInflater;
        }
        androidx.navigation.NavController navController2 = this.this$0;
        android.content.Context context = navController2.getContext();
        androidx.navigation.NavController navController3 = this.this$0;
        androidx.navigation.NavigatorProvider navigatorProvider = androidx.navigation.NavController.access$get_navigatorProvider$p(navController3);
        return new androidx.navigation.NavInflater(context, navigatorProvider);
    }

    public Object invoke() {
        androidx.navigation.NavInflater navInflater = this.invokeTyped();
        return navInflater;
    }
}
