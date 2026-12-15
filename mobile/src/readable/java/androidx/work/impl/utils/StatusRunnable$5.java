package androidx.work.impl.utils;

import androidx.work.WorkQuery;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import java.util.List;

/** StatusRunnable.java */
class StatusRunnable$5 extends StatusRunnable {
    final WorkQuery val$querySpec;
    final WorkManagerImpl val$workManager;

    public StatusRunnable$5(WorkManagerImpl val$workManager, WorkQuery val$querySpec) {
        this.val$workManager = val$workManager;
        this.val$querySpec = val$querySpec;
    }

    public List runInternal() {
        List workDatabase = this.val$workManager.getWorkDatabase().rawWorkInfoDao().getWorkInfoPojos(RawQueries.toRawQuery(this.val$querySpec));
        return (List)WorkSpec.WORK_INFO_MAPPER.apply(workDatabase);
    }
}
