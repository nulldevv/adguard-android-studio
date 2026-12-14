package androidx.navigation;

/** Navigator.kt */
final class Navigator$navigate$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.navigation.NavOptions $navOptions;
    final androidx.navigation.Navigator$Extras $navigatorExtras;
    final androidx.navigation.Navigator this$0;

    public Navigator$navigate$1(androidx.navigation.Navigator navigator, androidx.navigation.NavOptions navOptions, androidx.navigation.Navigator$Extras extras) {
        super(1);
        this.this$0 = navigator;
        this.$navOptions = navOptions;
        this.$navigatorExtras = extras;
    }

    public final androidx.navigation.NavBackStackEntry invoke(androidx.navigation.NavBackStackEntry backStackEntry) {
        kotlin.jvm.internal.p.g((Object) backStackEntry, "backStackEntry");
        androidx.navigation.NavDestination navDestination = backStackEntry.getDestination();
        boolean flag = navDestination instanceof androidx.navigation.NavDestination;
        if (!flag) {
            if (0 != 0) {
                androidx.navigation.Navigator navigator = this.this$0;
                android.os.Bundle bundle = backStackEntry.getArguments();
                androidx.navigation.NavOptions navOptions = this.$navOptions;
                androidx.navigation.Navigator$Extras extras = this.$navigatorExtras;
                androidx.navigation.NavDestination navDestination2 = navigator.navigate((androidx.navigation.NavDestination) null, bundle, navOptions, extras);
                if (navDestination2 != null) {
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) navDestination2, (Object) null);
                    if (!flag2) {
                        androidx.navigation.Navigator navigator2 = this.this$0;
                        androidx.navigation.NavigatorState navigatorState = navigator2.getState();
                        android.os.Bundle bundle2 = backStackEntry.getArguments();
                        android.os.Bundle bundle3 = navDestination2.addInDefaultArgs(bundle2);
                        return navigatorState.createBackStackEntry(navDestination2, bundle3);
                    }
                    return backStackEntry;
                }
                return null;
            }
            return null;
        }
        if (navDestination != null) {
            androidx.navigation.Navigator navigator3 = this.this$0;
            android.os.Bundle bundle4 = backStackEntry.getArguments();
            androidx.navigation.NavOptions navOptions2 = this.$navOptions;
            androidx.navigation.Navigator$Extras extras2 = this.$navigatorExtras;
            androidx.navigation.NavDestination navDestination3 = navigator3.navigate(navDestination, bundle4, navOptions2, extras2);
            if (navDestination3 != null) {
                boolean flag3 = kotlin.jvm.internal.p.b((Object) navDestination3, (Object) navDestination);
                if (!flag3) {
                    androidx.navigation.Navigator navigator4 = this.this$0;
                    androidx.navigation.NavigatorState navigatorState2 = navigator4.getState();
                    android.os.Bundle bundle5 = backStackEntry.getArguments();
                    android.os.Bundle bundle6 = navDestination3.addInDefaultArgs(bundle5);
                    return navigatorState2.createBackStackEntry(navDestination3, bundle6);
                }
                return backStackEntry;
            }
            return null;
        }
        return null;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavBackStackEntry navBackStackEntry = (androidx.navigation.NavBackStackEntry) object;
        androidx.navigation.NavBackStackEntry navBackStackEntry2 = this.invoke(navBackStackEntry);
        return navBackStackEntry2;
    }
}
