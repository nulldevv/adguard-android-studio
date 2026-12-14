package m6;

/** Tuples.kt */
public final class n implements java.io.Serializable {
    public final Object e;
    public final Object i;

    public n(Object object, Object object2) {
        this.e = object;
        this.i = object2;
    }

    public final Object a() {
        return this.e;
    }

    public final Object b() {
        return this.i;
    }

    public final Object c() {
        return this.e;
    }

    public final Object d() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof m6.n;
            if (flag) {
                m6.n item = (m6.n) object;
                Object object2 = this.e;
                Object object3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a(object2, object3);
                if (flag2) {
                    Object object4 = this.i;
                    Object object5 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a(object4, object5);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object object = this.e;
        if (object != null) {
            int value = object.hashCode();
            int value2 = (value * 31);
            Object object2 = this.i;
            if (object2 != null) {
                int value3 = object2.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        Object object3 = this.i;
        if (object3 != null) {
            int value5 = object3.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 40);
        Object object = this.e;
        stringBuilder.append(object);
        stringBuilder.append(", ");
        Object object2 = this.i;
        stringBuilder.append(object2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
