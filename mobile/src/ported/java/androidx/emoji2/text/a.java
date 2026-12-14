package androidx.emoji2.text;

/** R8$$SyntheticClass */
public final class a implements java.util.concurrent.Executor {
    public final android.os.Handler e;

    public a(android.os.Handler handler) {
        this.e = handler;
    }

    public final void execute(Runnable runnable) {
        android.os.Handler handler = this.e;
        handler.post(runnable);
    }
}
