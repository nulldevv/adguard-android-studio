package androidx.navigation;

/** NavBackStackEntry.kt */
final class NavBackStackEntry$SavedStateViewModel extends androidx.lifecycle.ViewModel {
    private final androidx.lifecycle.SavedStateHandle handle;

    public NavBackStackEntry$SavedStateViewModel(androidx.lifecycle.SavedStateHandle handle) {
        super();
        kotlin.jvm.internal.p.g((Object) handle, "handle");
        this.handle = handle;
    }

    public final androidx.lifecycle.SavedStateHandle getHandle() {
        return this.handle;
    }
}
