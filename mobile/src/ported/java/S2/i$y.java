package S2;

/** SecurityCertificateViewModel.kt */
public final class i$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final I5.b e;
    public final int i;
    public final S2.i j;
    public final boolean k;
    public final boolean l;

    public i$y(I5.b item, int value, S2.i item2, boolean flag, boolean flag2) {
        super(2);
        this.e = item;
        this.i = value;
        this.j = item2;
        this.k = flag;
        this.l = flag2;
    }

    public final S2.i$d a(java.util.Date personal, java.util.Date intermediate) {
        kotlin.jvm.internal.p.g((Object) personal, "personal");
        kotlin.jvm.internal.p.g((Object) intermediate, "intermediate");
        J.p$a item = J.p.Companion;
        I5.b item2 = this.e;
        I5.b$c item3 = (I5.b$c) item2;
        I5.b$b item4 = item3.a();
        int value = this.i;
        J.p item5 = item.a(item4, value);
        S2.i item6 = this.j;
        boolean flag = S2.i.a(item6, personal);
        S2.i item7 = this.j;
        boolean flag2 = S2.i.a(item7, intermediate);
        boolean flag3 = this.k;
        boolean flag4 = this.l;
        I5.b item8 = this.e;
        I5.b$c item9 = (I5.b$c) item8;
        I5.b$b item10 = item9.a();
        S2.i$d$b$j item11 = new S2.i$d$b$j(personal, intermediate, item5, flag, flag2, flag3, flag4, item10);
        return item11;
    }

    public Object invoke(Object object, Object object2) {
        java.util.Date date = (java.util.Date) object;
        java.util.Date date2 = (java.util.Date) object2;
        S2.i$d item = this.a(date, date2);
        return item;
    }
}
