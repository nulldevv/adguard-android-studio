package n6;

/** IndexedValue.kt */
public final class F {
    public final int a;
    public final Object b;

    public F(int value, Object object) {
        this.a = value;
        this.b = object;
    }

    public final int a() {
        return this.a;
    }

    public final Object b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final Object d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof n6.F;
            if (flag) {
                n6.F item = (n6.F) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    Object object2 = this.b;
                    Object object3 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a(object2, object3);
                    if (flag2) {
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        Object object = this.b;
        if (object != null) {
            int value4 = object.hashCode();
            return (value3 + value4);
        }
        return (value3 + 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IndexedValue(index=");
        int value = this.a;
        stringBuilder.append(value);
        stringBuilder.append(", value=");
        Object object = this.b;
        stringBuilder.append(object);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
