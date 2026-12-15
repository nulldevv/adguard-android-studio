package androidx.lifecycle;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData$ObserverWrapper;

/** LiveData.java */
class LiveData$LifecycleBoundObserver extends LiveData$ObserverWrapper implements LifecycleEventObserver {
    final LifecycleOwner mOwner;
    final LiveData this$0;

    public LiveData$LifecycleBoundObserver(LiveData this$0, LifecycleOwner mOwner, Observer observer) {
        super(this$0, observer);
        this.this$0 = this$0;
        this.mOwner = mOwner;
    }

    public void detachObserver() {
        this.mOwner.getLifecycle().removeObserver(this);
    }

    public boolean isAttachedTo(LifecycleOwner lifecycleOwner) {
        boolean flag = this.mOwner == lifecycleOwner;

        return flag;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event event) {
        Lifecycle$State lifecycle = this.mOwner.getLifecycle().getCurrentState();
        if (lifecycle == Lifecycle$State.DESTROYED) {
            this.this$0.removeObserver(super.mObserver);
        } else {
            Lifecycle$State state = null;

            while (state != lifecycle) {
                this.activeStateChanged(this.shouldBeActive());
                Lifecycle$State lifecycle2 = this.mOwner.getLifecycle().getCurrentState();
                state = lifecycle;
                lifecycle = lifecycle2;
            }
        }
    }

    public boolean shouldBeActive() {
        return this.mOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle$State.STARTED);
    }
}
