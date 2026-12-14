package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$y0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$y0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final H0.a a() {
        y2.e item = this.e;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p2.e item2 = (p2.e) object;
        H0.b item3 = new H0.b(item2);
        return item3;
    }

    public Object invoke() {
        H0.a item = this.a();
        return item;
    }
}
