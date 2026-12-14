package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$a(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final J2.a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        p2.e item3 = (p2.e) object;
        return new J2.a(context, item3);
    }

    public Object invoke() {
        J2.a item = this.a();
        return item;
    }
}
