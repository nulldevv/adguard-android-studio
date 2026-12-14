package c1;

/** DomainRequestsStatisticsData.kt */
public final class g {
    public final String a;
    public long b;
    public long c;
    public long d;

    public g(String domain, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        this.a = domain;
        this.b = value;
        this.c = value2;
        this.d = value3;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.d;
    }

    public final void e(long value, long value2, long value3) {
        long value4 = this.b;
        long value5 = (value4 + value);
        this.b = value5;
        long value6 = this.c;
        long value7 = (value6 + value2);
        this.c = value7;
        long value8 = this.d;
        long value9 = (value8 + value3);
        this.d = value9;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c1.g;
            if (flag) {
                c1.g item = (c1.g) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    long value = this.b;
                    long value2 = item.b;
                    int value3 = Long.compare(value, value2);
                    if (value3 == 0) {
                        long value4 = this.c;
                        long value5 = item.c;
                        int value6 = Long.compare(value4, value5);
                        if (value6 == 0) {
                            long value7 = this.d;
                            long value8 = item.d;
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
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        long value3 = this.b;
        int value4 = Long.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        long value7 = this.c;
        int value8 = Long.hashCode(value7);
        int value9 = (value6 + value8);
        int value10 = (value9 * 31);
        long value11 = this.d;
        int value12 = Long.hashCode(value11);
        return (value10 + value12);
    }

    public String toString() {
        String text = this.a;
        long value = this.b;
        long value2 = this.c;
        long value3 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DomainRequestsStatisticsData(domain=");
        stringBuilder.append(text);
        stringBuilder.append(", blockedAds=");
        stringBuilder.append(value);
        stringBuilder.append(", blockedTrackers=");
        stringBuilder.append(value2);
        stringBuilder.append(", totalRequests=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
