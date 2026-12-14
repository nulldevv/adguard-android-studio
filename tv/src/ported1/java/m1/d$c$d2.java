package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$d2 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final y2.g i;

    public d$c$d2(y2.e item, y2.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final s.a a() {
        y2.e item = this.e;
        Class type = t1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.e item2 = (t1.e) object;
        y2.e item3 = this.e;
        Class type2 = U0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        U0.a item4 = (U0.a) object2;
        y2.e item5 = this.e;
        Class type3 = s1.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        s1.a item6 = (s1.a) object3;
        y2.e item7 = this.e;
        Class type4 = s3.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        s3.a item8 = (s3.a) object4;
        s.b item9 = new s.b(item2, item4, item6, item8);
        y2.g item10 = this.i;
        android.content.Context context = item10.a();
        s.f item11 = new s.f(context);
        y2.g item12 = this.i;
        android.content.Context context2 = item12.a();
        y2.e item13 = this.e;
        Class type5 = p2.e.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item13.b((Object) kClass5, (String) null);
        p2.e item14 = (p2.e) object5;
        y2.e item15 = this.e;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type3);
        Object object6 = item15.b((Object) kClass6, (String) null);
        s1.a item16 = (s1.a) object6;
        y2.e item17 = this.e;
        Class type6 = t4.c.class;
        kotlin.reflect.KClass kClass7 = kotlin.jvm.internal.G.b(type6);
        Object object7 = item17.b((Object) kClass7, (String) null);
        t4.c item18 = (t4.c) object7;
        y2.e item19 = this.e;
        Class type7 = p2.M.class;
        kotlin.reflect.KClass kClass8 = kotlin.jvm.internal.G.b(type7);
        Object object8 = item19.b((Object) kClass8, (String) null);
        p2.M item20 = (p2.M) object8;
        s.a item21 = new s.a((w2.c) item9, (w2.e) item11, context2, item14, item16, item18, item20);
        return item21;
    }

    public Object invoke() {
        s.a item = this.a();
        return item;
    }
}
