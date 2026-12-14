package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$Y1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$Y1(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final n.a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = p1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        p1.a item3 = (p1.a) object;
        y2.e item4 = this.i;
        Class type2 = com.adguard.android.management.ApplicationLifecycleManager.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager = (com.adguard.android.management.ApplicationLifecycleManager) object2;
        y2.e item5 = this.i;
        Class type3 = I2.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        I2.e item6 = (I2.e) object3;
        y2.e item7 = this.i;
        Class type4 = p2.e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.e item8 = (p2.e) object4;
        y2.e item9 = this.i;
        Class type5 = T2.d.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        T2.d item10 = (T2.d) object5;
        y2.e item11 = this.i;
        Class type6 = p2.M.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type6);
        Object object6 = item11.b((Object) kClass6, (String) null);
        p2.M item12 = (p2.M) object6;
        n.a item13 = new n.a(context, item3, applicationLifecycleManager, item6, item8, item10, item12);
        return item13;
    }

    public Object invoke() {
        n.a item = this.a();
        return item;
    }
}
