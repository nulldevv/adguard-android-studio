package d;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.work.impl.workers.ConstraintTrackingWorker e;
    public final W4.a i;

    public c(androidx.work.impl.workers.ConstraintTrackingWorker constraintTrackingWorker, W4.a item) {
        this.e = constraintTrackingWorker;
        this.i = item;
    }

    public final void run() {
        androidx.work.impl.workers.ConstraintTrackingWorker constraintTrackingWorker = this.e;
        W4.a item = this.i;
        androidx.work.impl.workers.ConstraintTrackingWorker.c(constraintTrackingWorker, item);
    }
}
