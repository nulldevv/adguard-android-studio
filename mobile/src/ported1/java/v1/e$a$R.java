package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$R extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$R(v3.e item) {
        super(0);
        this.e = item;
    }

    public final o2.i0 a() {
        v3.e item = this.e;
        Class type = I0.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        I0.d item2 = (I0.d) object;
        v3.e item3 = this.e;
        Class type2 = n0.b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        n0.b item4 = (n0.b) object2;
        v3.e item5 = this.e;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        m3.N item6 = (m3.N) object3;
        return new o2.i0(item2, item4, item6);
    }

    public Object invoke() {
        o2.i0 item = this.a();
        return item;
    }
}
