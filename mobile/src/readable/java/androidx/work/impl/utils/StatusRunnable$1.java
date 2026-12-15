package androidx.work.impl.utils;

import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import java.util.List;

/** StatusRunnable.java */
class StatusRunnable$1 extends StatusRunnable {
    final List val$ids;
    final WorkManagerImpl val$workManager;

    public StatusRunnable$1(WorkManagerImpl val$workManager, List val$ids) {
        this.val$workManager = val$workManager;
        this.val$ids = val$ids;
    }

    public List runInternal() {
        List workDatabase = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForIds(this.val$ids);
        return (List)WorkSpec.WORK_INFO_MAPPER.apply(workDatabase);
    }
}
