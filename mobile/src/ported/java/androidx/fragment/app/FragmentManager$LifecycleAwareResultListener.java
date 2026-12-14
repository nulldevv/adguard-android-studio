package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$LifecycleAwareResultListener implements androidx.fragment.app.FragmentResultListener {
    private final androidx.lifecycle.Lifecycle mLifecycle;
    private final androidx.fragment.app.FragmentResultListener mListener;
    private final androidx.lifecycle.LifecycleEventObserver mObserver;

    public FragmentManager$LifecycleAwareResultListener(androidx.lifecycle.Lifecycle lifecycle, androidx.fragment.app.FragmentResultListener fragmentResultListener, androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver) {
        this.mLifecycle = lifecycle;
        this.mListener = fragmentResultListener;
        this.mObserver = lifecycleEventObserver;
    }

    public boolean isAtLeast(androidx.lifecycle.Lifecycle$State state) {
        androidx.lifecycle.Lifecycle lifecycle = this.mLifecycle;
        androidx.lifecycle.Lifecycle$State state2 = lifecycle.getCurrentState();
        return state2.isAtLeast(state);
    }

    public void onFragmentResult(String text, android.os.Bundle bundle) {
        androidx.fragment.app.FragmentResultListener fragmentResultListener = this.mListener;
        fragmentResultListener.onFragmentResult(text, bundle);
    }

    public void removeObserver() {
        androidx.lifecycle.Lifecycle lifecycle = this.mLifecycle;
        androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver = this.mObserver;
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) lifecycleEventObserver);
    }
}
