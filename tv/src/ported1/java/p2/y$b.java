package p2;

/** DefaultThreading.android.kt */
public final class y$b extends kotlin.jvm.internal.r implements B6.a {
    public static final p2.y$b e;

    static {
        p2.y$b item = new p2.y$b();
        e = item;
    }

    public y$b() {
        super(0);
    }

    public final android.os.Handler a() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        return new android.os.Handler(looper);
    }

    public Object invoke() {
        android.os.Handler handler = this.a();
        return handler;
    }
}
