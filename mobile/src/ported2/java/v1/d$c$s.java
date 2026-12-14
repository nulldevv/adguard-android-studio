package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$s extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$s(v3.e item) {
        super(0);
        this.e = item;
    }

    public final E.d a() {
        v3.e item = this.e;
        Class type = f3.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        f3.d item2 = (f3.d) object;
        return new E.d(item2);
    }

    public Object invoke() {
        E.d item = this.a();
        return item;
    }
}
