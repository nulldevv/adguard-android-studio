package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$c2 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$c2(y2.e item) {
        super(0);
        this.e = item;
    }

    public final I2.h a() {
        y2.e item = this.e;
        Class type = I2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (I2.h) object;
    }

    public Object invoke() {
        I2.h item = this.a();
        return item;
    }
}
