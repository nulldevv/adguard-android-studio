package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$p1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$p1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final p1.c a() {
        y2.e item = this.e;
        Class type = p1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        return (p1.c) object;
    }

    public Object invoke() {
        p1.c item = this.a();
        return item;
    }
}
