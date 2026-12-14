package androidx.navigation;

/** NavGraphViewModelLazy.kt */
public final class NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6 extends kotlin.jvm.internal.r implements B6.a {
    final String $navGraphRoute;
    final androidx.fragment.app.Fragment $this_navGraphViewModels;

    public NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6(androidx.fragment.app.Fragment fragment, String text) {
        super(0);
        this.$this_navGraphViewModels = fragment;
        this.$navGraphRoute = text;
    }

    public final androidx.navigation.NavBackStackEntry invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_navGraphViewModels;
        androidx.navigation.NavController navController = androidx.navigation.fragment.FragmentKt.findNavController(fragment);
        String text = this.$navGraphRoute;
        return navController.getBackStackEntry(text);
    }

    public Object invoke() {
        androidx.navigation.NavBackStackEntry navBackStackEntry = this.invokeTyped();
        return navBackStackEntry;
    }
}
