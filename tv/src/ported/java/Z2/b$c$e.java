package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$c$e extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public b$c$e(y2.e item) {
        super(0);
        this.e = item;
    }

    public final T2.i a() {
        y2.e item = this.e;
        Class type = T2.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        T2.b item2 = (T2.b) object;
        U2.c item3 = new U2.c(item2);
        return item3;
    }

    public Object invoke() {
        T2.i item = this.a();
        return item;
    }
}
