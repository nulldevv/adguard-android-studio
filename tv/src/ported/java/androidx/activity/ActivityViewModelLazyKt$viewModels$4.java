package androidx.activity;

/** ActivityViewModelLazy.kt */
public final class ActivityViewModelLazyKt$viewModels$4 extends kotlin.jvm.internal.r implements B6.a {
    final B6.a $extrasProducer;
    final androidx.activity.ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt$viewModels$4(B6.a item, androidx.activity.ComponentActivity componentActivity) {
        super(0);
        this.$extrasProducer = item;
        this.$this_viewModels = componentActivity;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invokeTyped() {
        B6.a item = this.$extrasProducer;
        if (item == null) {
            androidx.activity.ComponentActivity componentActivity = this.$this_viewModels;
            return componentActivity.getDefaultViewModelCreationExtras();
        }
        Object object = item.invoke();
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = (androidx.lifecycle.viewmodel.CreationExtras) object;
        if (creationExtras != null) {
            return creationExtras;
        }
        androidx.activity.ComponentActivity componentActivity2 = this.$this_viewModels;
        return componentActivity2.getDefaultViewModelCreationExtras();
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = this.invokeTyped();
        return creationExtras;
    }
}
