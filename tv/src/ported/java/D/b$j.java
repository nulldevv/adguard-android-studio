package D;

/** PermissionsProvider.kt */
public final class b$j extends kotlin.jvm.internal.r implements B6.a {
    public final D.b e;

    public b$j(D.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        D.b item = this.e;
        m2.a item2 = D.b.f(item);
        Object object = item2.b();
        java.util.Map map = (java.util.Map) object;
        if (map != null) {
            return map;
        }
        return n6.L.h();
    }
}
