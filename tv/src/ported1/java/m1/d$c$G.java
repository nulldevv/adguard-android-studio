package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$G extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$G(y2.e item) {
        super(0);
        this.e = item;
    }

    public final O1.d a() {
        y2.e item = this.e;
        Class type = O1.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        O1.c item2 = (O1.c) object;
        O1.b item3 = new O1.b(item2);
        return item3;
    }

    public Object invoke() {
        O1.d item = this.a();
        return item;
    }
}
