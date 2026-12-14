package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$Y extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$Y(y2.e item) {
        super(0);
        this.e = item;
    }

    public final N0.h a() {
        y2.e item = this.e;
        Class type = N0.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (N0.h) object;
    }

    public Object invoke() {
        N0.h item = this.a();
        return item;
    }
}
