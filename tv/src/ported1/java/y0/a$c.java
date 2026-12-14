package y0;

/** Adaptation_N96.kt */
public final class a$c {
    public final int a;
    public final boolean b;
    public final boolean c;

    public a$c(int value, boolean flag, boolean flag2) {
        this.a = value;
        this.b = flag;
        this.c = flag2;
    }

    public final boolean a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof y0.a$c;
            if (flag) {
                y0.a$c item = (y0.a$c) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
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

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        boolean flag = this.b;
        int value4 = Boolean.hashCode(flag);
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        boolean flag2 = this.c;
        int value7 = Boolean.hashCode(flag2);
        return (value6 + value7);
    }

    public String toString() {
        int value = this.a;
        boolean flag = this.b;
        boolean flag2 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OldMetaData(id=");
        stringBuilder.append(value);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", trusted=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
