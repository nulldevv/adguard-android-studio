package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$r1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$r1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final p1.a a() {
        y2.e item = this.e;
        Class type = t3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o3.a item2 = (o3.a) object;
        p1.b item3 = new p1.b(item2);
        return item3;
    }

    public Object invoke() {
        p1.a item = this.a();
        return item;
    }
}
