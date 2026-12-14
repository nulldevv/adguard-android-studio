package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$p1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$p1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final A1.c a() {
        v3.e item = this.e;
        Class type = A1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (A1.c) object;
    }

    public Object invoke() {
        A1.c item = this.a();
        return item;
    }
}
