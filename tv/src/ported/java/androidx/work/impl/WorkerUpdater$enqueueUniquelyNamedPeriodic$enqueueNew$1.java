package androidx.work.impl;

/** WorkerUpdater.kt */
final class WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1 extends kotlin.jvm.internal.r implements B6.a {
    final String $name;
    final androidx.work.impl.OperationImpl $operation;
    final androidx.work.impl.WorkManagerImpl $this_enqueueUniquelyNamedPeriodic;
    final androidx.work.WorkRequest $workRequest;

    public WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1(androidx.work.WorkRequest workRequest, androidx.work.impl.WorkManagerImpl workManagerImpl, String text, androidx.work.impl.OperationImpl operationImpl) {
        super(0);
        this.$workRequest = workRequest;
        this.$this_enqueueUniquelyNamedPeriodic = workManagerImpl;
        this.$name = text;
        this.$operation = operationImpl;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.work.WorkRequest workRequest = this.$workRequest;
        java.util.List list = n6.q.e((Object) workRequest);
        androidx.work.impl.WorkManagerImpl workManagerImpl = this.$this_enqueueUniquelyNamedPeriodic;
        String text = this.$name;
        androidx.work.ExistingWorkPolicy existingWorkPolicy = androidx.work.ExistingWorkPolicy.KEEP;
        androidx.work.impl.WorkContinuationImpl workContinuationImpl = new androidx.work.impl.WorkContinuationImpl(workManagerImpl, text, existingWorkPolicy, list);
        androidx.work.impl.OperationImpl operationImpl = this.$operation;
        androidx.work.impl.utils.EnqueueRunnable enqueueRunnable = new androidx.work.impl.utils.EnqueueRunnable(workContinuationImpl, operationImpl);
        enqueueRunnable.run();
    }
}
