package androidx.lifecycle;

/** R8$$SyntheticClass */
public final class d implements androidx.lifecycle.LifecycleEventObserver {
    public final androidx.lifecycle.LifecycleController e;
    public final X7.n0 i;

    public d(androidx.lifecycle.LifecycleController lifecycleController, X7.n0 item) {
        this.e = lifecycleController;
        this.i = item;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.LifecycleController lifecycleController = this.e;
        X7.n0 item = this.i;
        androidx.lifecycle.LifecycleController.a(lifecycleController, item, lifecycleOwner, event);
    }
}
