package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$ReportFullyDrawnExecutorApi1 implements androidx.activity.ComponentActivity$ReportFullyDrawnExecutor {
    final android.os.Handler mHandler;

    public ComponentActivity$ReportFullyDrawnExecutorApi1() {
        android.os.Handler handler = this.createHandler();
        this.mHandler = handler;
    }

    private android.os.Handler createHandler() {
        android.os.Looper looper = android.os.Looper.myLooper();
        if (looper != null) {
            return new android.os.Handler(looper);
        }
        android.os.Looper looper2 = android.os.Looper.getMainLooper();
        return new android.os.Handler(looper2);
    }

    public void activityDestroyed() {

    }

    public void execute(Runnable runnable) {
        android.os.Handler handler = this.mHandler;
        handler.postAtFrontOfQueue(runnable);
    }

    public void viewCreated(android.view.View view) {

    }
}
