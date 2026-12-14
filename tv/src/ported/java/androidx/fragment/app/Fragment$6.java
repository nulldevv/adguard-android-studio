package androidx.fragment.app;

/** Fragment.java */
class Fragment$6 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.fragment.app.Fragment this$0;

    public Fragment$6(androidx.fragment.app.Fragment fragment) {
        this.this$0 = fragment;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_STOP;
        if (event != event2) {
            return;
        }
        androidx.fragment.app.Fragment fragment = this.this$0;
        android.view.View view = fragment.mView;
        if (view == null) {
            return;
        }
        androidx.fragment.app.Fragment$Api19Impl.cancelPendingInputEvents(view);
    }
}
