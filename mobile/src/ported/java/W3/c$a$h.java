package W3;

/** CommonRespawnConfigurator.kt */
public final class c$a$h extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final W3.c i;

    public c$a$h(v3.e item, W3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final C3.o a() {
        v3.e item = this.e;
        Class type = p4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p4.a item2 = (p4.a) object;
        W3.c item3 = this.i;
        C3.f item4 = item3.k();
        return new C3.o(item2, item4);
    }

    public Object invoke() {
        C3.o item = this.a();
        return item;
    }
}
