package S2;

/** SecurityCertificateViewModel.kt */
public final class i$d$b$b extends S2.i$d$b {
    public final java.util.Date j;
    public final boolean k;

    public i$d$b$b(java.util.Date intermediateValidationDate, J.p item, boolean flag, boolean flag2, boolean flag3, I5.b$b item2) {
        super(false, true, item, true, flag2, flag3, item2, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) intermediateValidationDate, "intermediateValidationDate");
        kotlin.jvm.internal.p.g((Object) item, "rootType");
        kotlin.jvm.internal.p.g((Object) item2, "rawRootType");
        this.j = intermediateValidationDate;
        this.k = flag;
    }

    public final boolean i() {
        return this.k;
    }

    public final java.util.Date j() {
        return this.j;
    }
}
