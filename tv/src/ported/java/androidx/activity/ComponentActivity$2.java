package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$2 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.activity.ComponentActivity this$0;

    public ComponentActivity$2(androidx.activity.ComponentActivity componentActivity) {
        this.this$0 = componentActivity;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_STOP;
        if (event != event2) {
            return;
        }
        androidx.activity.ComponentActivity componentActivity = this.this$0;
        android.view.Window window = ((android.app.Activity) componentActivity).getWindow();
        if (window == null) {
            if (0 == 0) {
                return;
            }
            androidx.activity.ComponentActivity$Api19Impl.cancelPendingInputEvents((android.view.View) null);
            return;
        }
        android.view.View view = window.peekDecorView();
        if (view == null) {
            return;
        }
        androidx.activity.ComponentActivity$Api19Impl.cancelPendingInputEvents(view);
    }
}
