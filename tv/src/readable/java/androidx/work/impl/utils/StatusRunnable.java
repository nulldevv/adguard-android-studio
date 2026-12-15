package androidx.work.impl.utils;

import W4.a;
import androidx.work.WorkQuery;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.StatusRunnable$1;
import androidx.work.impl.utils.StatusRunnable$2;
import androidx.work.impl.utils.StatusRunnable$3;
import androidx.work.impl.utils.StatusRunnable$4;
import androidx.work.impl.utils.StatusRunnable$5;
import androidx.work.impl.utils.futures.SettableFuture;
import java.util.List;
import java.util.UUID;

public abstract class StatusRunnable implements Runnable {
    private final SettableFuture mFuture = SettableFuture.create();

    public static StatusRunnable forStringIds(WorkManagerImpl workManagerImpl, List list) {
        return new StatusRunnable$1(workManagerImpl, list);
    }

    public static StatusRunnable forTag(WorkManagerImpl workManagerImpl, String string2) {
        return new StatusRunnable$3(workManagerImpl, string2);
    }

    public static StatusRunnable forUUID(WorkManagerImpl workManagerImpl, UUID uUID) {
        return new StatusRunnable$2(workManagerImpl, uUID);
    }

    public static StatusRunnable forUniqueWork(WorkManagerImpl workManagerImpl, String string2) {
        return new StatusRunnable$4(workManagerImpl, string2);
    }

    public static StatusRunnable forWorkQuerySpec(WorkManagerImpl workManagerImpl, WorkQuery workQuery) {
        return new StatusRunnable$5(workManagerImpl, workQuery);
    }

    public a getFuture() {
        return this.mFuture;
    }

    public void run() {
        try {
            Object object = this.runInternal();
            this.mFuture.set(object);
        }
        catch (Throwable throwable) {
            this.mFuture.setException(throwable);
        }
    }

    public abstract Object runInternal();
}
