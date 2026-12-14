package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$b$a extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public b$b$a(y2.e item) {
        super(0);
        this.e = item;
    }

    public final z4.a a() {
        y2.e item = this.e;
        Class type = s3.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s3.d item2 = (s3.d) object;
        z4.b item3 = new z4.b(item2);
        return item3;
    }

    public Object invoke() {
        z4.a item = this.a();
        return item;
    }
}
