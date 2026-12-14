package c1;

/** LongPoints3.kt */
public final class i {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public i(long value, long value2, long value3, long value4) {
        this.a = value;
        this.b = value2;
        this.c = value3;
        this.d = value4;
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

    public final long d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c1.i;
            if (flag) {
                c1.i item = (c1.i) object;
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
                            long value10 = this.d;
                            long value11 = item.d;
                            int value12 = Long.compare(value10, value11);
                            if (value12 == 0) {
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
        int value10 = (value7 + value9);
        int value11 = (value10 * 31);
        long value12 = this.d;
        int value13 = Long.hashCode(value12);
        return (value11 + value13);
    }

    public String toString() {
        long value = this.a;
        long value2 = this.b;
        long value3 = this.c;
        long value4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LongPoints3(x=");
        stringBuilder.append(value);
        stringBuilder.append(", y1=");
        stringBuilder.append(value2);
        stringBuilder.append(", y2=");
        stringBuilder.append(value3);
        stringBuilder.append(", y3=");
        stringBuilder.append(value4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
