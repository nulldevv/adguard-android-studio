package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$k0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$k0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final D2.a a() {
        v3.e item = this.e;
        Class type = a1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        a1.a item2 = (a1.a) object;
        D2.d item3 = new D2.d(item2, (t7.a) null, 2, (kotlin.jvm.internal.h) null);
        return item3;
    }

    public Object invoke() {
        D2.a item = this.a();
        return item;
    }
}
