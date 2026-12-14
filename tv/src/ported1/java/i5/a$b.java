package i5;

/** MonitoringAnnotations.java */
public final class a$b {
    public java.util.HashMap a;

    public a$b() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.a = hashMap;
    }

    public i5.a a() {
        java.util.HashMap hashMap = this.a;
        if (hashMap == null) {
            IllegalStateException illegalStateException = new IllegalStateException("cannot call build() twice");
            throw illegalStateException;
        }
        java.util.HashMap hashMap2 = this.a;
        java.util.Map map = java.util.Collections.unmodifiableMap((java.util.Map) hashMap2);
        i5.a item = new i5.a(map, (i5.a$a) null);
        this.a = null;
        return item;
    }
}
