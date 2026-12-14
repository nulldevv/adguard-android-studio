package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$c$b extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public b$c$b(y2.e item) {
        super(0);
        this.e = item;
    }

    public final u3.k a() {
        y2.e item = this.e;
        Class type = u3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (u3.k) object;
    }

    public Object invoke() {
        u3.k item = this.a();
        return item;
    }
}
