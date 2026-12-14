package m6;

/** Tuples.kt */
public final class s implements java.io.Serializable {
    public final Object e;
    public final Object i;
    public final Object j;

    public s(Object object, Object object2, Object object3) {
        this.e = object;
        this.i = object2;
        this.j = object3;
    }

    public final Object a() {
        return this.e;
    }

    public final Object b() {
        return this.i;
    }

    public final Object c() {
        return this.j;
    }

    public final Object d() {
        return this.e;
    }

    public final Object e() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof m6.s;
            if (flag) {
                m6.s item = (m6.s) object;
                Object object2 = this.e;
                Object object3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a(object2, object3);
                if (flag2) {
                    Object object4 = this.i;
                    Object object5 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a(object4, object5);
                    if (flag3) {
                        Object object6 = this.j;
                        Object object7 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.a(object6, object7);
                        if (flag4) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final Object f() {
        return this.j;
    }

    public int hashCode() {
        Object object = this.e;
        if (object != null) {
            int value = object.hashCode();
            int value2 = (value * 31);
            Object object2 = this.i;
            if (object2 != null) {
                int value3 = object2.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                Object object3 = this.j;
                if (object3 != null) {
                    int value6 = object3.hashCode();
                    return (value5 + value6);
                }
                return (value5 + 0);
            }
            int value7 = (value2 + 0);
            int value8 = (value7 * 31);
            Object object4 = this.j;
            if (object4 != null) {
                int value9 = object4.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (0 * 31);
        Object object5 = this.i;
        if (object5 != null) {
            int value11 = object5.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            Object object6 = this.j;
            if (object6 != null) {
                int value14 = object6.hashCode();
                return (value13 + value14);
            }
            return (value13 + 0);
        }
        int value15 = (value10 + 0);
        int value16 = (value15 * 31);
        Object object7 = this.j;
        if (object7 != null) {
            int value17 = object7.hashCode();
            return (value16 + value17);
        }
        return (value16 + 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 40);
        Object object = this.e;
        stringBuilder.append(object);
        stringBuilder.append(", ");
        Object object2 = this.i;
        stringBuilder.append(object2);
        stringBuilder.append(", ");
        Object object3 = this.j;
        stringBuilder.append(object3);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
