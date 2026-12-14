package r1;

/** FilterLocalizationsJson.kt */
public final class a$c implements X3.a {
    public a$c() {}

    public a$c(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        r1.a item2 = this.b(item);
        return item2;
    }

    public r1.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        X3.a item = r1.a.a();
        Object object = view.q("filters", item);
        java.util.Map map = (java.util.Map) object;
        if (map != null) {
            X3.a item2 = r1.a.a();
            Object object2 = view.q("tags", item2);
            java.util.Map map2 = (java.util.Map) object2;
            if (map2 != null) {
                return new r1.a(map, map2);
            }
            java.util.Map map3 = f7.L.h();
            return new r1.a(map, map3);
        }
        java.util.Map map4 = f7.L.h();
        X3.a item3 = r1.a.a();
        Object object3 = view.q("tags", item3);
        java.util.Map map5 = (java.util.Map) object3;
        if (map5 != null) {
            return new r1.a(map4, map5);
        }
        java.util.Map map6 = f7.L.h();
        return new r1.a(map4, map6);
    }
}
