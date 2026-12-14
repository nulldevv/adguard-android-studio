package androidx.work.impl.workers;

/** ConstraintTrackingWorker.kt */
public final class ConstraintTrackingWorkerKt {
    public static final String ARGUMENT_CLASS_NAME = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";
    private static final String TAG;

    private ConstraintTrackingWorkerKt() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("ConstraintTrkngWrkr");
        kotlin.jvm.internal.p.f((Object) text, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        TAG = text;
    }

    public static final String access$getTAG$p() {
        return androidx.work.impl.workers.ConstraintTrackingWorkerKt.TAG;
    }

    public static final boolean access$setFailed(androidx.work.impl.utils.futures.SettableFuture settableFuture) {
        return androidx.work.impl.workers.ConstraintTrackingWorkerKt.setFailed(settableFuture);
    }

    public static final boolean access$setRetry(androidx.work.impl.utils.futures.SettableFuture settableFuture) {
        return androidx.work.impl.workers.ConstraintTrackingWorkerKt.setRetry(settableFuture);
    }

    private static final boolean setFailed(androidx.work.impl.utils.futures.SettableFuture settableFuture) {
        androidx.work.ListenableWorker$Result result = androidx.work.ListenableWorker$Result.failure();
        return settableFuture.set((Object) result);
    }

    private static final boolean setRetry(androidx.work.impl.utils.futures.SettableFuture settableFuture) {
        androidx.work.ListenableWorker$Result result = androidx.work.ListenableWorker$Result.retry();
        return settableFuture.set((Object) result);
    }
}
