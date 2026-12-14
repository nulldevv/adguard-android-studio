package Z2;

/** CommonRespawnConfigurator.kt */
public final class c$a$h extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final Z2.c i;

    public c$a$h(y2.e item, Z2.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final F2.o a() {
        y2.e item = this.e;
        Class type = s3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s3.a item2 = (s3.a) object;
        Z2.c item3 = this.i;
        F2.f item4 = item3.k();
        return new F2.o(item2, item4);
    }

    public Object invoke() {
        F2.o item = this.a();
        return item;
    }
}
