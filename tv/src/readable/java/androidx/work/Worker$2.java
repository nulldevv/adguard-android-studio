package androidx.work;

import androidx.work.ForegroundInfo;
import androidx.work.Worker;
import androidx.work.impl.utils.futures.SettableFuture;

/** Worker.java */
class Worker$2 implements Runnable {
    final Worker this$0;
    final SettableFuture val$future;

    public Worker$2(Worker worker, SettableFuture settableFuture) {
        this.this$0 = worker;
        this.val$future = settableFuture;
    }

    public void run() {
        try {
            ForegroundInfo foregroundInfo = this.this$0.getForegroundInfo();
            this.val$future.set((Object)foregroundInfo);
        }
        catch (Throwable throwable) {
            this.val$future.setException(throwable);
        }
    }
}
