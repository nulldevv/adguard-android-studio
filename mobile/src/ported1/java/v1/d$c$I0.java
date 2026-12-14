package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$I0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$I0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final h.e$e a() {
        v3.e item = this.e;
        Class type = k1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        k1.d item2 = (k1.d) object;
        v3.e item3 = this.e;
        Class type2 = m3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.e item4 = (m3.e) object2;
        v3.e item5 = this.e;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        m3.N item6 = (m3.N) object3;
        h.e$e item7 = new h.e$e(item2, item4, item6, false, 8, (kotlin.jvm.internal.h) null);
        return item7;
    }

    public Object invoke() {
        h.e$e item = this.a();
        return item;
    }
}
