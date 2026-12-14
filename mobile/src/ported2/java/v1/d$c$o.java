package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$o extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$o(v3.e item) {
        super(0);
        this.e = item;
    }

    public final G.m a() {
        v3.e item = this.e;
        Class type = G.n.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (G.m) object;
    }

    public Object invoke() {
        G.m item = this.a();
        return item;
    }
}
