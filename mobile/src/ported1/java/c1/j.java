package c1;

/** Statistics3.kt */
public final class j {
    public final long a;
    public final long b;
    public final long c;

    public j(long value, long value2, long value3) {
        this.a = value;
        this.b = value2;
        this.c = value3;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c1.j;
            if (flag) {
                c1.j item = (c1.j) object;
                long value = this.a;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    long value4 = this.b;
                    long value5 = item.b;
                    int value6 = Long.compare(value4, value5);
                    if (value6 == 0) {
                        long value7 = this.c;
                        long value8 = item.c;
                        int value9 = Long.compare(value7, value8);
                        if (value9 == 0) {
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
        long value = this.a;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        long value4 = this.b;
        int value5 = Long.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        long value8 = this.c;
        int value9 = Long.hashCode(value8);
        return (value7 + value9);
    }

    public String toString() {
        long value = this.a;
        long value2 = this.b;
        long value3 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Statistics3(first=");
        stringBuilder.append(value);
        stringBuilder.append(", second=");
        stringBuilder.append(value2);
        stringBuilder.append(", third=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
