package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$4 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.activity.ComponentActivity this$0;

    public ComponentActivity$4(androidx.activity.ComponentActivity componentActivity) {
        this.this$0 = componentActivity;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.activity.ComponentActivity componentActivity = this.this$0;
        componentActivity.ensureViewModelStore();
        androidx.activity.ComponentActivity componentActivity2 = this.this$0;
        androidx.lifecycle.Lifecycle lifecycle = componentActivity2.getLifecycle();
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
    }
}
