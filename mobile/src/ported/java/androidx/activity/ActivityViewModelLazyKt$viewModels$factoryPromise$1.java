package androidx.activity;

/** ActivityViewModelLazy.kt */
public final class ActivityViewModelLazyKt$viewModels$factoryPromise$1 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.activity.ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt$viewModels$factoryPromise$1(androidx.activity.ComponentActivity componentActivity) {
        super(0);
        this.$this_viewModels = componentActivity;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invokeTyped() {
        androidx.activity.ComponentActivity componentActivity = this.$this_viewModels;
        return componentActivity.getDefaultViewModelProviderFactory();
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelProvider$Factory factory = this.invokeTyped();
        return factory;
    }
}
