package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$M1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final y2.g i;

    public d$c$M1(y2.e item, y2.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final m0.a a() {
        y2.e item = this.e;
        Class type = q3.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        q3.g item2 = (q3.g) object;
        y2.g item3 = this.i;
        android.content.Context context = item3.a();
        y2.e item4 = this.e;
        Class type2 = k2.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        k2.f item5 = (k2.f) object2;
        y2.e item6 = this.e;
        Class type3 = m0.g.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        m0.g item7 = (m0.g) object3;
        m1.d$c$M1$a item8 = m1.d$c$M1$a.e;
        m0.h item9 = new m0.h(item2, context, item5, item7, (kotlin.jvm.functions.Function1) item8);
        return item9;
    }

    public Object invoke() {
        m0.a item = this.a();
        return item;
    }
}
