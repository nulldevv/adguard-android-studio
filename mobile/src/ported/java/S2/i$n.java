package S2;

/** SecurityCertificateViewModel.kt */
public final class i$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final S2.i e;
    public final boolean i;
    public final boolean j;

    public i$n(S2.i item, boolean flag, boolean flag2) {
        super(1);
        this.e = item;
        this.i = flag;
        this.j = flag2;
    }

    public final S2.i$d a(java.util.Date it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S2.i item = this.e;
        boolean flag = S2.i.a(item, it);
        boolean flag2 = this.i;
        boolean flag3 = this.j;
        S2.i$d$a$a item2 = new S2.i$d$a$a(it, flag, flag2, flag3);
        return item2;
    }

    public Object invoke(Object object) {
        java.util.Date date = (java.util.Date) object;
        S2.i$d item = this.a(date);
        return item;
    }
}
