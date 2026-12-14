package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$k extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$k(v3.e item) {
        super(0);
        this.e = item;
    }

    public final q2.d a() {
        v3.e item = this.e;
        Class type = D1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        D1.a item2 = (D1.a) object;
        return new q2.d(item2);
    }

    public Object invoke() {
        q2.d item = this.a();
        return item;
    }
}
