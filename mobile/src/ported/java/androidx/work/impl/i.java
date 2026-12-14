package androidx.work.impl;

/** R8$$SyntheticClass */
public final class i implements Runnable {
    public final androidx.work.impl.WorkManagerImpl e;
    public final String i;
    public final androidx.work.impl.OperationImpl j;
    public final t7.a k;
    public final androidx.work.WorkRequest l;

    public i(androidx.work.impl.WorkManagerImpl workManagerImpl, String text, androidx.work.impl.OperationImpl operationImpl, t7.a item, androidx.work.WorkRequest workRequest) {
        this.e = workManagerImpl;
        this.i = text;
        this.j = operationImpl;
        this.k = item;
        this.l = workRequest;
    }

    public final void run() {
        androidx.work.impl.WorkManagerImpl workManagerImpl = this.e;
        String text = this.i;
        androidx.work.impl.OperationImpl operationImpl = this.j;
        t7.a item = this.k;
        androidx.work.WorkRequest workRequest = this.l;
        androidx.work.impl.WorkerUpdater.a(workManagerImpl, text, operationImpl, item, workRequest);
    }
}
