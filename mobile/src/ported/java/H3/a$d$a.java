package H3;

/** DnsProvidersParser.kt */
public final class a$d$a implements X3.a {
    public a$d$a() {}

    public a$d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H3.a$d item2 = this.b(item);
        return item2;
    }

    public H3.a$d b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
        H3.a$f item = H3.a$f.e;
        Object object = view.q("providers", (X3.a) item);
        java.util.Map map = (java.util.Map) object;
        if (map == null) {
            H3.a$b item2 = H3.a$b.e;
            Object object2 = view.q("features", (X3.a) item2);
            java.util.Map map2 = (java.util.Map) object2;
            if (map2 == null) {
                return new H3.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
            }
            ((java.util.Map) linkedHashMap2).putAll(map2);
            return new H3.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
        }
        ((java.util.Map) linkedHashMap).putAll(map);
        H3.a$b item3 = H3.a$b.e;
        Object object3 = view.q("features", (X3.a) item3);
        java.util.Map map3 = (java.util.Map) object3;
        if (map3 == null) {
            return new H3.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
        }
        ((java.util.Map) linkedHashMap2).putAll(map3);
        return new H3.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
    }
}
