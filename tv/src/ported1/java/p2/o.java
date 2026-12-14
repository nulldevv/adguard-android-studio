package p2;

/** R8$$SyntheticClass */
public final class o implements p2.G {
    public final java.lang.ref.WeakReference a;
    public final java.util.concurrent.ScheduledFuture b;

    public o(java.lang.ref.WeakReference weakReference, java.util.concurrent.ScheduledFuture scheduledFuture) {
        this.a = weakReference;
        this.b = scheduledFuture;
    }

    public final void cancel() {
        java.lang.ref.WeakReference weakReference = this.a;
        java.util.concurrent.ScheduledFuture scheduledFuture = this.b;
        p2.p.a(weakReference, scheduledFuture);
    }
}
