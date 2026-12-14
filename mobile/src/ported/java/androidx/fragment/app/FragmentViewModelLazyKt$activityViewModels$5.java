package androidx.fragment.app;

/** FragmentViewModelLazy.kt */
public final class FragmentViewModelLazyKt$activityViewModels$5 extends kotlin.jvm.internal.r implements t7.a {
    final t7.a $extrasProducer;
    final androidx.fragment.app.Fragment $this_activityViewModels;

    public FragmentViewModelLazyKt$activityViewModels$5(t7.a item, androidx.fragment.app.Fragment fragment) {
        super(0);
        this.$extrasProducer = item;
        this.$this_activityViewModels = fragment;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invokeTyped() {
        t7.a item = this.$extrasProducer;
        if (item == null) {
            androidx.fragment.app.Fragment fragment = this.$this_activityViewModels;
            androidx.fragment.app.FragmentActivity fragmentActivity = fragment.requireActivity();
            androidx.lifecycle.viewmodel.CreationExtras creationExtras = ((androidx.activity.ComponentActivity) fragmentActivity).getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.p.f((Object) creationExtras, "requireActivity().defaultViewModelCreationExtras");
            return creationExtras;
        }
        Object object = item.invoke();
        androidx.lifecycle.viewmodel.CreationExtras creationExtras2 = (androidx.lifecycle.viewmodel.CreationExtras) object;
        if (creationExtras2 != null) {
            return creationExtras2;
        }
        androidx.fragment.app.Fragment fragment2 = this.$this_activityViewModels;
        androidx.fragment.app.FragmentActivity fragmentActivity2 = fragment2.requireActivity();
        androidx.lifecycle.viewmodel.CreationExtras creationExtras3 = ((androidx.activity.ComponentActivity) fragmentActivity2).getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.p.f((Object) creationExtras3, "requireActivity().defaultViewModelCreationExtras");
        return creationExtras3;
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = this.invokeTyped();
        return creationExtras;
    }
}
