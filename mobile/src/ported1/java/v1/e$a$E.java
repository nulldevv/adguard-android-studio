package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$E extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$E(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I2.e0 a() {
        v3.e item = this.e;
        Class type = j1.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        j1.c item2 = (j1.c) object;
        return new I2.e0(item2);
    }

    public Object invoke() {
        I2.e0 item = this.a();
        return item;
    }
}
