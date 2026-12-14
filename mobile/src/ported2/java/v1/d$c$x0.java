package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$x0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$x0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final e1.a a() {
        v3.e item = this.e;
        Class type = c1.n.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        c1.n item2 = (c1.n) object;
        return new e1.a(item2);
    }

    public Object invoke() {
        e1.a item = this.a();
        return item;
    }
}
