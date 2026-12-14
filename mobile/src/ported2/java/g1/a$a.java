package g1;

/** CurrentProtectionSessionStrategy.kt */
public final class a$a implements java.io.Serializable {
    public final long e;
    public final long i;
    public final long j;
    public final long k;

    public a$a(long value, long value2, long value3, long value4) {
        this.e = value;
        this.i = value2;
        this.j = value3;
        this.k = value4;
    }

    public final long a() {
        return this.e;
    }

    public final long b() {
        return this.j;
    }

    public final long c() {
        return this.i;
    }

    public final long d() {
        return this.k;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof g1.a$a;
            if (flag) {
                g1.a$a item = (g1.a$a) object;
                long value = this.e;
                long value2 = item.e;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    long value4 = this.i;
                    long value5 = item.i;
                    int value6 = Long.compare(value4, value5);
                    if (value6 == 0) {
                        long value7 = this.j;
                        long value8 = item.j;
                        int value9 = Long.compare(value7, value8);
                        if (value9 == 0) {
                            long value10 = this.k;
                            long value11 = item.k;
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
        long value = this.e;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        long value4 = this.i;
        int value5 = Long.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        long value8 = this.j;
        int value9 = Long.hashCode(value8);
        int value10 = (value7 + value9);
        int value11 = (value10 * 31);
        long value12 = this.k;
        int value13 = Long.hashCode(value12);
        return (value11 + value13);
    }

    public String toString() {
        long value = this.e;
        long value2 = this.i;
        long value3 = this.j;
        long value4 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataChanged(blockedAdsCount=");
        stringBuilder.append(value);
        stringBuilder.append(", blockedTrackersCount=");
        stringBuilder.append(value2);
        stringBuilder.append(", blockedThreatsCount=");
        stringBuilder.append(value3);
        stringBuilder.append(", saved=");
        stringBuilder.append(value4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
