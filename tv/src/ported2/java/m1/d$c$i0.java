package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$i0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$i0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final G.a a() {
        y2.e item = this.e;
        Class type = t1.z.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.z item2 = (t1.z) object;
        G.b item3 = new G.b(item2);
        return item3;
    }

    public Object invoke() {
        G.a item = this.a();
        return item;
    }
}
