package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$m extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$m(v3.e item) {
        super(0);
        this.e = item;
    }

    public final G.c a() {
        v3.e item = this.e;
        Class type = A1.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        A1.c item2 = (A1.c) object;
        G.d item3 = new G.d(item2);
        return item3;
    }

    public Object invoke() {
        G.c item = this.a();
        return item;
    }
}
