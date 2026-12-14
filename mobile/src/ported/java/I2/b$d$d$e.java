package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$e implements I2.b$d$d, I2.b$d$d$d, I2.b$d$d$h {
    public final int a;
    public final int b;
    public final String c;
    public final N0.k$m d;
    public final String e;
    public final String f;
    public final String g;
    public final N0.k$l h;
    public final String i;

    public b$d$d$e(int value, int value2, String licenseKey, N0.k$m licenseType, String text, String accountUrl, String renewUrl, N0.k$l licenseDuration, String text2) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) licenseType, "licenseType");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        kotlin.jvm.internal.p.g((Object) renewUrl, "renewUrl");
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        this.a = value;
        this.b = value2;
        this.c = licenseKey;
        this.d = licenseType;
        this.e = text;
        this.f = accountUrl;
        this.g = renewUrl;
        this.h = licenseDuration;
        this.i = text2;
    }

    public String a() {
        return this.i;
    }

    public Integer b() {
        int value = this.a;
        return Integer.valueOf(value);
    }

    public N0.k$l c() {
        return this.h;
    }

    public Integer d() {
        int value = this.b;
        return Integer.valueOf(value);
    }

    public final String e() {
        return this.f;
    }

    public final String f() {
        return this.e;
    }

    public final String g() {
        return this.c;
    }

    public final N0.k$m h() {
        return this.d;
    }

    public final String i() {
        return this.g;
    }
}
