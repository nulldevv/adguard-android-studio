package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$e1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$e1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final s2.p a() {
        v3.e item = this.e;
        Class type = J3.t.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        J3.t item2 = (J3.t) object;
        v3.e item3 = this.e;
        Class type2 = I.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        I.a item4 = (I.a) object2;
        s2.p item5 = new s2.p(item2, item4, (s2.m) null, 4, (kotlin.jvm.internal.h) null);
        return item5;
    }

    public Object invoke() {
        s2.p item = this.a();
        return item;
    }
}
