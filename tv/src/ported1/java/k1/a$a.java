package k1;

/** CompaniesDescriptionsJson.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        k1.a item2 = this.b(item);
        return item2;
    }

    public k1.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        k1.a$a$a item = k1.a$a$a.e;
        e3.b item2 = new e3.b((B6.a) item);
        Object object = view.p("companies", (a3.a) item2);
        java.util.Map map = (java.util.Map) object;
        return new k1.a(map);
    }
}
