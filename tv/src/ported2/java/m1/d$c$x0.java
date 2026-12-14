package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$x0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$x0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final Y0.a a() {
        y2.e item = this.e;
        Class type = W0.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        W0.d item2 = (W0.d) object;
        return new Y0.a(item2);
    }

    public Object invoke() {
        Y0.a item = this.a();
        return item;
    }
}
