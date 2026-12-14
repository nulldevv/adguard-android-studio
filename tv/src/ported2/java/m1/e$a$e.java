package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$e extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$e(y2.e item) {
        super(0);
        this.e = item;
    }

    public final b2.h a() {
        y2.e item = this.e;
        Class type = w.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        w.b item2 = (w.b) object;
        y2.e item3 = this.e;
        Class type2 = p2.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p2.e item4 = (p2.e) object2;
        y2.e item5 = this.e;
        Class type3 = p2.M.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        p2.M item6 = (p2.M) object3;
        return new b2.h(item2, item4, item6);
    }

    public Object invoke() {
        b2.h item = this.a();
        return item;
    }
}
