package O7;

/** CapturedTypeApproximation.kt */
public final class a {
    public final Object a;
    public final Object b;

    public a(Object object, Object object2) {
        this.a = object;
        this.b = object2;
    }

    public final Object a() {
        return this.a;
    }

    public final Object b() {
        return this.b;
    }

    public final Object c() {
        return this.a;
    }

    public final Object d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O7.a;
            if (flag) {
                O7.a item = (O7.a) object;
                Object object2 = this.a;
                Object object3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a(object2, object3);
                if (flag2) {
                    Object object4 = this.b;
                    Object object5 = item.b;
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
        Object object = this.a;
        if (object != null) {
            int value = object.hashCode();
            int value2 = (value * 31);
            Object object2 = this.b;
            if (object2 != null) {
                int value3 = object2.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        Object object3 = this.b;
        if (object3 != null) {
            int value5 = object3.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ApproximationBounds(lower=");
        Object object = this.a;
        stringBuilder.append(object);
        stringBuilder.append(", upper=");
        Object object2 = this.b;
        stringBuilder.append(object2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
