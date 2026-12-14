package androidx.navigation;

/** NavGraphViewModelLazy.kt */
public final class NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2 extends kotlin.jvm.internal.r implements t7.a {
    final int $navGraphId;
    final androidx.fragment.app.Fragment $this_navGraphViewModels;

    public NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(androidx.fragment.app.Fragment fragment, int value) {
        super(0);
        this.$this_navGraphViewModels = fragment;
        this.$navGraphId = value;
    }

    public final androidx.navigation.NavBackStackEntry invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_navGraphViewModels;
        androidx.navigation.NavController navController = androidx.navigation.fragment.FragmentKt.findNavController(fragment);
        int value = this.$navGraphId;
        return navController.getBackStackEntry(value);
    }

    public Object invoke() {
        androidx.navigation.NavBackStackEntry navBackStackEntry = this.invokeTyped();
        return navBackStackEntry;
    }
}
