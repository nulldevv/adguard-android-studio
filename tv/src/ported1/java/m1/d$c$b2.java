package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$b2 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$b2(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final I2.e a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        p2.e item3 = (p2.e) object;
        y2.e item4 = this.i;
        Class type2 = p2.M.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        p2.M item5 = (p2.M) object2;
        I2.e item6 = new I2.e(context, item3, item5, (I2.i) null, 8, (kotlin.jvm.internal.h) null);
        return item6;
    }

    public Object invoke() {
        I2.e item = this.a();
        return item;
    }
}
