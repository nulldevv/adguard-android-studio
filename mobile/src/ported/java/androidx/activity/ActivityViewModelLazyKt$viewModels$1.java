package androidx.activity;

/** ActivityViewModelLazy.kt */
public final class ActivityViewModelLazyKt$viewModels$1 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.activity.ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt$viewModels$1(androidx.activity.ComponentActivity componentActivity) {
        super(0);
        this.$this_viewModels = componentActivity;
    }

    public final androidx.lifecycle.ViewModelStore invokeTyped() {
        androidx.activity.ComponentActivity componentActivity = this.$this_viewModels;
        return componentActivity.getViewModelStore();
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStore viewModelStore = this.invokeTyped();
        return viewModelStore;
    }
}
