package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$w1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final m1.d i;

    public d$c$w1(y2.e item, m1.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final t1.x a() {
        y2.e item = this.e;
        Class type = r3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        r3.b item2 = (r3.b) object;
        m1.d item3 = this.i;
        y2.e item4 = this.e;
        y2.g item5 = ((Z2.c) item3).u();
        String text = item5.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("encrypted-");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        r3.b item6 = m1.d.D(item3, item4, text2);
        t1.y item7 = new t1.y(item2, item6);
        return item7;
    }

    public Object invoke() {
        t1.x item = this.a();
        return item;
    }
}
