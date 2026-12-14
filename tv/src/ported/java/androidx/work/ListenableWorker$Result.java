package androidx.work;

/** ListenableWorker.java */
public abstract class ListenableWorker$Result {
    public ListenableWorker$Result() {}

    public static androidx.work.ListenableWorker$Result failure() {
        androidx.work.ListenableWorker$Result$Failure failure = new androidx.work.ListenableWorker$Result$Failure();
        return failure;
    }

    public static androidx.work.ListenableWorker$Result failure(androidx.work.Data data) {
        androidx.work.ListenableWorker$Result$Failure failure = new androidx.work.ListenableWorker$Result$Failure(data);
        return failure;
    }

    public static androidx.work.ListenableWorker$Result retry() {
        androidx.work.ListenableWorker$Result$Retry retry = new androidx.work.ListenableWorker$Result$Retry();
        return retry;
    }

    public static androidx.work.ListenableWorker$Result success() {
        androidx.work.ListenableWorker$Result$Success success = new androidx.work.ListenableWorker$Result$Success();
        return success;
    }

    public static androidx.work.ListenableWorker$Result success(androidx.work.Data data) {
        androidx.work.ListenableWorker$Result$Success success = new androidx.work.ListenableWorker$Result$Success(data);
        return success;
    }

    public abstract androidx.work.Data getOutputData();
}
