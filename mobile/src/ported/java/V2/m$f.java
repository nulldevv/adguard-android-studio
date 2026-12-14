package V2;

/** StatisticsViewModel.kt */
public final class m$f {
    public long a;
    public long b;
    public long c;

    public m$f(long value, long value2, long value3) {
        this.a = value;
        this.b = value2;
        this.c = value3;
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public final void d(long value) {
        this.c = value;
    }

    public final void e(long value) {
        this.a = value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V2.m$f;
            if (flag) {
                V2.m$f item = (V2.m$f) object;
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

    public final void f(long value) {
        this.b = value;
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
        stringBuilder.append("BundleForDnsRequests(savedForDnsRequests=");
        stringBuilder.append(value);
        stringBuilder.append(", uploadedForDnsRequests=");
        stringBuilder.append(value2);
        stringBuilder.append(", downloadedForDnsRequests=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
