package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$b extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$b(v3.e item) {
        super(0);
        this.e = item;
    }

    public final x.a a() {
        v3.e item = this.e;
        Class type = E1.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.g item2 = (E1.g) object;
        x.b item3 = new x.b(item2);
        return item3;
    }

    public Object invoke() {
        x.a item = this.a();
        return item;
    }
}
