package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$u0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$u0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final x5.n a() {
        v3.e item = this.e;
        Class type = E5.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        x5.n$c item2 = (x5.n$c) object;
        v3.e item3 = this.e;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.N item4 = (m3.N) object2;
        return new x5.n(item2, item4);
    }

    public Object invoke() {
        x5.n item = this.a();
        return item;
    }
}
