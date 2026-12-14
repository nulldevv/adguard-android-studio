package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$ReportFullyDrawnExecutorApi16Impl implements androidx.activity.ComponentActivity$ReportFullyDrawnExecutor, android.view.ViewTreeObserver.OnDrawListener, Runnable {
    final long mEndWatchTimeMillis;
    boolean mOnDrawScheduled;
    Runnable mRunnable;
    final androidx.activity.ComponentActivity this$0;

    public ComponentActivity$ReportFullyDrawnExecutorApi16Impl(androidx.activity.ComponentActivity componentActivity) {
        this.this$0 = componentActivity;
        long value = android.os.SystemClock.uptimeMillis();
        long value2 = (value + 10000L);
        this.mEndWatchTimeMillis = value2;
        this.mOnDrawScheduled = false;
    }

    public static void a(androidx.activity.ComponentActivity$ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl) {
        reportFullyDrawnExecutorApi16Impl.lambda$execute$0();
    }

    private void lambda$execute$0() {
        Runnable runnable = this.mRunnable;
        if (runnable == null) {
            return;
        }
        runnable.run();
        this.mRunnable = null;
    }

    public void activityDestroyed() {
        androidx.activity.ComponentActivity componentActivity = this.this$0;
        android.view.Window window = ((android.app.Activity) componentActivity).getWindow();
        android.view.View view = window.getDecorView();
        view.removeCallbacks((Runnable) this);
        androidx.activity.ComponentActivity componentActivity2 = this.this$0;
        android.view.Window window2 = ((android.app.Activity) componentActivity2).getWindow();
        android.view.View view2 = window2.getDecorView();
        android.view.ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        viewTreeObserver.removeOnDrawListener((android.view.ViewTreeObserver.OnDrawListener) this);
    }

    public void execute(Runnable runnable) {
        this.mRunnable = runnable;
        androidx.activity.ComponentActivity componentActivity = this.this$0;
        android.view.Window window = ((android.app.Activity) componentActivity).getWindow();
        android.view.View view = window.getDecorView();
        boolean flag = this.mOnDrawScheduled;
        if (!flag) {
            androidx.activity.e item = new androidx.activity.e(this);
            view.postOnAnimation((Runnable) item);
            return;
        }
        android.os.Looper looper = android.os.Looper.myLooper();
        android.os.Looper looper2 = android.os.Looper.getMainLooper();
        if (looper != looper2) {
            view.postInvalidate();
            return;
        }
        view.invalidate();
    }

    public void onDraw() {
        Runnable runnable = this.mRunnable;
        if (runnable == null) {
            long value = android.os.SystemClock.uptimeMillis();
            long value2 = this.mEndWatchTimeMillis;
            int value3 = Long.compare(value, value2);
            if (value3 <= 0) {
                return;
            }
            this.mOnDrawScheduled = false;
            androidx.activity.ComponentActivity componentActivity = this.this$0;
            android.view.Window window = ((android.app.Activity) componentActivity).getWindow();
            android.view.View view = window.getDecorView();
            view.post((Runnable) this);
            return;
        }
        runnable.run();
        this.mRunnable = null;
        androidx.activity.ComponentActivity componentActivity2 = this.this$0;
        androidx.activity.FullyDrawnReporter fullyDrawnReporter = componentActivity2.mFullyDrawnReporter;
        boolean flag = fullyDrawnReporter.isFullyDrawnReported();
        if (!flag) {
            return;
        }
        this.mOnDrawScheduled = false;
        androidx.activity.ComponentActivity componentActivity3 = this.this$0;
        android.view.Window window2 = ((android.app.Activity) componentActivity3).getWindow();
        android.view.View view2 = window2.getDecorView();
        view2.post((Runnable) this);
    }

    public void run() {
        androidx.activity.ComponentActivity componentActivity = this.this$0;
        android.view.Window window = ((android.app.Activity) componentActivity).getWindow();
        android.view.View view = window.getDecorView();
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeOnDrawListener((android.view.ViewTreeObserver.OnDrawListener) this);
    }

    public void viewCreated(android.view.View view) {
        boolean flag = this.mOnDrawScheduled;
        if (flag) {
            return;
        }
        this.mOnDrawScheduled = true;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnDrawListener((android.view.ViewTreeObserver.OnDrawListener) this);
    }
}
