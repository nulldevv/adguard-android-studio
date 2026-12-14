package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$f implements I2.b$d$d, I2.b$d$d$h, I2.b$d$d$m {
    public final String a;
    public final java.util.Date b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final Integer i;
    public final Integer j;

    public b$d$d$f(String text, java.util.Date date, String buyLicenseUrl, String accountUrl, String activateLicenseUrl, String licenseUrl, String adBlockerUrl, String text2, Integer integer, Integer integer2) {
        kotlin.jvm.internal.p.g((Object) buyLicenseUrl, "buyLicenseUrl");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        kotlin.jvm.internal.p.g((Object) activateLicenseUrl, "activateLicenseUrl");
        kotlin.jvm.internal.p.g((Object) licenseUrl, "licenseUrl");
        kotlin.jvm.internal.p.g((Object) adBlockerUrl, "adBlockerUrl");
        this.a = text;
        this.b = date;
        this.c = buyLicenseUrl;
        this.d = accountUrl;
        this.e = activateLicenseUrl;
        this.f = licenseUrl;
        this.g = adBlockerUrl;
        this.h = text2;
        this.i = integer;
        this.j = integer2;
    }

    public String a() {
        return this.h;
    }

    public Integer b() {
        return this.i;
    }

    public java.util.Date c() {
        return this.b;
    }

    public Integer d() {
        return this.j;
    }

    public final String e() {
        return this.d;
    }

    public final String f() {
        return this.e;
    }

    public final String g() {
        return this.g;
    }

    public final String h() {
        return this.c;
    }

    public final String i() {
        return this.a;
    }

    public final String j() {
        return this.f;
    }
}
