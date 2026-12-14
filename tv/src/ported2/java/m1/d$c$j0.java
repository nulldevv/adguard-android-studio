package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$j0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final m1.d i;
    public final y2.g j;

    public d$c$j0(y2.e item, m1.d item2, y2.g item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final m0.i a() {
        y2.e item = this.e;
        Class type = q3.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        q3.g item2 = (q3.g) object;
        m1.d item3 = this.i;
        y2.g item4 = ((Z2.c) item3).u();
        String text = item4.b();
        y2.g item5 = this.j;
        android.content.Context context = item5.a();
        r3.c$a item6 = new r3.c$a(text, context);
        r3.b item7 = item2.a((r3.c) item6);
        m0.j item8 = new m0.j(item7);
        return item8;
    }

    public Object invoke() {
        m0.i item = this.a();
        return item;
    }
}
