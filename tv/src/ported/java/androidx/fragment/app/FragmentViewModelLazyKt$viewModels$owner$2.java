package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
public final class FragmentViewModelLazyKt$viewModels$owner$2 extends kotlin.jvm.internal.r implements B6.a {
    final B6.a $ownerProducer;

    public FragmentViewModelLazyKt$viewModels$owner$2(B6.a item) {
        super(0);
        this.$ownerProducer = item;
    }

    public final androidx.lifecycle.ViewModelStoreOwner invokeTyped() {
        B6.a item = this.$ownerProducer;
        Object object = item.invoke();
        return (androidx.lifecycle.ViewModelStoreOwner) object;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = this.invokeTyped();
        return viewModelStoreOwner;
    }
}
