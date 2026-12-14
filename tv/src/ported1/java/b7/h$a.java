package b7;

/** JavaAnnotationMapper.kt */
public final class h$a extends kotlin.jvm.internal.r implements B6.a {
    public final b7.h e;

    public h$a(b7.h item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        b7.d item = b7.d.a;
        b7.h item2 = this.e;
        h7.b item3 = ((b7.b) item2).b();
        w7.g item4 = item.a(item3);
        if (item4 == null) {
            if (0 != 0) {
                return null;
            }
            return n6.L.h();
        }
        b7.c item5 = b7.c.a;
        q7.f item6 = item5.c();
        m6.n item7 = m6.t.a((Object) item6, (Object) item4);
        java.util.Map map = n6.L.e(item7);
        if (map != null) {
            return map;
        }
        return n6.L.h();
    }
}
