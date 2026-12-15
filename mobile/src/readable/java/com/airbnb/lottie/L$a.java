package com.airbnb.lottie;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/** LottieTask.java */
public class L$a extends FutureTask {
    public final L e;

    public L$a(L value, Callable callable) {
        super(callable);
        this.e = value;
    }

    public void done() {
        if (!this.isCancelled()) {
            Object value;
            try {
                L.b(this.e, (J)this.get());
                return;
            } catch (InterruptedException interruptedException) {
                value = interruptedException;
            } catch (ExecutionException executionException) {
                value = executionException;
            }

            L.b(this.e, new J((Throwable)value));
        }
    }
}
