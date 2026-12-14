package androidx.work.impl;

/** WorkLauncher.kt */
public final class WorkLauncherImpl implements androidx.work.impl.WorkLauncher {
    private final androidx.work.impl.Processor processor;
    private final androidx.work.impl.utils.taskexecutor.TaskExecutor workTaskExecutor;

    public WorkLauncherImpl(androidx.work.impl.Processor processor, androidx.work.impl.utils.taskexecutor.TaskExecutor workTaskExecutor) {
        kotlin.jvm.internal.p.f((Object) processor, "processor");
        kotlin.jvm.internal.p.f((Object) workTaskExecutor, "workTaskExecutor");
        this.processor = processor;
        this.workTaskExecutor = workTaskExecutor;
    }

    public final androidx.work.impl.Processor getProcessor() {
        return this.processor;
    }

    public final androidx.work.impl.utils.taskexecutor.TaskExecutor getWorkTaskExecutor() {
        return this.workTaskExecutor;
    }

    public void startWork(androidx.work.impl.StartStopToken workSpecId, androidx.work.WorkerParameters$RuntimeExtras runtimeExtras) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        androidx.work.impl.Processor processor2 = this.processor;
        androidx.work.impl.utils.StartWorkRunnable startWorkRunnable = new androidx.work.impl.utils.StartWorkRunnable(processor2, workSpecId, runtimeExtras);
        androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = this.workTaskExecutor;
        taskExecutor.executeOnTaskThread((Runnable) startWorkRunnable);
    }

    public void stopWork(androidx.work.impl.StartStopToken workSpecId, int value) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = this.workTaskExecutor;
        androidx.work.impl.Processor processor2 = this.processor;
        androidx.work.impl.utils.StopWorkRunnable stopWorkRunnable = new androidx.work.impl.utils.StopWorkRunnable(processor2, workSpecId, false, value);
        taskExecutor.executeOnTaskThread((Runnable) stopWorkRunnable);
    }
}
