package q9;

/** BasicMarkerFactory.java */
public class b implements o9.b {
    public final java.util.concurrent.ConcurrentMap a;

    public b() {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.a = concurrentHashMap;
    }

    public o9.f a(String text) {
        if (text == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Marker name cannot be null");
            throw illegalArgumentException;
        }
        java.util.concurrent.ConcurrentMap concurrentMap = this.a;
        Object object = ((java.util.Map) concurrentMap).get((Object) text);
        o9.f item = (o9.f) object;
        if (item != null) {
            return item;
        }
        q9.a item2 = new q9.a(text);
        java.util.concurrent.ConcurrentMap concurrentMap2 = this.a;
        Object object2 = concurrentMap2.putIfAbsent((Object) text, (Object) item2);
        o9.f item3 = (o9.f) object2;
        if (item3 == null) {
            return item2;
        }
        return item3;
    }
}
