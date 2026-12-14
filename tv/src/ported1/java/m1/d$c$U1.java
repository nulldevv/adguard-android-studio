package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$U1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$U1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final h.l a() {
        y2.e item = this.e;
        Class type = h.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (h.l) object;
    }

    public Object invoke() {
        h.l item = this.a();
        return item;
    }
}
