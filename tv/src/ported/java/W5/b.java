package W5;

/** AndroidSchedulers.java */
public final class b {
    public static final X5.g a;

    private b() {}

    static {
        W5.a item = new W5.a();
        X5.g item2 = V5.a.d((java.util.concurrent.Callable) item);
        a = item2;
    }

    public static X5.g a() {
        return W5.b.d();
    }

    public static X5.g b(android.os.Looper looper, boolean flag) {
        return W5.b.c(looper, flag);
    }

    public static X5.g c(android.os.Looper looper, boolean flag) {
        android.os.Handler handler = new android.os.Handler(looper);
        W5.c item = new W5.c(handler, flag);
        return item;
    }

    public static X5.g d() {
        return W5.b$a.a;
    }

    public static X5.g e() {
        X5.g item = W5.b.a;
        return V5.a.e(item);
    }
}
