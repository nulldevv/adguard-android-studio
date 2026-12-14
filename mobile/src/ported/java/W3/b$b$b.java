package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$b$b extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public b$b$b(v3.e item) {
        super(0);
        this.e = item;
    }

    public final D5.d a() {
        v3.e item = this.e;
        Class type = p4.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p4.d item2 = (p4.d) object;
        D5.e item3 = new D5.e(item2);
        return item3;
    }

    public Object invoke() {
        D5.d item = this.a();
        return item;
    }
}
