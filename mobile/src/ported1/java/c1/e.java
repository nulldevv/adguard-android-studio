package c1;

/** CompanyRequestsStatisticsData.kt */
public final class e {
    public final t1.c a;
    public String b;
    public long c;
    public long d;
    public long e;

    public e(t1.c company, String text, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) company, "company");
        this.a = company;
        this.b = text;
        this.c = value;
        this.d = value2;
        this.e = value3;
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.d;
    }

    public final t1.c c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.e;
    }
}
