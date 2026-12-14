package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$g implements I2.b$d$d {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final L0.a g;

    public b$d$d$g(String buyLicenseUrl, String accountUrl, String activateLicenseUrl, String activateTrialUrl, String licenseUrl, String adBlockerUrl, L0.a item) {
        kotlin.jvm.internal.p.g((Object) buyLicenseUrl, "buyLicenseUrl");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        kotlin.jvm.internal.p.g((Object) activateLicenseUrl, "activateLicenseUrl");
        kotlin.jvm.internal.p.g((Object) activateTrialUrl, "activateTrialUrl");
        kotlin.jvm.internal.p.g((Object) licenseUrl, "licenseUrl");
        kotlin.jvm.internal.p.g((Object) adBlockerUrl, "adBlockerUrl");
        this.a = buyLicenseUrl;
        this.b = accountUrl;
        this.c = activateLicenseUrl;
        this.d = activateTrialUrl;
        this.e = licenseUrl;
        this.f = adBlockerUrl;
        this.g = item;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.a;
    }

    public final L0.a f() {
        return this.g;
    }

    public final String g() {
        return this.e;
    }
}
