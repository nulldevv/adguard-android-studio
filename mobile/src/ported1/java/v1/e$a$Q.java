package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$Q extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$Q(v3.e item) {
        super(0);
        this.e = item;
    }

    public final o2.K a() {
        v3.e item = this.e;
        Class type = J.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        J.i item2 = (J.i) object;
        return new o2.K(item2);
    }

    public Object invoke() {
        o2.K item = this.a();
        return item;
    }
}
