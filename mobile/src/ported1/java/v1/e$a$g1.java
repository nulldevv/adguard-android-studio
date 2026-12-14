package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$g1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$g1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final S2.a a() {
        v3.e item = this.e;
        Class type = J.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        J.i item2 = (J.i) object;
        v3.e item3 = this.e;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.N item4 = (m3.N) object2;
        return new S2.a(item2, item4);
    }

    public Object invoke() {
        S2.a item = this.a();
        return item;
    }
}
