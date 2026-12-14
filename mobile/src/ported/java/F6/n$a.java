package F6;

/** MarkwonVisitorImpl.java */
public class n$a implements F6.l$b {
    public final java.util.Map a;
    public F6.l$a b;

    public n$a() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.a = hashMap;
    }

    public F6.l$b a(Class type, F6.l$c item) {
        if (item != null) {
            java.util.Map map = this.a;
            map.put((Object) type, (Object) item);
            return this;
        }
        java.util.Map map2 = this.a;
        map2.remove((Object) type);
        return this;
    }

    public F6.l b(F6.g item, F6.q item2) {
        F6.l$a item3 = this.b;
        if (item3 != null) {
            F6.t item4 = new F6.t();
            java.util.Map map = this.a;
            java.util.Map map2 = java.util.Collections.unmodifiableMap(map);
            F6.n item5 = new F6.n(item, item2, item4, map2, item3);
            return item5;
        }
        F6.b item6 = new F6.b();
        F6.t item7 = new F6.t();
        java.util.Map map3 = this.a;
        java.util.Map map4 = java.util.Collections.unmodifiableMap(map3);
        F6.n item8 = new F6.n(item, item2, item7, map4, (F6.l$a) item6);
        return item8;
    }
}
