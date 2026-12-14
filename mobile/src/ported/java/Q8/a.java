package Q8;

/** HandlerDispatcher.kt */
public final class a implements U8.t {
    public a() {}

    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    public P8.x0 b(java.util.List list) {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        if (looper == null) {
            IllegalStateException illegalStateException = new IllegalStateException("The main looper is not available");
            throw illegalStateException;
        }
        android.os.Handler handler = Q8.e.a(looper, true);
        Q8.c item = new Q8.c(handler, (String) null, 2, (kotlin.jvm.internal.h) null);
        return item;
    }

    public int c() {
        return 0x3fffffff;
    }
}
