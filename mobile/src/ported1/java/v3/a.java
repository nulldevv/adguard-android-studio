package v3;

/** ActivityViewModelLazy.kt */
public final class a extends kotlin.jvm.internal.r implements t7.a {
    public final androidx.activity.ComponentActivity e;

    public a(androidx.activity.ComponentActivity componentActivity) {
        super(0);
        this.e = componentActivity;
    }

    public final androidx.lifecycle.ViewModelStore invokeTyped() {
        androidx.activity.ComponentActivity componentActivity = this.e;
        return componentActivity.getViewModelStore();
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStore viewModelStore = this.invokeTyped();
        return viewModelStore;
    }
}
