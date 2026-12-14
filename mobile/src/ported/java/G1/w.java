package G1;

/** PortRange_N85_7efee084.kt */
public final class w implements X3.b {
    public static final G1.w$a j;
    public final int e;
    public final int i;

    static {
        G1.w$a item = new G1.w$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public w() {
        this(0, 0);
    }

    public w(int value, int value2) {
        this.e = value;
        this.i = value2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof G1.w;
            if (flag) {
                G1.w item = (G1.w) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    int value3 = this.i;
                    int value4 = item.i;
                    if (value3 == value4) {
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
        int value4 = this.i;
        int value5 = Integer.hashCode(value4);
        return (value3 + value5);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.j("firstPort", integer);
        int value2 = this.i;
        Integer integer2 = Integer.valueOf(value2);
        view.j("lastPort", integer2);
    }

    public String toString() {
        int value = this.e;
        int value2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PortRange_N85_7efee084(firstPort=");
        stringBuilder.append(value);
        stringBuilder.append(", lastPort=");
        stringBuilder.append(value2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
