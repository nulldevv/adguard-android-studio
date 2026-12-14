package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$G extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$G(v3.e item) {
        super(0);
        this.e = item;
    }

    public final v2.A a() {
        v3.e item = this.e;
        Class type = v2.z.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        v2.z item2 = (v2.z) object;
        v2.i item3 = new v2.i(item2);
        return item3;
    }

    public Object invoke() {
        v2.A item = this.a();
        return item;
    }
}
