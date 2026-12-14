package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
final class FragmentViewModelLazyKt$createViewModelLazy$1 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.fragment.app.Fragment $this_createViewModelLazy;

    public FragmentViewModelLazyKt$createViewModelLazy$1(androidx.fragment.app.Fragment fragment) {
        super(0);
        this.$this_createViewModelLazy = fragment;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_createViewModelLazy;
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = fragment.getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.p.e((Object) creationExtras, "defaultViewModelCreationExtras");
        return creationExtras;
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = this.invokeTyped();
        return creationExtras;
    }
}
