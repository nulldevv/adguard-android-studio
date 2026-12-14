package V2;

/** AllApplicationsStatisticsViewModel.kt */
public final class a$a {
    public final String a;
    public final String b;
    public long c;
    public long d;
    public long e;

    public a$a(String packageName, String title, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) title, "title");
        this.a = packageName;
        this.b = title;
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

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.e;
    }
}
