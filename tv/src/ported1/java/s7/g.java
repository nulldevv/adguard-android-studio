package s7;

/** ExtensionRegistryLite.java */
public class g {
    public static final s7.g b;
    public final java.util.Map a;

    static {
        s7.g item = new s7.g(true);
        b = item;
    }

    public g() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.a = hashMap;
    }

    public g(boolean flag) {
        java.util.Map map = java.util.Collections.emptyMap();
        this.a = map;
    }

    public static s7.g c() {
        return s7.g.b;
    }

    public static s7.g d() {
        return new s7.g();
    }

    public final void a(s7.i$f item) {
        java.util.Map map = this.a;
        s7.q item2 = item.b();
        int value = item.d();
        s7.g$a item3 = new s7.g$a((Object) item2, value);
        map.put((Object) item3, (Object) item);
    }

    public s7.i$f b(s7.q item, int value) {
        java.util.Map map = this.a;
        s7.g$a item2 = new s7.g$a((Object) item, value);
        Object object = map.get((Object) item2);
        return (s7.i$f) object;
    }
}
