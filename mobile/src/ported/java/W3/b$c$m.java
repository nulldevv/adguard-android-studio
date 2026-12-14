package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$c$m extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public b$c$m(v3.e item) {
        super(0);
        this.e = item;
    }

    public final c5.s a() {
        v3.e item = this.e;
        Class type = c5.r.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        c5.r item2 = (c5.r) object;
        c5.c item3 = new c5.c();
        W3.b$c$m$a item4 = W3.b$c$m$a.e;
        return new c5.s(item2, (c5.o) item3, (t7.a) item4);
    }

    public Object invoke() {
        c5.s item = this.a();
        return item;
    }
}
