package V2;

/** AllCompaniesStatisticsViewModel.kt */
public final class b$a {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;

    public b$a(String name, String displayName, String text, long value, long value2, long value3) {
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
}
