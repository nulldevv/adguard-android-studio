package androidx.room;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.room.InvalidationTracker e;

    public c(androidx.room.InvalidationTracker invalidationTracker) {
        this.e = invalidationTracker;
    }

    public final void run() {
        androidx.room.InvalidationTracker invalidationTracker = this.e;
        invalidationTracker.onAutoCloseCallback$room_runtime_release();
    }
}
