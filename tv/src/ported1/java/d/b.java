package d;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final X7.n0 e;

    public b(X7.n0 item) {
        this.e = item;
    }

    public final void run() {
        X7.n0 item = this.e;
        androidx.work.impl.workers.ConstraintTrackingWorker.a(item);
    }
}
