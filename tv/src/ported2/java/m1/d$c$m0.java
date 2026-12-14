package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$m0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$m0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final f1.a a() {
        y2.e item = this.e;
        Class type = t1.Y.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.Y item2 = (t1.Y) object;
        f1.b item3 = new f1.b(item2);
        return item3;
    }

    public Object invoke() {
        f1.a item = this.a();
        return item;
    }
}
