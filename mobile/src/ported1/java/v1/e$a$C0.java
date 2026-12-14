package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$C0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$C0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I2.r a() {
        v3.e item = this.e;
        Class type = O0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        O0.a item2 = (O0.a) object;
        v3.e item3 = this.e;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.N item4 = (m3.N) object2;
        return new I2.r(item2, item4);
    }

    public Object invoke() {
        I2.r item = this.a();
        return item;
    }
}
