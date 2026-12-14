package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$M1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v3.g i;

    public d$c$M1(v3.e item, v3.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final r0.a a() {
        v3.e item = this.e;
        Class type = n4.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        n4.g item2 = (n4.g) object;
        v3.g item3 = this.i;
        android.content.Context context = item3.a();
        v3.e item4 = this.e;
        Class type2 = f3.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        f3.f item5 = (f3.f) object2;
        v3.e item6 = this.e;
        Class type3 = r0.g.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        r0.g item7 = (r0.g) object3;
        v1.d$c$M1$a item8 = v1.d$c$M1$a.e;
        r0.h item9 = new r0.h(item2, context, item5, item7, (kotlin.jvm.functions.Function1) item8);
        return item9;
    }

    public Object invoke() {
        r0.a item = this.a();
        return item;
    }
}
