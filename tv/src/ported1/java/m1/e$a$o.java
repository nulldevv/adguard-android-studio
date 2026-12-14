package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$o extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$o(y2.e item) {
        super(0);
        this.e = item;
    }

    public final b2.q a() {
        y2.e item = this.e;
        Class type = E0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E0.a item2 = (E0.a) object;
        y2.e item3 = this.e;
        Class type2 = s1.h.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        s1.h item4 = (s1.h) object2;
        y2.e item5 = this.e;
        Class type3 = U0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        U0.a item6 = (U0.a) object3;
        y2.e item7 = this.e;
        Class type4 = p2.M.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.M item8 = (p2.M) object4;
        return new b2.q(item2, item4, item6, item8);
    }

    public Object invoke() {
        b2.q item = this.a();
        return item;
    }
}
