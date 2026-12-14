package androidx.work.impl.constraints.trackers;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final java.util.List e;
    public final androidx.work.impl.constraints.trackers.ConstraintTracker i;

    public a(java.util.List list, androidx.work.impl.constraints.trackers.ConstraintTracker constraintTracker) {
        this.e = list;
        this.i = constraintTracker;
    }

    public final void run() {
        java.util.List list = this.e;
        androidx.work.impl.constraints.trackers.ConstraintTracker constraintTracker = this.i;
        androidx.work.impl.constraints.trackers.ConstraintTracker.a(list, constraintTracker);
    }
}
