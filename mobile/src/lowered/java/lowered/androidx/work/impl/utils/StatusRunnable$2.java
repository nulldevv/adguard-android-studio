package lowered.androidx.work.impl.utils;

/** androidx.work.impl.utils.StatusRunnable$2 */
public final class StatusRunnable$2 {
    /** Ljava/util/UUID; */
    public Object val$id;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object val$workManager;

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Ljava/util/UUID;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.utils.StatusRunnable$2) self).val$workManager = arg1;
        ((api.androidx.work.impl.utils.StatusRunnable$2) self).val$id = arg2;
        ((api.androidx.work.impl.utils.StatusRunnable) self).$init();
        return;
    }

    /** runInternal()Landroidx/work/WorkInfo; */
    public static Object runInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.StatusRunnable$2) self).val$workManager;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                    o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
                    o1 = ((api.androidx.work.impl.utils.StatusRunnable$2) self).val$id;
                    o1 = ((api.java.util.UUID) o1).$toString();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getWorkStatusPojoForId(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).toWorkInfo();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** runInternal()Ljava/lang/Object; */
    public static Object runInternal$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.utils.StatusRunnable$2) self).runInternal();
        return o0;
    }
}
