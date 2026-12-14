package m3;

/** DefaultThreading.android.kt */
public final class z$b extends kotlin.jvm.internal.r implements t7.a {
    public static final m3.z$b e;

    static {
        m3.z$b item = new m3.z$b();
        e = item;
    }

    public z$b() {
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
