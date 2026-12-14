package lowered.androidx.work.impl.utils;

/** androidx.work.impl.utils.StatusRunnable$5 */
public final class StatusRunnable$5 {
    /** Landroidx/work/WorkQuery; */
    public Object val$querySpec;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object val$workManager;

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Landroidx/work/WorkQuery;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.utils.StatusRunnable$5) self).val$workManager = arg1;
        ((api.androidx.work.impl.utils.StatusRunnable$5) self).val$querySpec = arg2;
        ((api.androidx.work.impl.utils.StatusRunnable) self).$init();
        return;
    }

    /** runInternal()Ljava/lang/Object; */
    public static Object runInternal(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.utils.StatusRunnable$5) self).runInternal();
        return o0;
    }

    /** runInternal()Ljava/util/List; */
    public static Object runInternal$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.utils.StatusRunnable$5) self).val$workManager;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).rawWorkInfoDao();
        o1 = ((api.androidx.work.impl.utils.StatusRunnable$5) self).val$querySpec;
        o1 = api.androidx.work.impl.utils.RawQueries.toRawQuery(o1);
        o0 = ((api.androidx.work.impl.model.RawWorkInfoDao) o0).getWorkInfoPojos(o1);
        o1 = api.androidx.work.impl.model.WorkSpec.WORK_INFO_MAPPER;
        o0 = ((api.androidx.arch.core.util.Function) o1).apply(o0);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }
}
