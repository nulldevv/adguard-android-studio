package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
final class FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.fragment.app.Fragment $this_createViewModelLazy;

    public FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1(androidx.fragment.app.Fragment fragment) {
        super(0);
        this.$this_createViewModelLazy = fragment;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_createViewModelLazy;
        androidx.lifecycle.ViewModelProvider$Factory factory = fragment.getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.p.f((Object) factory, "defaultViewModelProviderFactory");
        return factory;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelProvider$Factory factory = this.invokeTyped();
        return factory;
    }
}
