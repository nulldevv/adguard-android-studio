package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$c extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$c(v3.e item) {
        super(0);
        this.e = item;
    }

    public final H3.d a() {
        v3.e item = this.e;
        Class type = H3.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        H3.f item2 = (H3.f) object;
        v3.e item3 = this.e;
        Class type2 = H3.g.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        H3.g item4 = (H3.g) object2;
        v3.e item5 = this.e;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        m3.N item6 = (m3.N) object3;
        return new H3.d(item2, item4, item6);
    }

    public Object invoke() {
        H3.d item = this.a();
        return item;
    }
}
