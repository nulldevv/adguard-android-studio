package S2;

/** SecurityCertificateViewModel.kt */
public final class i$d$b$f extends S2.i$d$b {
    public final java.util.Date j;
    public final java.util.Date k;
    public final boolean l;
    public final boolean m;

    public i$d$b$f(java.util.Date personalValidationDate, java.util.Date intermediateValidationDate, J.p item, boolean flag, boolean flag2, boolean flag3, boolean flag4, I5.b$b item2) {
        super(true, true, item, true, flag3, flag4, item2, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) personalValidationDate, "personalValidationDate");
        kotlin.jvm.internal.p.g((Object) intermediateValidationDate, "intermediateValidationDate");
        kotlin.jvm.internal.p.g((Object) item, "rootType");
        kotlin.jvm.internal.p.g((Object) item2, "rawRootType");
        this.j = personalValidationDate;
        this.k = intermediateValidationDate;
        this.l = flag;
        this.m = flag2;
    }

    public final java.util.Date i() {
        return this.k;
    }
}
