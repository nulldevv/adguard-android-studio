package N5;

/** MarkwonSpansFactoryImpl.java */
public class k$a implements N5.j$a {
    public final java.util.Map a;

    public k$a() {
        java.util.HashMap hashMap = new java.util.HashMap(3);
        this.a = hashMap;
    }

    public N5.j$a a(Class type, N5.s item) {
        if (item != null) {
            java.util.Map map = this.a;
            map.put((Object) type, (Object) item);
            return this;
        }
        java.util.Map map2 = this.a;
        map2.remove((Object) type);
        return this;
    }

    public N5.j build() {
        java.util.Map map = this.a;
        java.util.Map map2 = java.util.Collections.unmodifiableMap(map);
        N5.k item = new N5.k(map2);
        return item;
    }
}
