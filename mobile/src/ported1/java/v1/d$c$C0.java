package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$C0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$C0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final com.adguard.android.service.SamsungPayService$a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = Z0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        Z0.a item3 = (Z0.a) object;
        v3.e item4 = this.i;
        Class type2 = o.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        o.a item5 = (o.a) object2;
        v3.e item6 = this.i;
        Class type3 = m3.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        m3.e item7 = (m3.e) object3;
        return new com.adguard.android.service.SamsungPayService$a(context, item3, item5, item7);
    }

    public Object invoke() {
        com.adguard.android.service.SamsungPayService$a item = this.a();
        return item;
    }
}
