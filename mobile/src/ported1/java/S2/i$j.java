package S2;

/** SecurityCertificateViewModel.kt */
public final class i$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final J.p e;
    public final S2.i i;
    public final boolean j;
    public final boolean k;
    public final I5.b l;

    public i$j(J.p item, S2.i item2, boolean flag, boolean flag2, I5.b item3) {
        super(2);
        this.e = item;
        this.i = item2;
        this.j = flag;
        this.k = flag2;
        this.l = item3;
    }

    public final S2.i$d a(java.util.Date personal, java.util.Date intermediate) {
        kotlin.jvm.internal.p.g((Object) personal, "personal");
        kotlin.jvm.internal.p.g((Object) intermediate, "intermediate");
        J.p item = this.e;
        S2.i item2 = this.i;
        boolean flag = S2.i.a(item2, personal);
        S2.i item3 = this.i;
        boolean flag2 = S2.i.a(item3, intermediate);
        boolean flag3 = this.j;
        boolean flag4 = this.k;
        I5.b item4 = this.l;
        I5.b$c item5 = (I5.b$c) item4;
        I5.b$b item6 = item5.a();
        S2.i$d$b$c item7 = new S2.i$d$b$c(personal, intermediate, item, flag, flag2, flag3, flag4, item6);
        return item7;
    }

    public Object invoke(Object object, Object object2) {
        java.util.Date date = (java.util.Date) object;
        java.util.Date date2 = (java.util.Date) object2;
        S2.i$d item = this.a(date, date2);
        return item;
    }
}
