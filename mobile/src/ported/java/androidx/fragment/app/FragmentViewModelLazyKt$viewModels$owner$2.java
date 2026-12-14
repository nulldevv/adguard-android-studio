package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
public final class FragmentViewModelLazyKt$viewModels$owner$2 extends kotlin.jvm.internal.r implements t7.a {
    final t7.a $ownerProducer;

    public FragmentViewModelLazyKt$viewModels$owner$2(t7.a item) {
        super(0);
        this.$ownerProducer = item;
    }

    public final androidx.lifecycle.ViewModelStoreOwner invokeTyped() {
        t7.a item = this.$ownerProducer;
        Object object = item.invoke();
        return (androidx.lifecycle.ViewModelStoreOwner) object;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = this.invokeTyped();
        return viewModelStoreOwner;
    }
}
