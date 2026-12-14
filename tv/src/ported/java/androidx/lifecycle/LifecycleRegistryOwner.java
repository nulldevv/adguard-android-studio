package androidx.lifecycle;

/** LifecycleRegistryOwner.java */
public interface LifecycleRegistryOwner extends androidx.lifecycle.LifecycleOwner {
    default androidx.lifecycle.Lifecycle getLifecycle() {
        androidx.lifecycle.LifecycleRegistry lifecycleRegistry = this.getLifecycleTyped();
        return lifecycleRegistry;
    }

    androidx.lifecycle.LifecycleRegistry getLifecycleTyped();
}
