package S2;

/** SecurityCertificateViewModel.kt */
public final class i$d$a$a extends S2.i$d$a {
    public final java.util.Date e;
    public final boolean f;

    public i$d$a$a(java.util.Date personalValidationDate, boolean flag, boolean flag2, boolean flag3) {
        super(true, flag2, flag3, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) personalValidationDate, "personalValidationDate");
        this.e = personalValidationDate;
        this.f = flag;
    }

    public final boolean e() {
        return this.f;
    }

    public final java.util.Date f() {
        return this.e;
    }
}
