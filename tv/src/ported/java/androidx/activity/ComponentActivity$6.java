package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$6 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.activity.ComponentActivity this$0;

    public ComponentActivity$6(androidx.activity.ComponentActivity componentActivity) {
        this.this$0 = componentActivity;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        if (event != event2) {
            return;
        }
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            return;
        }
        androidx.activity.ComponentActivity componentActivity = this.this$0;
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = androidx.activity.ComponentActivity.access$100(componentActivity);
        androidx.activity.ComponentActivity componentActivity2 = (androidx.activity.ComponentActivity) lifecycleOwner;
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher = androidx.activity.ComponentActivity$Api33Impl.getOnBackInvokedDispatcher((android.app.Activity) componentActivity2);
        onBackPressedDispatcher.setOnBackInvokedDispatcher(onBackInvokedDispatcher);
    }
}
