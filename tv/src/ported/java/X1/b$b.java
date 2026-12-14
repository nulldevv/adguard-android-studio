package X1;

/** TvLicenseOrTrialExpiredViewModel.kt */
public final class b$b {
    public long a;
    public long b;
    public long c;
    public long d;

    public b$b(long value, long value2, long value3, long value4) {
        this.a = value;
        this.b = value2;
        this.c = value3;
        this.d = value4;
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }

    public final long d() {
        return this.b;
    }

    public final void e(long value) {
        this.c = value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof X1.b$b;
            if (flag) {
                X1.b$b item = (X1.b$b) object;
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

    public final void f(long value) {
        this.d = value;
    }

    public final void g(long value) {
        this.a = value;
    }

    public final void h(long value) {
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
        stringBuilder.append("StatisticsConfiguration(savedDataUsage=");
        stringBuilder.append(value);
        stringBuilder.append(", totalBlocked=");
        stringBuilder.append(value2);
        stringBuilder.append(", blockedAds=");
        stringBuilder.append(value3);
        stringBuilder.append(", blockedTrackers=");
        stringBuilder.append(value4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
