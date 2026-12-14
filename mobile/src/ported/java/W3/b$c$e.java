package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$c$e extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public b$c$e(v3.e item) {
        super(0);
        this.e = item;
    }

    public final Q3.i a() {
        v3.e item = this.e;
        Class type = Q3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        Q3.b item2 = (Q3.b) object;
        R3.c item3 = new R3.c(item2);
        return item3;
    }

    public Object invoke() {
        Q3.i item = this.a();
        return item;
    }
}
