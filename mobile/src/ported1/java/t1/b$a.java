package t1;

/** CompaniesJson.kt */
public final class b$a implements X3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        t1.b item2 = this.b(item);
        return item2;
    }

    public t1.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("timeUpdated");
        if (text != null) {
            b4.d$a item = b4.d.j;
            X3.a item2 = item.d();
            Object object = view.q("categories", item2);
            java.util.Map map = (java.util.Map) object;
            t1.b$a$a item3 = t1.b$a$a.e;
            b4.b item4 = new b4.b((t7.a) item3);
            Object object2 = view.q("trackers", (X3.a) item4);
            java.util.Map map2 = (java.util.Map) object2;
            X3.a item5 = item.d();
            Object object3 = view.q("trackerDomains", item5);
            java.util.Map map3 = (java.util.Map) object3;
            return new t1.b(text, map, map2, map3);
        }
        b4.d$a item6 = b4.d.j;
        X3.a item7 = item6.d();
        Object object4 = view.q("categories", item7);
        java.util.Map map4 = (java.util.Map) object4;
        t1.b$a$a item8 = t1.b$a$a.e;
        b4.b item9 = new b4.b((t7.a) item8);
        Object object5 = view.q("trackers", (X3.a) item9);
        java.util.Map map5 = (java.util.Map) object5;
        X3.a item10 = item6.d();
        Object object6 = view.q("trackerDomains", item10);
        java.util.Map map6 = (java.util.Map) object6;
        return new t1.b("", map4, map5, map6);
    }
}
