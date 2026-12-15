package androidx.work.impl.utils;

import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import java.util.List;

/** StatusRunnable.java */
class StatusRunnable$3 extends StatusRunnable {
    final String val$tag;
    final WorkManagerImpl val$workManager;

    public StatusRunnable$3(WorkManagerImpl val$workManager, String val$tag) {
        this.val$workManager = val$workManager;
        this.val$tag = val$tag;
    }

    public List runInternal() {
        List workDatabase = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForTag(this.val$tag);
        return (List)WorkSpec.WORK_INFO_MAPPER.apply(workDatabase);
    }
}
