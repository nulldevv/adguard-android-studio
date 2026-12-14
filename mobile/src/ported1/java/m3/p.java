package m3;

/** R8$$SyntheticClass */
public final class p implements m3.H {
    public final java.lang.ref.WeakReference a;
    public final java.util.concurrent.ScheduledFuture b;

    public p(java.lang.ref.WeakReference weakReference, java.util.concurrent.ScheduledFuture scheduledFuture) {
        this.a = weakReference;
        this.b = scheduledFuture;
    }

    public final void cancel() {
        java.lang.ref.WeakReference weakReference = this.a;
        java.util.concurrent.ScheduledFuture scheduledFuture = this.b;
        m3.q.a(weakReference, scheduledFuture);
    }
}
