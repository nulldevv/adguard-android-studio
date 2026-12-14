package i5;

/** MonitoringAnnotations.java */
public final class a {
    public static final i5.a b;
    public final java.util.Map a;

    static {
        i5.a$b item = i5.a.a();
        i5.a item2 = item.a();
        b = item2;
    }

    public a(java.util.Map map) {
        this.a = map;
    }

    public a(java.util.Map map, i5.a$a item) {
        this(map);
    }

    public static i5.a$b a() {
        return new i5.a$b();
    }

    public java.util.Map b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof i5.a;
        if (flag) {
            i5.a item = (i5.a) object;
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
