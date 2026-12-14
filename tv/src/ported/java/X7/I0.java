package X7;

/** EventLoop.common.kt */
public final class I0 {
    public static final X7.I0 a;
    public static final ThreadLocal b;

    static {
        X7.I0 item = new X7.I0();
        a = item;
        c8.F item2 = new c8.F("ThreadLocalEventLoop");
        ThreadLocal threadLocal = c8.M.a(item2);
        b = threadLocal;
    }

    public I0() {}

    public final X7.X a() {
        ThreadLocal threadLocal = X7.I0.b;
        Object object = threadLocal.get();
        return (X7.X) object;
    }

    public final X7.X b() {
        ThreadLocal threadLocal = X7.I0.b;
        Object object = threadLocal.get();
        X7.X item = (X7.X) object;
        if (item != null) {
            return item;
        }
        X7.X item2 = X7.a0.a();
        threadLocal.set((Object) item2);
        return item2;
    }

    public final void c() {
        ThreadLocal threadLocal = X7.I0.b;
        threadLocal.set((Object) null);
    }

    public final void d(X7.X item) {
        ThreadLocal threadLocal = X7.I0.b;
        threadLocal.set((Object) item);
    }
}
