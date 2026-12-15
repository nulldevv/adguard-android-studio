package androidx.work.impl.utils;

import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import java.util.List;

/** StatusRunnable.java */
class StatusRunnable$4 extends StatusRunnable {
    final String val$name;
    final WorkManagerImpl val$workManager;

    public StatusRunnable$4(WorkManagerImpl val$workManager, String val$name) {
        this.val$workManager = val$workManager;
        this.val$name = val$name;
    }

    public List runInternal() {
        List workDatabase = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForName(this.val$name);
        return (List)WorkSpec.WORK_INFO_MAPPER.apply(workDatabase);
    }
}
