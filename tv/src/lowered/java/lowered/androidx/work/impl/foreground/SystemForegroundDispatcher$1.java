package lowered.androidx.work.impl.foreground;

/** SystemForegroundDispatcher.java (androidx.work.impl.foreground.SystemForegroundDispatcher$1) */
public final class SystemForegroundDispatcher$1 {
    /** Landroidx/work/impl/foreground/SystemForegroundDispatcher; */
    public Object this$0;
    public String val$workSpecId;

    /** <init>(Landroidx/work/impl/foreground/SystemForegroundDispatcher;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).this$0 = arg1;
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).val$workSpecId = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).this$0;
                    o0 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.access$000(o0);
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getProcessor();
                    o1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).val$workSpecId;
                    o0 = ((api.androidx.work.impl.Processor) o0).getRunningWorkSpec(o1);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) o0).hasConstraints();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).this$0;
                    o1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) o1).mLock;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        o2 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).this$0;
                        o2 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) o2).mWorkSpecById;
                        o3 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o0);
                        ((api.java.util.Map) o2).put(o3, o0);
                        o2 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).this$0;
                        o3 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) o2).mConstraintsTracker;
                        o2 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.access$100(o2);
                        o2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o2).getTaskCoroutineDispatcher();
                        o4 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).this$0;
                        o2 = api.androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen(o3, o0, o2, o4);
                        o3 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) self).this$0;
                        o3 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) o3).mTrackedWorkSpecs;
                        o0 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o0);
                        ((api.java.util.Map) o3).put(o0, o2);
                        bridge.Runtime.unlock(o1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    throw (Throwable) o0;
                case 6:
                    return;
            }
        }
    }
}
