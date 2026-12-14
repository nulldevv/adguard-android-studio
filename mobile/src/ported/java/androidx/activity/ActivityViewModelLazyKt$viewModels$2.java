package androidx.activity;

/** ActivityViewModelLazy.kt */
public final class ActivityViewModelLazyKt$viewModels$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.activity.ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt$viewModels$2(androidx.activity.ComponentActivity componentActivity) {
        super(0);
        this.$this_viewModels = componentActivity;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invokeTyped() {
        androidx.activity.ComponentActivity componentActivity = this.$this_viewModels;
        return componentActivity.getDefaultViewModelCreationExtras();
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = this.invokeTyped();
        return creationExtras;
    }
}
