package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$r1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$r1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final A1.a a() {
        v3.e item = this.e;
        Class type = q4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        l4.c item2 = (l4.c) object;
        A1.b item3 = new A1.b(item2);
        return item3;
    }

    public Object invoke() {
        A1.a item = this.a();
        return item;
    }
}
