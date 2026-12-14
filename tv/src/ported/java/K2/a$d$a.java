package K2;

/** DnsProvidersParser.kt */
public final class a$d$a implements a3.a {
    public a$d$a() {}

    public a$d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        K2.a$d item2 = this.b(item);
        return item2;
    }

    public K2.a$d b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
        K2.a$f item = K2.a$f.e;
        Object object = view.p("providers", (a3.a) item);
        java.util.Map map = (java.util.Map) object;
        if (map == null) {
            K2.a$b item2 = K2.a$b.e;
            Object object2 = view.p("features", (a3.a) item2);
            java.util.Map map2 = (java.util.Map) object2;
            if (map2 == null) {
                return new K2.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
            }
            ((java.util.Map) linkedHashMap2).putAll(map2);
            return new K2.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
        }
        ((java.util.Map) linkedHashMap).putAll(map);
        K2.a$b item3 = K2.a$b.e;
        Object object3 = view.p("features", (a3.a) item3);
        java.util.Map map3 = (java.util.Map) object3;
        if (map3 == null) {
            return new K2.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
        }
        ((java.util.Map) linkedHashMap2).putAll(map3);
        return new K2.a$d((java.util.Map) linkedHashMap, (java.util.Map) linkedHashMap2);
    }
}
