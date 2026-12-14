package androidx.work.impl.background.greedy;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.work.impl.background.greedy.TimeLimiter e;
    public final androidx.work.impl.StartStopToken i;

    public a(androidx.work.impl.background.greedy.TimeLimiter timeLimiter, androidx.work.impl.StartStopToken startStopToken) {
        this.e = timeLimiter;
        this.i = startStopToken;
    }

    public final void run() {
        androidx.work.impl.background.greedy.TimeLimiter timeLimiter = this.e;
        androidx.work.impl.StartStopToken startStopToken = this.i;
        androidx.work.impl.background.greedy.TimeLimiter.a(timeLimiter, startStopToken);
    }
}
