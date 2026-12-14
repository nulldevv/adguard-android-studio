package P8;

/** EventLoop.common.kt */
public final class I0 {
    public static final P8.I0 a;
    public static final ThreadLocal b;

    static {
        P8.I0 item = new P8.I0();
        a = item;
        U8.F item2 = new U8.F("ThreadLocalEventLoop");
        ThreadLocal threadLocal = U8.M.a(item2);
        b = threadLocal;
    }

    public I0() {}

    public final P8.X a() {
        ThreadLocal threadLocal = P8.I0.b;
        Object object = threadLocal.get();
        return (P8.X) object;
    }

    public final P8.X b() {
        ThreadLocal threadLocal = P8.I0.b;
        Object object = threadLocal.get();
        P8.X item = (P8.X) object;
        if (item != null) {
            return item;
        }
        P8.X item2 = P8.a0.a();
        threadLocal.set((Object) item2);
        return item2;
    }

    public final void c() {
        ThreadLocal threadLocal = P8.I0.b;
        threadLocal.set((Object) null);
    }

    public final void d(P8.X item) {
        ThreadLocal threadLocal = P8.I0.b;
        threadLocal.set((Object) item);
    }
}
