package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$o1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$o1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I2.K a() {
        v3.e item = this.e;
        Class type = J3.t.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        J3.t item2 = (J3.t) object;
        return new I2.K(item2);
    }

    public Object invoke() {
        I2.K item = this.a();
        return item;
    }
}
