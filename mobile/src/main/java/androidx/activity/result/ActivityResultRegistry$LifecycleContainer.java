package androidx.activity.result;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import java.util.ArrayList;

/** ActivityResultRegistry.java */
class ActivityResultRegistry$LifecycleContainer {
    final Lifecycle mLifecycle;
    private final ArrayList mObservers;

    public ActivityResultRegistry$LifecycleContainer(Lifecycle mLifecycle) {
        this.mLifecycle = mLifecycle;
        this.mObservers = new ArrayList();
    }

    public void addObserver(LifecycleEventObserver lifecycleEventObserver) {
        this.mLifecycle.addObserver(lifecycleEventObserver);
        this.mObservers.add(lifecycleEventObserver);
    }

    public void clearObservers() {
        for (Object elementOfvar1 : this.mObservers) {
            LifecycleEventObserver lifecycleEventObserver = (LifecycleEventObserver) elementOfvar1;
            this.mLifecycle.removeObserver(lifecycleEventObserver);
        }

        this.mObservers.clear();
    }
}
