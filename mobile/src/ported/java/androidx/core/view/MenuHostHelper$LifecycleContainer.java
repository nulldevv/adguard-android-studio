package androidx.core.view;

/** MenuHostHelper.java */
class MenuHostHelper$LifecycleContainer {
    final androidx.lifecycle.Lifecycle mLifecycle;
    private androidx.lifecycle.LifecycleEventObserver mObserver;

    public MenuHostHelper$LifecycleContainer(androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver) {
        this.mLifecycle = lifecycle;
        this.mObserver = lifecycleEventObserver;
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) lifecycleEventObserver);
    }

    public void clearObservers() {
        androidx.lifecycle.Lifecycle lifecycle = this.mLifecycle;
        androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver = this.mObserver;
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) lifecycleEventObserver);
        this.mObserver = null;
    }
}
