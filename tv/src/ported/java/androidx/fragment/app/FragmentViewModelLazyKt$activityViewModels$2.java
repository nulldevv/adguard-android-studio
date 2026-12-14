package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
public final class FragmentViewModelLazyKt$activityViewModels$2 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.fragment.app.Fragment $this_activityViewModels;

    public FragmentViewModelLazyKt$activityViewModels$2(androidx.fragment.app.Fragment fragment) {
        super(0);
        this.$this_activityViewModels = fragment;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.$this_activityViewModels;
        androidx.fragment.app.FragmentActivity fragmentActivity = fragment.requireActivity();
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = ((androidx.activity.ComponentActivity) fragmentActivity).getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.p.e((Object) creationExtras, "requireActivity().defaultViewModelCreationExtras");
        return creationExtras;
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = this.invokeTyped();
        return creationExtras;
    }
}
