package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$I1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$I1(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final m0.b a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = a3.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        a3.c item3 = (a3.c) object;
        m0.c item4 = new m0.c(context, item3);
        return item4;
    }

    public Object invoke() {
        m0.b item = this.a();
        return item;
    }
}
