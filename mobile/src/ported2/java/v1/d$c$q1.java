package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$q1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$q1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final A1.e a() {
        v3.e item = this.e;
        Class type = h4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        h4.a item2 = (h4.a) object;
        A1.f item3 = new A1.f(item2);
        return item3;
    }

    public Object invoke() {
        A1.e item = this.a();
        return item;
    }
}
