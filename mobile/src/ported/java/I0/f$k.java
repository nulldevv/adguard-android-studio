package I0;

/** OutboundProxyManagerImpl.kt */
public final class f$k extends kotlin.jvm.internal.r implements t7.a {
    public final I0.f e;

    public f$k(I0.f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        I0.f item = this.e;
        j3.a item2 = I0.f.S2(item);
        Object object = item2.b();
        java.util.Map map = (java.util.Map) object;
        if (map != null) {
            return map;
        }
        return f7.L.h();
    }
}
