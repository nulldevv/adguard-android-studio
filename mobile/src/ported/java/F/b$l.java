package F;

/** PermissionsProvider.kt */
public final class b$l extends kotlin.jvm.internal.r implements t7.a {
    public final F.b e;

    public b$l(F.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        F.b item = this.e;
        j3.a item2 = F.b.f(item);
        Object object = item2.b();
        java.util.Map map = (java.util.Map) object;
        if (map != null) {
            return map;
        }
        return f7.L.h();
    }
}
