package k8;

/** ExtensionRegistryLite.java */
public class g {
    public static final k8.g b;
    public final java.util.Map a;

    static {
        k8.g item = new k8.g(true);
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

    public static k8.g c() {
        return k8.g.b;
    }

    public static k8.g d() {
        return new k8.g();
    }

    public final void a(k8.i$f item) {
        java.util.Map map = this.a;
        k8.q item2 = item.b();
        int value = item.d();
        k8.g$a item3 = new k8.g$a((Object) item2, value);
        map.put((Object) item3, (Object) item);
    }

    public k8.i$f b(k8.q item, int value) {
        java.util.Map map = this.a;
        k8.g$a item2 = new k8.g$a((Object) item, value);
        Object object = map.get((Object) item2);
        return (k8.i$f) object;
    }
}
