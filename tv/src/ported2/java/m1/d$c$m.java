package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$m extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$m(y2.e item) {
        super(0);
        this.e = item;
    }

    public final E.c a() {
        y2.e item = this.e;
        Class type = p1.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p1.c item2 = (p1.c) object;
        E.d item3 = new E.d(item2);
        return item3;
    }

    public Object invoke() {
        E.c item = this.a();
        return item;
    }
}
