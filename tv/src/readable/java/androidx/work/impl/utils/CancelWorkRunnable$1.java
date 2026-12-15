package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import java.util.UUID;

/** CancelWorkRunnable.java */
class CancelWorkRunnable$1 extends CancelWorkRunnable {
    final UUID val$id;
    final WorkManagerImpl val$workManagerImpl;

    public CancelWorkRunnable$1(WorkManagerImpl val$workManagerImpl, UUID val$id) {
        this.val$workManagerImpl = val$workManagerImpl;
        this.val$id = val$id;
    }

    public void runInternal() {
        WorkDatabase workDatabase = this.val$workManagerImpl.getWorkDatabase();
        workDatabase.beginTransaction();

        try {
            this.cancel(this.val$workManagerImpl, this.val$id.toString());
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
        }

        this.reschedulePendingWorkers(this.val$workManagerImpl);
    }
}
