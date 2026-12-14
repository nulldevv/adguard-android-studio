package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$I extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$I(v3.e item) {
        super(0);
        this.e = item;
    }

    public final h.m a() {
        v3.e item = this.e;
        Class type = q4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        q4.a item2 = (q4.a) object;
        return new h.m(item2);
    }

    public Object invoke() {
        h.m item = this.a();
        return item;
    }
}
