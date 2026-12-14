package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$c$k extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public b$c$k(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I4.k a() {
        v3.e item = this.e;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        m3.e item2 = (m3.e) object;
        v3.e item3 = this.e;
        Class type2 = x5.u.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        x5.u item4 = (x5.u) object2;
        v3.e item5 = this.e;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        m3.N item6 = (m3.N) object3;
        return new I4.k(item2, item4, item6);
    }

    public Object invoke() {
        I4.k item = this.a();
        return item;
    }
}
