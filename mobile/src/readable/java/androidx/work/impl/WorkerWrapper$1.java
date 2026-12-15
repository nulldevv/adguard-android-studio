package androidx.work.impl;

import a6.a;
import androidx.work.Logger;
import androidx.work.impl.WorkerWrapper;

/** WorkerWrapper.java */
class WorkerWrapper$1 implements Runnable {
    final WorkerWrapper this$0;
    final a val$runExpedited;

    public WorkerWrapper$1(WorkerWrapper workerWrapper, a a3) {
        this.this$0 = workerWrapper;
        this.val$runExpedited = a3;
    }

    public void run() {
        if (this.this$0.mWorkerResultFuture.isCancelled()) {
            return;
        }
        try {
            this.val$runExpedited.get();
            Object object = Logger.get();
            String string2 = WorkerWrapper.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting work for ");
            stringBuilder.append(this.this$0.mWorkSpec.workerClassName);
            ((Logger)object).debug(string2, stringBuilder.toString());
            object = this.this$0;
            ((WorkerWrapper)object).mWorkerResultFuture.setFuture(((WorkerWrapper)object).mWorker.startWork());
        }
        catch (Throwable throwable) {
            this.this$0.mWorkerResultFuture.setException(throwable);
        }
    }
}
