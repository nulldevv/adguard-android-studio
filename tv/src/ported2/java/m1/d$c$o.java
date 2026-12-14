package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$o extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$o(y2.e item) {
        super(0);
        this.e = item;
    }

    public final E.k a() {
        y2.e item = this.e;
        Class type = E.l.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (E.k) object;
    }

    public Object invoke() {
        E.k item = this.a();
        return item;
    }
}
