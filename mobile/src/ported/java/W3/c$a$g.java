package W3;

/** CommonRespawnConfigurator.kt */
public final class c$a$g extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public c$a$g(v3.e item) {
        super(0);
        this.e = item;
    }

    public final m3.e a() {
        v3.e item = this.e;
        Class type = m3.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        m3.N item2 = (m3.N) object;
        m3.f item3 = new m3.f(item2);
        return item3;
    }

    public Object invoke() {
        m3.e item = this.a();
        return item;
    }
}
