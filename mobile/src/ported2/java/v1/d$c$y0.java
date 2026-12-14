package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$y0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$y0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final N0.a a() {
        v3.e item = this.e;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        m3.e item2 = (m3.e) object;
        N0.b item3 = new N0.b(item2);
        return item3;
    }

    public Object invoke() {
        N0.a item = this.a();
        return item;
    }
}
