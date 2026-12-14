package F6;

/** MarkwonSpansFactoryImpl.java */
public class k implements F6.j {
    public final java.util.Map a;

    public k(java.util.Map map) {
        this.a = map;
    }

    public F6.s get(Class type) {
        java.util.Map map = this.a;
        Object object = map.get((Object) type);
        return (F6.s) object;
    }
}
