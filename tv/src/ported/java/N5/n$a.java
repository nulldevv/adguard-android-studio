package N5;

/** MarkwonVisitorImpl.java */
public class n$a implements N5.l$b {
    public final java.util.Map a;
    public N5.l$a b;

    public n$a() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.a = hashMap;
    }

    public N5.l$b a(Class type, N5.l$c item) {
        if (item != null) {
            java.util.Map map = this.a;
            map.put((Object) type, (Object) item);
            return this;
        }
        java.util.Map map2 = this.a;
        map2.remove((Object) type);
        return this;
    }

    public N5.l b(N5.g item, N5.q item2) {
        N5.l$a item3 = this.b;
        if (item3 != null) {
            N5.t item4 = new N5.t();
            java.util.Map map = this.a;
            java.util.Map map2 = java.util.Collections.unmodifiableMap(map);
            N5.n item5 = new N5.n(item, item2, item4, map2, item3);
            return item5;
        }
        N5.b item6 = new N5.b();
        N5.t item7 = new N5.t();
        java.util.Map map3 = this.a;
        java.util.Map map4 = java.util.Collections.unmodifiableMap(map3);
        N5.n item8 = new N5.n(item, item2, item7, map4, (N5.l$a) item6);
        return item8;
    }
}
