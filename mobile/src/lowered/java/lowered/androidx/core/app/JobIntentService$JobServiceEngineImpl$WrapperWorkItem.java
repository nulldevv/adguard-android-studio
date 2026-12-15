package lowered.androidx.core.app;

/** JobIntentService.java (androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) */
public final class JobIntentService$JobServiceEngineImpl$WrapperWorkItem {
    /** Landroid/app/job/JobWorkItem; */
    public Object mJobWork;
    /** Landroidx/core/app/JobIntentService$JobServiceEngineImpl; */
    public Object this$0;

    /** <init>(Landroidx/core/app/JobIntentService$JobServiceEngineImpl;Landroid/app/job/JobWorkItem;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) self).mJobWork = arg2;
        return;
    }

    /** complete()V */
    public static void complete(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) self).this$0;
                    o0 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) o0).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) self).this$0;
                        o1 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) o1).mParams;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) self).mJobWork;
                        ((api.android.app.job.JobParameters) o1).completeWork(o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) self).mJobWork;
        o0 = ((api.android.app.job.JobWorkItem) o0).getIntent();
        return o0;
    }
}
