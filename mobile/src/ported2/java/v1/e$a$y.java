package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$y extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$y(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I2.a0 a() {
        v3.e item = this.e;
        Class type = K0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        K0.a item2 = (K0.a) object;
        v3.e item3 = this.e;
        Class type2 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        com.adguard.android.management.filtering.a item4 = (com.adguard.android.management.filtering.a) object2;
        v3.e item5 = this.e;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        m3.N item6 = (m3.N) object3;
        return new I2.a0(item2, item4, item6);
    }

    public Object invoke() {
        I2.a0 item = this.a();
        return item;
    }
}
