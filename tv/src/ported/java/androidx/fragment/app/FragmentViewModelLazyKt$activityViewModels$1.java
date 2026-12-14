package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
public final class FragmentViewModelLazyKt$activityViewModels$1 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.fragment.app.Fragment $this_activityViewModels;

    public FragmentViewModelLazyKt$activityViewModels$1(androidx.fragment.app.Fragment fragment) {
        super(0);
        this.$this_activityViewModels = fragment;
    }

    public final androidx.lifecycle.ViewModelStore invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_activityViewModels;
        androidx.fragment.app.FragmentActivity fragmentActivity = fragment.requireActivity();
        androidx.lifecycle.ViewModelStore viewModelStore = ((androidx.activity.ComponentActivity) fragmentActivity).getViewModelStore();
        kotlin.jvm.internal.p.e((Object) viewModelStore, "requireActivity().viewModelStore");
        return viewModelStore;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStore viewModelStore = this.invokeTyped();
        return viewModelStore;
    }
}
