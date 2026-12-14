package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$i implements I2.b$d$d, I2.b$d$d$d, I2.b$d$d$h {
    public final N0.k$l a;
    public final int b;
    public final int c;
    public final String d;
    public final N0.k$m e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;

    public b$d$d$i(N0.k$l licenseDuration, int value, int value2, String licenseKey, N0.k$m licenseType, String text, String accountUrl, String renewUrl, String text2, boolean flag) {
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) licenseType, "licenseType");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        kotlin.jvm.internal.p.g((Object) renewUrl, "renewUrl");
        this.a = licenseDuration;
        this.b = value;
        this.c = value2;
        this.d = licenseKey;
        this.e = licenseType;
        this.f = text;
        this.g = accountUrl;
        this.h = renewUrl;
        this.i = text2;
        this.j = flag;
    }

    public String a() {
        return this.i;
    }

    public Integer b() {
        int value = this.b;
        return Integer.valueOf(value);
    }

    public N0.k$l c() {
        return this.a;
    }

    public Integer d() {
        int value = this.c;
        return Integer.valueOf(value);
    }

    public final String e() {
        return this.g;
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.d;
    }

    public final N0.k$m h() {
        return this.e;
    }

    public final boolean i() {
        return this.j;
    }

    public final String j() {
        return this.h;
    }
}
