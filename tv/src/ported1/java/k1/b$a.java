package k1;

/** CompaniesJson.kt */
public final class b$a implements a3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        k1.b item2 = this.b(item);
        return item2;
    }

    public k1.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("timeUpdated");
        if (text != null) {
            e3.d$a item = e3.d.j;
            a3.a item2 = item.d();
            Object object = view.p("categories", item2);
            java.util.Map map = (java.util.Map) object;
            k1.b$a$a item3 = k1.b$a$a.e;
            e3.b item4 = new e3.b((B6.a) item3);
            Object object2 = view.p("trackers", (a3.a) item4);
            java.util.Map map2 = (java.util.Map) object2;
            a3.a item5 = item.d();
            Object object3 = view.p("trackerDomains", item5);
            java.util.Map map3 = (java.util.Map) object3;
            return new k1.b(text, map, map2, map3);
        }
        e3.d$a item6 = e3.d.j;
        a3.a item7 = item6.d();
        Object object4 = view.p("categories", item7);
        java.util.Map map4 = (java.util.Map) object4;
        k1.b$a$a item8 = k1.b$a$a.e;
        e3.b item9 = new e3.b((B6.a) item8);
        Object object5 = view.p("trackers", (a3.a) item9);
        java.util.Map map5 = (java.util.Map) object5;
        a3.a item10 = item6.d();
        Object object6 = view.p("trackerDomains", item10);
        java.util.Map map6 = (java.util.Map) object6;
        return new k1.b("", map4, map5, map6);
    }
}
