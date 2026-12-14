package m6;

/** MonitoringAnnotations.java */
public final class a {
    public static final m6.a b;
    public final java.util.Map a;

    static {
        m6.a$b item = m6.a.a();
        m6.a item2 = item.a();
        b = item2;
    }

    public a(java.util.Map map) {
        this.a = map;
    }

    public a(java.util.Map map, m6.a$a item) {
        this(map);
    }

    public static m6.a$b a() {
        return new m6.a$b();
    }

    public java.util.Map b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof m6.a;
        if (flag) {
            m6.a item = (m6.a) object;
            java.util.Map map = this.a;
            java.util.Map map2 = item.a;
            return map.equals((Object) map2);
        }
        return false;
    }

    public int hashCode() {
        java.util.Map map = this.a;
        return map.hashCode();
    }

    public String toString() {
        java.util.Map map = this.a;
        return map.toString();
    }
}
