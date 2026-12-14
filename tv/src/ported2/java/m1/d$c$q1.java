package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$q1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$q1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final p1.e a() {
        y2.e item = this.e;
        Class type = k3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        k3.a item2 = (k3.a) object;
        p1.f item3 = new p1.f(item2);
        return item3;
    }

    public Object invoke() {
        p1.e item = this.a();
        return item;
    }
}
