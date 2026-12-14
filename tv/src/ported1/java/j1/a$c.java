package j1;

/** FilterLocalizationsJson.kt */
public final class a$c implements a3.a {
    public a$c() {}

    public a$c(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        j1.a item2 = this.b(item);
        return item2;
    }

    public j1.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        a3.a item = j1.a.a();
        Object object = view.p("filters", item);
        java.util.Map map = (java.util.Map) object;
        if (map != null) {
            a3.a item2 = j1.a.a();
            Object object2 = view.p("tags", item2);
            java.util.Map map2 = (java.util.Map) object2;
            if (map2 != null) {
                return new j1.a(map, map2);
            }
            java.util.Map map3 = n6.L.h();
            return new j1.a(map, map3);
        }
        java.util.Map map4 = n6.L.h();
        a3.a item3 = j1.a.a();
        Object object3 = view.p("tags", item3);
        java.util.Map map5 = (java.util.Map) object3;
        if (map5 != null) {
            return new j1.a(map4, map5);
        }
        java.util.Map map6 = n6.L.h();
        return new j1.a(map4, map6);
    }
}
