package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$H1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$H1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final L.k a() {
        v3.e item = this.e;
        Class type = q4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        q4.a item2 = (q4.a) object;
        v3.e item3 = this.e;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.N item4 = (m3.N) object2;
        L.l item5 = new L.l(item2, item4);
        return item5;
    }

    public Object invoke() {
        L.k item = this.a();
        return item;
    }
}
