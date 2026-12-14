package m1;

/** BaseRespawnConfigurator.kt */
public final class d$b$a extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final m1.d i;

    public d$b$a(y2.e item, m1.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final h.k a() {
        y2.e item = this.e;
        Class type = s3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s3.a item2 = (s3.a) object;
        y2.e item3 = this.e;
        Class type2 = s3.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        s3.d item4 = (s3.d) object2;
        m1.d item5 = this.i;
        F2.f item6 = m1.d.B(item5);
        return new h.k(item2, item4, item6);
    }

    public Object invoke() {
        h.k item = this.a();
        return item;
    }
}
