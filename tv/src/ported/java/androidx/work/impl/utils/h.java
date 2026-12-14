package androidx.work.impl.utils;

/** R8$$SyntheticClass */
public final class h implements Runnable {
    public final androidx.work.impl.utils.WorkForegroundRunnable e;
    public final androidx.work.impl.utils.futures.SettableFuture i;

    public h(androidx.work.impl.utils.WorkForegroundRunnable workForegroundRunnable, androidx.work.impl.utils.futures.SettableFuture settableFuture) {
        this.e = workForegroundRunnable;
        this.i = settableFuture;
    }

    public final void run() {
        androidx.work.impl.utils.WorkForegroundRunnable workForegroundRunnable = this.e;
        androidx.work.impl.utils.futures.SettableFuture settableFuture = this.i;
        androidx.work.impl.utils.WorkForegroundRunnable.a(workForegroundRunnable, settableFuture);
    }
}
