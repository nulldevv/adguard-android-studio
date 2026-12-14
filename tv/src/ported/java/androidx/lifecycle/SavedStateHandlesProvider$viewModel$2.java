package androidx.lifecycle;

/** SavedStateHandleSupport.kt */
final class SavedStateHandlesProvider$viewModel$2 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.lifecycle.ViewModelStoreOwner $viewModelStoreOwner;

    public SavedStateHandlesProvider$viewModel$2(androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner) {
        super(0);
        this.$viewModelStoreOwner = viewModelStoreOwner;
    }

    public final androidx.lifecycle.SavedStateHandlesVM invokeTyped() {
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = this.$viewModelStoreOwner;
        return androidx.lifecycle.SavedStateHandleSupport.getSavedStateHandlesVM(viewModelStoreOwner);
    }

    public Object invoke() {
        androidx.lifecycle.SavedStateHandlesVM savedStateHandlesVM = this.invokeTyped();
        return savedStateHandlesVM;
    }
}
