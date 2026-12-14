package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$J extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$J(v3.e item) {
        super(0);
        this.e = item;
    }

    public final o2.O0 a() {
        v3.e item = this.e;
        Class type = a1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        a1.a item2 = (a1.a) object;
        v3.e item3 = this.e;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.N item4 = (m3.N) object2;
        return new o2.O0(item2, item4);
    }

    public Object invoke() {
        o2.O0 item = this.a();
        return item;
    }
}
