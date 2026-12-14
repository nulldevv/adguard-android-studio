package androidx.navigation;

/** NavBackStackEntry.kt */
final class NavBackStackEntry$defaultFactory$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.navigation.NavBackStackEntry this$0;

    public NavBackStackEntry$defaultFactory$2(androidx.navigation.NavBackStackEntry navBackStackEntry) {
        super(0);
        this.this$0 = navBackStackEntry;
    }

    public final androidx.lifecycle.SavedStateViewModelFactory invokeTyped() {
        androidx.navigation.NavBackStackEntry navBackStackEntry = this.this$0;
        android.content.Context context = androidx.navigation.NavBackStackEntry.access$getContext$p(navBackStackEntry);
        if (context == null) {
            boolean flag = null instanceof android.app.Application;
            if (!flag) {
                androidx.navigation.NavBackStackEntry navBackStackEntry2 = this.this$0;
                android.os.Bundle bundle = navBackStackEntry2.getArguments();
                return new androidx.lifecycle.SavedStateViewModelFactory((android.app.Application) null, (androidx.savedstate.SavedStateRegistryOwner) navBackStackEntry2, bundle);
            }
            android.app.Application application = (android.app.Application) null;
            androidx.navigation.NavBackStackEntry navBackStackEntry3 = this.this$0;
            android.os.Bundle bundle2 = navBackStackEntry3.getArguments();
            return new androidx.lifecycle.SavedStateViewModelFactory(application, (androidx.savedstate.SavedStateRegistryOwner) navBackStackEntry3, bundle2);
        }
        android.content.Context context2 = context.getApplicationContext();
        boolean flag2 = context2 instanceof android.app.Application;
        if (!flag2) {
            androidx.navigation.NavBackStackEntry navBackStackEntry4 = this.this$0;
            android.os.Bundle bundle3 = navBackStackEntry4.getArguments();
            return new androidx.lifecycle.SavedStateViewModelFactory((android.app.Application) null, (androidx.savedstate.SavedStateRegistryOwner) navBackStackEntry4, bundle3);
        }
        android.app.Application application2 = (android.app.Application) context2;
        androidx.navigation.NavBackStackEntry navBackStackEntry5 = this.this$0;
        android.os.Bundle bundle4 = navBackStackEntry5.getArguments();
        return new androidx.lifecycle.SavedStateViewModelFactory(application2, (androidx.savedstate.SavedStateRegistryOwner) navBackStackEntry5, bundle4);
    }

    public Object invoke() {
        androidx.lifecycle.SavedStateViewModelFactory savedStateViewModelFactory = this.invokeTyped();
        return savedStateViewModelFactory;
    }
}
