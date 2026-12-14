package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$j implements I2.b$d$d, I2.b$d$d$d, I2.b$d$d$h {
    public final N0.k$r a;
    public final N0.k$l b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public b$d$d$j(N0.k$r subscriptionType, N0.k$l licenseDuration, int value, int value2, String licenseKey, String text, String accountUrl, String renewUrl, String text2) {
        kotlin.jvm.internal.p.g((Object) subscriptionType, "subscriptionType");
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        kotlin.jvm.internal.p.g((Object) renewUrl, "renewUrl");
        this.a = subscriptionType;
        this.b = licenseDuration;
        this.c = value;
        this.d = value2;
        this.e = licenseKey;
        this.f = text;
        this.g = accountUrl;
        this.h = renewUrl;
        this.i = text2;
    }

    public String a() {
        return this.i;
    }

    public Integer b() {
        int value = this.c;
        return Integer.valueOf(value);
    }

    public N0.k$l c() {
        return this.b;
    }

    public Integer d() {
        int value = this.d;
        return Integer.valueOf(value);
    }

    public final String e() {
        return this.g;
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.e;
    }

    public final String h() {
        return this.h;
    }

    public final N0.k$r i() {
        return this.a;
    }
}
