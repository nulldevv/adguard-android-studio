package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$d$c implements I2.b$d$d {
    public final String a;
    public final String b;

    public b$d$d$c(String licenseKey, String accountUrl) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        this.a = licenseKey;
        this.b = accountUrl;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
