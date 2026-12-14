package m6;

/** MonitoringAnnotations.java */
public final class a$b {
    public java.util.HashMap a;

    public a$b() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.a = hashMap;
    }

    public m6.a a() {
        java.util.HashMap hashMap = this.a;
        if (hashMap == null) {
            IllegalStateException illegalStateException = new IllegalStateException("cannot call build() twice");
            throw illegalStateException;
        }
        java.util.HashMap hashMap2 = this.a;
        java.util.Map map = java.util.Collections.unmodifiableMap((java.util.Map) hashMap2);
        m6.a item = new m6.a(map, (m6.a$a) null);
        this.a = null;
        return item;
    }
}
