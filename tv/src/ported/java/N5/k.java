package N5;

/** MarkwonSpansFactoryImpl.java */
public class k implements N5.j {
    public final java.util.Map a;

    public k(java.util.Map map) {
        this.a = map;
    }

    public N5.s get(Class type) {
        java.util.Map map = this.a;
        Object object = map.get((Object) type);
        return (N5.s) object;
    }
}
