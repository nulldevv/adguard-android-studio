package androidx.viewpager2.adapter;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$5 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.viewpager2.adapter.FragmentStateAdapter this$0;
    final android.os.Handler val$handler;
    final Runnable val$runnable;

    public FragmentStateAdapter$5(androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter, android.os.Handler handler, Runnable runnable) {
        this.this$0 = fragmentStateAdapter;
        this.val$handler = handler;
        this.val$runnable = runnable;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        if (event != event2) {
            return;
        }
        android.os.Handler handler = this.val$handler;
        Runnable runnable = this.val$runnable;
        handler.removeCallbacks(runnable);
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
    }
}
