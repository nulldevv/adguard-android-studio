package androidx.navigation;

/** NavController.kt */
final class NavController$navigate$5 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final android.os.Bundle $finalArgs;
    final kotlin.jvm.internal.D $navigated;
    final androidx.navigation.NavDestination $node;
    final androidx.navigation.NavController this$0;

    public NavController$navigate$5(kotlin.jvm.internal.D item, androidx.navigation.NavController navController, androidx.navigation.NavDestination navDestination, android.os.Bundle bundle) {
        super(1);
        this.$navigated = item;
        this.this$0 = navController;
        this.$node = navDestination;
        this.$finalArgs = bundle;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavBackStackEntry navBackStackEntry = (androidx.navigation.NavBackStackEntry) object;
        this.invoke(navBackStackEntry);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.NavBackStackEntry it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        kotlin.jvm.internal.D item = this.$navigated;
        item.e = true;
        androidx.navigation.NavController navController = this.this$0;
        androidx.navigation.NavDestination navDestination = this.$node;
        android.os.Bundle bundle = this.$finalArgs;
        androidx.navigation.NavController.addEntryToBackStack$default(navController, navDestination, bundle, it, (java.util.List) null, 8, (Object) null);
    }
}
