package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$L extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$L(y2.e item) {
        super(0);
        this.e = item;
    }

    public final b2.a a() {
        y2.e item = this.e;
        Class type = s1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s1.h item2 = (s1.h) object;
        y2.e item3 = this.e;
        Class type2 = E0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        E0.a item4 = (E0.a) object2;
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
        return new b2.a(item2, item4, item6, item8);
    }

    public Object invoke() {
        b2.a item = this.a();
        return item;
    }
}
