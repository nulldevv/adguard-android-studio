package androidx.work.impl;

/** R8$$SyntheticClass */
public final class h implements Runnable {
    public final androidx.work.impl.utils.futures.SettableFuture e;
    public final androidx.work.impl.WorkManagerImpl i;
    public final androidx.work.WorkRequest j;

    public h(androidx.work.impl.utils.futures.SettableFuture settableFuture, androidx.work.impl.WorkManagerImpl workManagerImpl, androidx.work.WorkRequest workRequest) {
        this.e = settableFuture;
        this.i = workManagerImpl;
        this.j = workRequest;
    }

    public final void run() {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = this.e;
        androidx.work.impl.WorkManagerImpl workManagerImpl = this.i;
        androidx.work.WorkRequest workRequest = this.j;
        androidx.work.impl.WorkerUpdater.b(settableFuture, workManagerImpl, workRequest);
    }
}
