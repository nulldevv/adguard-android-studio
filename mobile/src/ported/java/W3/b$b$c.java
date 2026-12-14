package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$b$c extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public b$b$c(v3.e item) {
        super(0);
        this.e = item;
    }

    public final D5.c a() {
        v3.e item = this.e;
        Class type = D5.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        D5.a item2 = (D5.a) object;
        v3.e item3 = this.e;
        Class type2 = D5.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        D5.d item4 = (D5.d) object2;
        java.util.Locale locale = java.util.Locale.US;
        kotlin.jvm.internal.p.f((Object) locale, "US");
        x5.h item5 = new x5.h(locale);
        return new D5.c(item2, item4, (x5.g) item5);
    }

    public Object invoke() {
        D5.c item = this.a();
        return item;
    }
}
