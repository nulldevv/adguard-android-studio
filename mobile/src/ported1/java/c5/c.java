package c5;

/** HandlerStoryPlaybackScheduler.kt */
public final class c implements c5.o {
    public final android.os.Handler a;
    public Runnable b;

    public c() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.a = handler;
    }

    public static void b(c5.c item, t7.a item2) {
        c5.c.c(item, item2);
    }

    public static final void c(c5.c item, t7.a item2) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$action");
        item.b = null;
        item2.invoke();
    }

    public void a(long value, t7.a action) {
        kotlin.jvm.internal.p.g((Object) action, "action");
        this.cancel();
        c5.b item = new c5.b(this, action);
        this.b = item;
        android.os.Handler handler = this.a;
        handler.postDelayed((Runnable) item, value);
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
