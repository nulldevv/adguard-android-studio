package t8;

/** BasicMarkerFactory.java */
public class b implements r8.b {
    public final java.util.concurrent.ConcurrentMap a;

    public b() {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.a = concurrentHashMap;
    }

    public r8.f a(String text) {
        if (text == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Marker name cannot be null");
            throw illegalArgumentException;
        }
        java.util.concurrent.ConcurrentMap concurrentMap = this.a;
        Object object = ((java.util.Map) concurrentMap).get((Object) text);
        r8.f item = (r8.f) object;
        if (item != null) {
            return item;
        }
        t8.a item2 = new t8.a(text);
        java.util.concurrent.ConcurrentMap concurrentMap2 = this.a;
        Object object2 = concurrentMap2.putIfAbsent((Object) text, (Object) item2);
        r8.f item3 = (r8.f) object2;
        if (item3 == null) {
            return item2;
        }
        return item3;
    }
}
