package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$P extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$P(v3.e item) {
        super(0);
        this.e = item;
    }

    public final o2.L a() {
        v3.e item = this.e;
        Class type = J.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        J.i item2 = (J.i) object;
        v3.e item3 = this.e;
        Class type2 = J.n.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        J.n item4 = (J.n) object2;
        return new o2.L(item2, item4);
    }

    public Object invoke() {
        o2.L item = this.a();
        return item;
    }
}
