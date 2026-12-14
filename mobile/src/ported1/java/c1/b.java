package c1;

/** AggregatedCompanyStatistics.kt */
public final class b {
    public final String a;
    public final String b;
    public final String c;
    public long d;
    public long e;
    public long f;

    public b(String companyName, String companyDisplayName, String url, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) companyDisplayName, "companyDisplayName");
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.a = companyName;
        this.b = companyDisplayName;
        this.c = url;
        this.d = value;
        this.e = value2;
        this.f = value3;
    }

    public final long a() {
        return this.d;
    }

    public final long b() {
        return this.e;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final long e() {
        return this.f;
    }

    public final String f() {
        return this.c;
    }

    public final void g(long value, long value2, long value3) {
        long value4 = this.d;
        long value5 = (value4 + value);
        this.d = value5;
        long value6 = this.e;
        long value7 = (value6 + value2);
        this.e = value7;
        long value8 = this.f;
        long value9 = (value8 + value3);
        this.f = value9;
    }
}
