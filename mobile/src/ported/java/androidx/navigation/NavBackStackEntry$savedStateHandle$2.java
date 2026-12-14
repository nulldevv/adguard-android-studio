package androidx.navigation;

/** NavBackStackEntry.kt */
final class NavBackStackEntry$savedStateHandle$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.navigation.NavBackStackEntry this$0;

    public NavBackStackEntry$savedStateHandle$2(androidx.navigation.NavBackStackEntry navBackStackEntry) {
        super(0);
        this.this$0 = navBackStackEntry;
    }

    public final androidx.lifecycle.SavedStateHandle invokeTyped() {
        androidx.navigation.NavBackStackEntry navBackStackEntry = this.this$0;
        boolean flag = androidx.navigation.NavBackStackEntry.access$getSavedStateRegistryAttached$p(navBackStackEntry);
        if (!flag) {
            String text = "You cannot access the NavBackStackEntry\'s SavedStateHandle until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        androidx.navigation.NavBackStackEntry navBackStackEntry2 = this.this$0;
        androidx.lifecycle.Lifecycle lifecycle = navBackStackEntry2.getLifecycle();
        androidx.lifecycle.Lifecycle$State state = lifecycle.getCurrentState();
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.DESTROYED;
        if (state == state2) {
            String text2 = "You cannot access the NavBackStackEntry\'s SavedStateHandle after the NavBackStackEntry is destroyed.".toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text2);
            throw illegalStateException2;
        }
        androidx.navigation.NavBackStackEntry navBackStackEntry3 = this.this$0;
        androidx.navigation.NavBackStackEntry navBackStackEntry4 = this.this$0;
        androidx.navigation.NavBackStackEntry$NavResultSavedStateFactory navResultSavedStateFactory = new androidx.navigation.NavBackStackEntry$NavResultSavedStateFactory((androidx.savedstate.SavedStateRegistryOwner) navBackStackEntry4);
        androidx.lifecycle.ViewModelProvider viewModelProvider = new androidx.lifecycle.ViewModelProvider((androidx.lifecycle.ViewModelStoreOwner) navBackStackEntry3, (androidx.lifecycle.ViewModelProvider$Factory) navResultSavedStateFactory);
        Class type = androidx.navigation.NavBackStackEntry$SavedStateViewModel.class;
        androidx.lifecycle.ViewModel viewModel = viewModelProvider.get(type);
        androidx.navigation.NavBackStackEntry$SavedStateViewModel savedStateViewModel = (androidx.navigation.NavBackStackEntry$SavedStateViewModel) viewModel;
        return savedStateViewModel.getHandle();
    }

    public Object invoke() {
        androidx.lifecycle.SavedStateHandle savedStateHandle = this.invokeTyped();
        return savedStateHandle;
    }
}
