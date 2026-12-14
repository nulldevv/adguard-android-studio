package D4;

/** Acts.kt */
public final class a implements java.io.Serializable {
    public final int e;
    public final y4.a i;

    public a(int value, y4.a type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        this.e = value;
        this.i = type;
    }

    public final int a() {
        return this.e;
    }

    public final y4.a b() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof D4.a;
            if (flag) {
                D4.a item = (D4.a) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    y4.a item2 = this.i;
                    y4.a item3 = item.i;
                    if (item2 == item3) {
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
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        y4.a item = this.i;
        int value4 = item.hashCode();
        return (value3 + value4);
    }

    public String toString() {
        int value = this.e;
        y4.a item = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActMeta(id=");
        stringBuilder.append(value);
        stringBuilder.append(", type=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
