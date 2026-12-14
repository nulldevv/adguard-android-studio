package t1;

/** CompaniesDescriptionsJson.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        t1.a item2 = this.b(item);
        return item2;
    }

    public t1.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        t1.a$a$a item = t1.a$a$a.e;
        b4.b item2 = new b4.b((t7.a) item);
        Object object = view.q("companies", (X3.a) item2);
        java.util.Map map = (java.util.Map) object;
        return new t1.a(map);
    }
}
