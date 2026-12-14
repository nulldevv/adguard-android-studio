package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$S extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$S(v3.e item) {
        super(0);
        this.e = item;
    }

    public final o2.L0 a() {
        v3.e item = this.e;
        Class type = D1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        D1.h item2 = (D1.h) object;
        v3.e item3 = this.e;
        Class type2 = m0.b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m0.b item4 = (m0.b) object2;
        return new o2.L0(item2, item4);
    }

    public Object invoke() {
        o2.L0 item = this.a();
        return item;
    }
}
