package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$y1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$y1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final M.b a() {
        y2.e item = this.e;
        Class type = a3.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        a3.c item2 = (a3.c) object;
        M.c item3 = new M.c(item2);
        return item3;
    }

    public Object invoke() {
        M.b item = this.a();
        return item;
    }
}
