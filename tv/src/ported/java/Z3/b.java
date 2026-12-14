package Z3;

/** HandlerStoryPlaybackScheduler.kt */
public final class b implements Z3.j {
    public final android.os.Handler a;
    public Runnable b;

    public b() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.a = handler;
    }

    public void cancel() {
        Runnable runnable = this.b;
        if (runnable == null) {
            this.b = null;
            return;
        }
        android.os.Handler handler = this.a;
        handler.removeCallbacks(runnable);
        this.b = null;
    }
}
