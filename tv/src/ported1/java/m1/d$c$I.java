package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$I extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$I(y2.e item) {
        super(0);
        this.e = item;
    }

    public final h.m a() {
        y2.e item = this.e;
        Class type = t3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t3.a item2 = (t3.a) object;
        return new h.m(item2);
    }

    public Object invoke() {
        h.m item = this.a();
        return item;
    }
}
