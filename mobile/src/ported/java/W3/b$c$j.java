package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$c$j extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public b$c$j(v3.e item) {
        super(0);
        this.e = item;
    }

    public final y4.e a() {
        v3.e item = this.e;
        Class type = m3.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        m3.N item2 = (m3.N) object;
        return new y4.e(item2);
    }

    public Object invoke() {
        y4.e item = this.a();
        return item;
    }
}
