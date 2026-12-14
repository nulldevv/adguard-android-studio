package W2;

/** SimplifiedCompanyStatisticsData.kt */
public final class g {
    public final String a;
    public final String b;
    public String c;
    public long d;
    public long e;
    public long f;

    public g(String name, String displayName, String text, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) displayName, "displayName");
        this.a = name;
        this.b = displayName;
        this.c = text;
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
        return this.c;
    }

    public final String e() {
        return this.a;
    }

    public final long f() {
        return this.f;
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
