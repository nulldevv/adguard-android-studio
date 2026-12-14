package m1;

/** BaseRespawnConfigurator.kt */
public final class d$b$b extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$b$b(y2.e item) {
        super(0);
        this.e = item;
    }

    public final F2.o a() {
        y2.e item = this.e;
        Class type = h.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (F2.o) object;
    }

    public Object invoke() {
        F2.o item = this.a();
        return item;
    }
}
