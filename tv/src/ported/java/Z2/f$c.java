package Z2;

/** Respawner.kt */
public final class f$c extends kotlin.jvm.internal.r implements B6.a {
    public static final Z2.f$c e;

    static {
        Z2.f$c item = new Z2.f$c();
        e = item;
    }

    public f$c() {
        super(0);
    }

    public final p2.K a() {
        y2.d item = y2.d.a;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.f((Object) kClass, (String) null);
        p2.M item2 = (p2.M) object;
        return item2.b("respawner");
    }

    public Object invoke() {
        p2.K item = this.a();
        return item;
    }
}
