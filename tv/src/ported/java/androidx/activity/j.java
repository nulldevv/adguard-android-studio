package androidx.activity;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final androidx.activity.FullyDrawnReporter e;

    public j(androidx.activity.FullyDrawnReporter fullyDrawnReporter) {
        this.e = fullyDrawnReporter;
    }

    public final void run() {
        androidx.activity.FullyDrawnReporter fullyDrawnReporter = this.e;
        androidx.activity.FullyDrawnReporter.a(fullyDrawnReporter);
    }
}
