package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$h1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$h1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final t1.Y a() {
        y2.e item = this.e;
        Class type = r3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        r3.b item2 = (r3.b) object;
        t1.Z item3 = new t1.Z(item2);
        return item3;
    }

    public Object invoke() {
        t1.Y item = this.a();
        return item;
    }
}
