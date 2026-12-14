package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$C0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$C0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final com.adguard.android.service.SamsungPayService$a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = T0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        T0.a item3 = (T0.a) object;
        y2.e item4 = this.i;
        Class type2 = m.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        m.a item5 = (m.a) object2;
        y2.e item6 = this.i;
        Class type3 = p2.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        p2.e item7 = (p2.e) object3;
        return new com.adguard.android.service.SamsungPayService$a(context, item3, item5, item7);
    }

    public Object invoke() {
        com.adguard.android.service.SamsungPayService$a item = this.a();
        return item;
    }
}
