package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$Y0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$Y0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final E1.r a() {
        v3.e item = this.e;
        Class type = o4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o4.b item2 = (o4.b) object;
        E1.s item3 = new E1.s(item2);
        return item3;
    }

    public Object invoke() {
        E1.r item = this.a();
        return item;
    }
}
