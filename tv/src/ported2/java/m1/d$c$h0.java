package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$h0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$h0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final d1.c a() {
        y2.e item = this.e;
        Class type = t1.W.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.W item2 = (t1.W) object;
        d1.d item3 = new d1.d(item2);
        return item3;
    }

    public Object invoke() {
        d1.c item = this.a();
        return item;
    }
}
