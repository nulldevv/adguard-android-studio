package F2;

/** PauseCountdownTicker.kt */
public final class e {
    public static final F2.e$a f;
    public final kotlin.jvm.functions.Function1 a;
    public final android.os.Handler b;
    public long c;
    public boolean d;
    public final F2.e$b e;

    static {
        F2.e$a item = new F2.e$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public e(kotlin.jvm.functions.Function1 onUpdate) {
        kotlin.jvm.internal.p.g((Object) onUpdate, "onUpdate");
        this.a = onUpdate;
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.b = handler;
        F2.e$b item = new F2.e$b(this);
        this.e = item;
    }

    public static final long a(F2.e item) {
        return item.c;
    }

    public static final android.os.Handler b(F2.e item) {
        return item.b;
    }

    public static final kotlin.jvm.functions.Function1 c(F2.e item) {
        return item.a;
    }

    public static final boolean d(F2.e item) {
        return item.d;
    }

    public final void e(long value) {
        this.c = value;
        android.os.Handler handler = this.b;
        F2.e$b item = this.e;
        handler.removeCallbacks((Runnable) item);
        this.d = true;
        F2.e$b item2 = this.e;
        item2.run();
    }

    public final void f() {
        this.d = false;
        android.os.Handler handler = this.b;
        F2.e$b item = this.e;
        handler.removeCallbacks((Runnable) item);
    }
}
