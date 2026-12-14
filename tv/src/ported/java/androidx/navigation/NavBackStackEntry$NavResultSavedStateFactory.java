package androidx.navigation;

/** NavBackStackEntry.kt */
final class NavBackStackEntry$NavResultSavedStateFactory extends androidx.lifecycle.AbstractSavedStateViewModelFactory {
    public NavBackStackEntry$NavResultSavedStateFactory(androidx.savedstate.SavedStateRegistryOwner owner) {
        super(owner, (android.os.Bundle) null);
        kotlin.jvm.internal.p.f((Object) owner, "owner");
    }

    public androidx.lifecycle.ViewModel create(String key, Class modelClass, androidx.lifecycle.SavedStateHandle handle) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) modelClass, "modelClass");
        kotlin.jvm.internal.p.f((Object) handle, "handle");
        androidx.navigation.NavBackStackEntry$SavedStateViewModel savedStateViewModel = new androidx.navigation.NavBackStackEntry$SavedStateViewModel(handle);
        return savedStateViewModel;
    }
}
