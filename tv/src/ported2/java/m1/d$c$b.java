package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$b extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$b(y2.e item) {
        super(0);
        this.e = item;
    }

    public final v.a a() {
        y2.e item = this.e;
        Class type = t1.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.g item2 = (t1.g) object;
        v.b item3 = new v.b(item2);
        return item3;
    }

    public Object invoke() {
        v.a item = this.a();
        return item;
    }
}
