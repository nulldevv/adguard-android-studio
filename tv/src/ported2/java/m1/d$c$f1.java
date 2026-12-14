package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$f1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$f1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final s1.d a() {
        y2.e item = this.e;
        Class type = a3.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        a3.c item2 = (a3.c) object;
        s1.i item3 = new s1.i(item2);
        return item3;
    }

    public Object invoke() {
        s1.d item = this.a();
        return item;
    }
}
