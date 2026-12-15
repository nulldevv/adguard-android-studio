package androidx.work.impl.utils;

import androidx.work.WorkInfo;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec$WorkInfoPojo;
import java.util.UUID;

/** StatusRunnable.java */
class StatusRunnable$2 extends StatusRunnable {
    final UUID val$id;
    final WorkManagerImpl val$workManager;

    public StatusRunnable$2(WorkManagerImpl val$workManager, UUID val$id) {
        this.val$workManager = val$workManager;
        this.val$id = val$id;
    }

    public WorkInfo runInternal() {
        WorkSpec$WorkInfoPojo workDatabase = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForId(this.val$id.toString());
        WorkInfo workInfo;
        if (workDatabase != null) {
            workInfo = workDatabase.toWorkInfo();
        } else {
            workInfo = null;
        }

        return workInfo;
    }

}
