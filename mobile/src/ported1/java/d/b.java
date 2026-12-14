package d;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final P8.n0 e;

    public b(P8.n0 item) {
        this.e = item;
    }

    public final void run() {
        P8.n0 item = this.e;
        androidx.work.impl.workers.ConstraintTrackingWorker.a(item);
    }
}
