package c1;

/** AppRequestsStatisticsData.kt */
public final class c {
    public final String a;
    public long b;
    public long c;
    public long d;

    public c(String appName, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) appName, "appName");
        this.a = appName;
        this.b = value;
        this.c = value2;
        this.d = value3;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.d;
    }

    public final long c() {
        return this.c;
    }

    public final void d(long value, long value2, long value3) {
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
}
