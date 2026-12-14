package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$Y extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$Y(v3.e item) {
        super(0);
        this.e = item;
    }

    public final T0.h a() {
        v3.e item = this.e;
        Class type = T0.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (T0.h) object;
    }

    public Object invoke() {
        T0.h item = this.a();
        return item;
    }
}
