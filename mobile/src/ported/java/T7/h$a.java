package T7;

/** JavaAnnotationMapper.kt */
public final class h$a extends kotlin.jvm.internal.r implements t7.a {
    public final T7.h e;

    public h$a(T7.h item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        T7.d item = T7.d.a;
        T7.h item2 = this.e;
        Z7.b item3 = ((T7.b) item2).b();
        o8.g item4 = item.a(item3);
        if (item4 == null) {
            if (0 != 0) {
                return null;
            }
            return f7.L.h();
        }
        T7.c item5 = T7.c.a;
        i8.f item6 = item5.c();
        e7.n item7 = e7.t.a((Object) item6, (Object) item4);
        java.util.Map map = f7.L.e(item7);
        if (map != null) {
            return map;
        }
        return f7.L.h();
    }
}
