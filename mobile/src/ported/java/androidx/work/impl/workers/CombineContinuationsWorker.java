package androidx.work.impl.workers;

/** CombineContinuationsWorker.kt */
public final class CombineContinuationsWorker extends androidx.work.Worker {
    public CombineContinuationsWorker(android.content.Context context, androidx.work.WorkerParameters workerParams) {
        super(context, workerParams);
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) workerParams, "workerParams");
    }

    public androidx.work.ListenableWorker$Result doWork() {
        androidx.work.Data data = this.getInputData();
        androidx.work.ListenableWorker$Result result = androidx.work.ListenableWorker$Result.success(data);
        kotlin.jvm.internal.p.f((Object) result, "success(inputData)");
        return result;
    }
}
