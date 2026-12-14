package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$a implements I2.b$d$d, I2.b$d$d$d, I2.b$d$d$h {
    public final N0.k$m a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final N0.k$l g;
    public final String h;

    public b$d$d$a(N0.k$m licenseType, String licenseKey, int value, int value2, String accountUrl, String renewUrl, N0.k$l licenseDuration, String text) {
        kotlin.jvm.internal.p.g((Object) licenseType, "licenseType");
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        kotlin.jvm.internal.p.g((Object) renewUrl, "renewUrl");
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        this.a = licenseType;
        this.b = licenseKey;
        this.c = value;
        this.d = value2;
        this.e = accountUrl;
        this.f = renewUrl;
        this.g = licenseDuration;
        this.h = text;
    }

    public String a() {
        return this.h;
    }

    public Integer b() {
        int value = this.c;
        return Integer.valueOf(value);
    }

    public N0.k$l c() {
        return this.g;
    }

    public Integer d() {
        int value = this.d;
        return Integer.valueOf(value);
    }

    public final String e() {
        return this.e;
    }

    public final String f() {
        return this.b;
    }

    public final N0.k$m g() {
        return this.a;
    }

    public final String h() {
        return this.f;
    }
}
