package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$A1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$A1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final K.c a() {
        y2.e item = this.e;
        Class type = o3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o3.a item2 = (o3.a) object;
        y2.e item3 = this.e;
        Class type2 = M.b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        M.b item4 = (M.b) object2;
        y2.e item5 = this.e;
        Class type3 = u3.b.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        u3.b item6 = (u3.b) object3;
        y2.e item7 = this.e;
        Class type4 = a3.c.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        a3.c item8 = (a3.c) object4;
        y2.e item9 = this.e;
        Class type5 = s1.a.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        s1.a item10 = (s1.a) object5;
        String text = item10.b();
        K.d item11 = new K.d(item2, item4, item6, item8, text);
        return item11;
    }

    public Object invoke() {
        K.c item = this.a();
        return item;
    }
}
