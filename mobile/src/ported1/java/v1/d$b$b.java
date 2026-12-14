package v1;

/** BaseRespawnConfigurator.kt */
public final class d$b$b extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$b$b(v3.e item) {
        super(0);
        this.e = item;
    }

    public final C3.o a() {
        v3.e item = this.e;
        Class type = h.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (C3.o) object;
    }

    public Object invoke() {
        C3.o item = this.a();
        return item;
    }
}
