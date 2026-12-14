package W2;

/** AppStatisticsData.kt */
public final class a {
    public final h.d$d a;
    public long b;
    public long c;
    public long d;

    public a(h.d$d app, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) app, "app");
        this.a = app;
        this.b = value;
        this.c = value2;
        this.d = value3;
    }

    public final long a() {
        return this.b;
    }

    public final h.d$d b() {
        return this.a;
    }

    public final long c() {
        return this.d;
    }

    public final long d() {
        return this.c;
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
}
