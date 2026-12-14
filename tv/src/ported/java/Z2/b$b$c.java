package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$b$c extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public b$b$c(y2.e item) {
        super(0);
        this.e = item;
    }

    public final z4.c a() {
        y2.e item = this.e;
        Class type = z4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        z4.a item2 = (z4.a) object;
        y2.e item3 = this.e;
        Class type2 = z4.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        z4.d item4 = (z4.d) object2;
        java.util.Locale locale = java.util.Locale.US;
        kotlin.jvm.internal.p.e((Object) locale, "US");
        t4.h item5 = new t4.h(locale);
        return new z4.c(item2, item4, (t4.g) item5);
    }

    public Object invoke() {
        z4.c item = this.a();
        return item;
    }
}
