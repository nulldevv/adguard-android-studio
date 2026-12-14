package O6;

/** AndroidSchedulers.java */
public final class b {
    public static final P6.g a;

    private b() {}

    static {
        O6.a item = new O6.a();
        P6.g item2 = N6.a.d((java.util.concurrent.Callable) item);
        a = item2;
    }

    public static P6.g a() {
        return O6.b.d();
    }

    public static P6.g b(android.os.Looper looper, boolean flag) {
        return O6.b.c(looper, flag);
    }

    public static P6.g c(android.os.Looper looper, boolean flag) {
        android.os.Handler handler = new android.os.Handler(looper);
        O6.c item = new O6.c(handler, flag);
        return item;
    }

    public static P6.g d() {
        return O6.b$a.a;
    }

    public static P6.g e() {
        P6.g item = O6.b.a;
        return N6.a.e(item);
    }
}
