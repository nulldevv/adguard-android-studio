package androidx.work.impl;

import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.PreferenceUtils;
import androidx.work.impl.utils.futures.SettableFuture;

/** WorkManagerImpl.java */
class WorkManagerImpl$1 implements Runnable {
    final WorkManagerImpl this$0;
    final SettableFuture val$future;
    final PreferenceUtils val$preferenceUtils;

    public WorkManagerImpl$1(WorkManagerImpl workManagerImpl, SettableFuture settableFuture, PreferenceUtils preferenceUtils) {
        this.this$0 = workManagerImpl;
        this.val$future = settableFuture;
        this.val$preferenceUtils = preferenceUtils;
    }

    public void run() {
        try {
            this.val$future.set((Object)this.val$preferenceUtils.getLastCancelAllTimeMillis());
        }
        catch (Throwable throwable) {
            this.val$future.setException(throwable);
        }
    }
}
