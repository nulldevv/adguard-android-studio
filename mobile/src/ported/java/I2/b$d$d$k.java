package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$k implements I2.b$d$d, I2.b$d$d$d, I2.b$d$d$h {
    public final int a;
    public final int b;
    public final String c;
    public final N0.k$r d;
    public final N0.k$q e;
    public final String f;
    public final String g;
    public final String h;
    public final N0.k$l i;
    public final String j;

    public b$d$d$k(int value, int value2, String licenseKey, N0.k$r subscriptionType, N0.k$q duration, String text, String accountUrl, String renewUrl, N0.k$l licenseDuration, String text2) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) subscriptionType, "subscriptionType");
        kotlin.jvm.internal.p.g((Object) duration, "duration");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        kotlin.jvm.internal.p.g((Object) renewUrl, "renewUrl");
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        this.a = value;
        this.b = value2;
        this.c = licenseKey;
        this.d = subscriptionType;
        this.e = duration;
        this.f = text;
        this.g = accountUrl;
        this.h = renewUrl;
        this.i = licenseDuration;
        this.j = text2;
    }

    public String a() {
        return this.j;
    }

    public Integer b() {
        int value = this.a;
        return Integer.valueOf(value);
    }

    public N0.k$l c() {
        return this.i;
    }

    public Integer d() {
        int value = this.b;
        return Integer.valueOf(value);
    }

    public final String e() {
        return this.g;
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.c;
    }

    public final String h() {
        return this.h;
    }

    public final N0.k$r i() {
        return this.d;
    }
}
