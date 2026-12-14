package androidx.navigation;

/** NavViewModelStoreProvider.kt */
public interface NavViewModelStoreProvider {
    androidx.lifecycle.ViewModelStore getViewModelStore(String text);
}
