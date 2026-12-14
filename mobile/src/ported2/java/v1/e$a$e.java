package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$e extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$e(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I2.Q a() {
        v3.e item = this.e;
        Class type = j1.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        j1.c item2 = (j1.c) object;
        v3.e item3 = this.e;
        Class type2 = J3.t.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        J3.t item4 = (J3.t) object2;
        v3.e item5 = this.e;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        m3.N item6 = (m3.N) object3;
        return new I2.Q(item2, item4, item6);
    }

    public Object invoke() {
        I2.Q item = this.a();
        return item;
    }
}
