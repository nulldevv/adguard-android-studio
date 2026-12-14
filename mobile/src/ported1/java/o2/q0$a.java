package o2;

/** RowCustomization.kt */
public final class q0$a implements o2.q0 {
    public final int a;

    public q0$a(int value) {
        this.a = value;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.q0$a;
            if (flag) {
                o2.q0$a item = (o2.q0$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        return Integer.hashCode(value);
    }

    public String toString() {
        int value = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Icon(resId=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
