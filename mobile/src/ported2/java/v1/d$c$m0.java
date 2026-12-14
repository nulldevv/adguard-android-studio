package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$m0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$m0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final l1.a a() {
        v3.e item = this.e;
        Class type = E1.Y.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.Y item2 = (E1.Y) object;
        l1.b item3 = new l1.b(item2);
        return item3;
    }

    public Object invoke() {
        l1.a item = this.a();
        return item;
    }
}
