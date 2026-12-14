package androidx.navigation;

/** NavController.kt */
final class NavController$executePopOperations$6 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.navigation.NavController this$0;

    public NavController$executePopOperations$6(androidx.navigation.NavController navController) {
        super(1);
        this.this$0 = navController;
    }

    public final Boolean invoke(androidx.navigation.NavDestination destination) {
        kotlin.jvm.internal.p.f((Object) destination, "destination");
        androidx.navigation.NavController navController = this.this$0;
        java.util.Map map = androidx.navigation.NavController.access$getBackStackMap$p(navController);
        int value = destination.getId();
        Integer integer = Integer.valueOf(value);
        boolean flag = map.containsKey((Object) integer);
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        androidx.navigation.NavDestination navDestination = (androidx.navigation.NavDestination) object;
        Boolean item = this.invoke(navDestination);
        return item;
    }
}
