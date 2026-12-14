package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$z extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$z(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final i0.c a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        p2.e item3 = (p2.e) object;
        y2.e item4 = this.i;
        Class type2 = t1.D.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        t1.D item5 = (t1.D) object2;
        y2.e item6 = this.i;
        m1.d$c$z$a item7 = new m1.d$c$z$a((Object) item6);
        y2.e item8 = this.i;
        Class type3 = i0.f.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item8.b((Object) kClass3, (String) null);
        i0.f item9 = (i0.f) object3;
        y2.e item10 = this.i;
        Class type4 = p2.M.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item10.b((Object) kClass4, (String) null);
        p2.M item11 = (p2.M) object4;
        i0.d item12 = new i0.d(context, item3, item5, (B6.a) item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        i0.c item = this.a();
        return item;
    }
}
