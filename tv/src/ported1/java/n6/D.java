package n6;

/** Maps.kt */
public final class D implements java.util.Map, java.io.Serializable, C6.a {
    public static final n6.D e;

    static {
        n6.D item = new n6.D();
        e = item;
    }

    public D() {}

    public boolean a(Void value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        return false;
    }

    public Void b(Object object) {
        return null;
    }

    public java.util.Set c() {
        n6.E item = n6.E.e;
        return item;
    }

    public void clear() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean containsKey(Object object) {
        return false;
    }

    public final boolean containsValue(Object object) {
        boolean flag = object instanceof Void;
        if (flag) {
            Void item = (Void) object;
            return this.a(item);
        }
        return false;
    }

    public java.util.Set d() {
        n6.E item = n6.E.e;
        return item;
    }

    public int e() {
        return 0;
    }

    public final java.util.Set entrySet() {
        return this.c();
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof java.util.Map;
        if (!flag) {
            return false;
        }
        java.util.Map map = (java.util.Map) object;
        boolean flag2 = map.isEmpty();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public java.util.Collection g() {
        n6.C item = n6.C.e;
        return item;
    }

    public Object get(Object object) {
        Void item = this.b(object);
        return item;
    }

    public Void h(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public int hashCode() {
        return 0;
    }

    public boolean isEmpty() {
        return true;
    }

    public final java.util.Set keySet() {
        return this.d();
    }

    public Object put(Object object, Object object2) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public void putAll(java.util.Map map) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public Object remove(Object object) {
        Void item = this.h(object);
        return item;
    }

    public final int size() {
        return this.e();
    }

    public String toString() {
        return "{}";
    }

    public final java.util.Collection values() {
        return this.g();
    }
}
