package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
public final class FragmentViewModelLazyKt$activityViewModels$3 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.fragment.app.Fragment $this_activityViewModels;

    public FragmentViewModelLazyKt$activityViewModels$3(androidx.fragment.app.Fragment fragment) {
        super(0);
        this.$this_activityViewModels = fragment;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_activityViewModels;
        androidx.fragment.app.FragmentActivity fragmentActivity = fragment.requireActivity();
        androidx.lifecycle.ViewModelProvider$Factory factory = ((androidx.activity.ComponentActivity) fragmentActivity).getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.p.f((Object) factory, "requireActivity().defaultViewModelProviderFactory");
        return factory;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelProvider$Factory factory = this.invokeTyped();
        return factory;
    }
}
