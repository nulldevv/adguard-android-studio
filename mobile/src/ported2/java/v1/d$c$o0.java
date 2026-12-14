package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$o0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$o0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final h.e a() {
        v3.e item = this.e;
        Class type = E1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.e item2 = (E1.e) object;
        v3.e item3 = this.e;
        Class type2 = Q3.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        Q3.a item4 = (Q3.a) object2;
        v3.e item5 = this.e;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        m3.N item6 = (m3.N) object3;
        return new h.e(item2, item4, item6);
    }

    public Object invoke() {
        h.e item = this.a();
        return item;
    }
}
