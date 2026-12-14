package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$c$j extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public b$c$j(y2.e item) {
        super(0);
        this.e = item;
    }

    public final z3.d a() {
        y2.e item = this.e;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p2.M item2 = (p2.M) object;
        return new z3.d(item2);
    }

    public Object invoke() {
        z3.d item = this.a();
        return item;
    }
}
