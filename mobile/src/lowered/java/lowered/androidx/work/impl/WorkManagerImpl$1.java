package lowered.androidx.work.impl;

/** androidx.work.impl.WorkManagerImpl$1 */
public final class WorkManagerImpl$1 {
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object this$0;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object val$future;
    /** Landroidx/work/impl/utils/PreferenceUtils; */
    public Object val$preferenceUtils;

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Landroidx/work/impl/utils/futures/SettableFuture;Landroidx/work/impl/utils/PreferenceUtils;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.work.impl.WorkManagerImpl$1) self).this$0 = arg1;
        ((api.androidx.work.impl.WorkManagerImpl$1) self).val$future = arg2;
        ((api.androidx.work.impl.WorkManagerImpl$1) self).val$preferenceUtils = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.impl.WorkManagerImpl$1) self).val$future;
                        o1 = ((api.androidx.work.impl.WorkManagerImpl$1) self).val$preferenceUtils;
                        l1 = ((api.androidx.work.impl.utils.PreferenceUtils) o1).getLastCancelAllTimeMillis();
                        o1 = api.java.lang.Long.valueOf(l1);
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o0).set(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.impl.WorkManagerImpl$1) self).val$future;
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setException(o0);
                case 3:
                    return;
            }
        }
    }
}
