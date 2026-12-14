package C0;

/** OutboundProxyManagerImpl.kt */
public final class e$i extends kotlin.jvm.internal.r implements B6.a {
    public final C0.e e;

    public e$i(C0.e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        C0.e item = this.e;
        m2.a item2 = C0.e.W1(item);
        Object object = item2.b();
        java.util.Map map = (java.util.Map) object;
        if (map != null) {
            return map;
        }
        return n6.L.h();
    }
}
