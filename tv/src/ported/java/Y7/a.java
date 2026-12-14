package Y7;

/** HandlerDispatcher.kt */
public final class a implements c8.t {
    public a() {}

    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    public X7.x0 b(java.util.List list) {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        if (looper == null) {
            IllegalStateException illegalStateException = new IllegalStateException("The main looper is not available");
            throw illegalStateException;
        }
        android.os.Handler handler = Y7.e.a(looper, true);
        Y7.c item = new Y7.c(handler, (String) null, 2, (kotlin.jvm.internal.h) null);
        return item;
    }

    public int c() {
        return 0x3fffffff;
    }
}
