package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$m extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$m(y2.e item) {
        super(0);
        this.e = item;
    }

    public final b2.o a() {
        y2.e item = this.e;
        Class type = w.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        w.b item2 = (w.b) object;
        y2.e item3 = this.e;
        Class type2 = K2.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        K2.d item4 = (K2.d) object2;
        y2.e item5 = this.e;
        Class type3 = p2.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        p2.e item6 = (p2.e) object3;
        y2.e item7 = this.e;
        Class type4 = p2.M.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.M item8 = (p2.M) object4;
        return new b2.o(item2, item4, item6, item8);
    }

    public Object invoke() {
        b2.o item = this.a();
        return item;
    }
}
