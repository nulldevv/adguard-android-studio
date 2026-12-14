package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$y1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$y1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final Q.b a() {
        v3.e item = this.e;
        Class type = X3.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        X3.c item2 = (X3.c) object;
        Q.c item3 = new Q.c(item2);
        return item3;
    }

    public Object invoke() {
        Q.b item = this.a();
        return item;
    }
}
