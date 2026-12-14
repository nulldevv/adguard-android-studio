package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$i extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$i(v3.e item) {
        super(0);
        this.e = item;
    }

    public final K3.e a() {
        v3.e item = this.e;
        Class type = o4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o4.b item2 = (o4.b) object;
        K3.f item3 = new K3.f(item2);
        return item3;
    }

    public Object invoke() {
        K3.e item = this.a();
        return item;
    }
}
