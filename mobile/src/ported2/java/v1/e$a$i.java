package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$i extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$i(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I2.V a() {
        v3.e item = this.e;
        Class type = I0.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        I0.d item2 = (I0.d) object;
        v3.e item3 = this.e;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.N item4 = (m3.N) object2;
        return new I2.V(item2, item4);
    }

    public Object invoke() {
        I2.V item = this.a();
        return item;
    }
}
