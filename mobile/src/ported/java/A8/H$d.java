package A8;

/** KotlinTypeFactory.kt */
public final class H$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A8.h0 e;
    public final java.util.List i;
    public final A8.d0 j;
    public final boolean k;
    public final t8.h l;

    public H$d(A8.h0 item, java.util.List list, A8.d0 item2, boolean flag, t8.h item3) {
        super(1);
        this.e = item;
        this.i = list;
        this.j = item2;
        this.k = flag;
        this.l = item3;
    }

    public final A8.O a(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.H item = A8.H.a;
        A8.h0 item2 = this.e;
        java.util.List list = this.i;
        A8.H$b item3 = A8.H.a(item, item2, kotlinTypeRefiner, list);
        if (item3 != null) {
            A8.O item4 = item3.a();
            if (item4 == null) {
                A8.d0 item5 = this.j;
                A8.h0 item6 = item3.b();
                kotlin.jvm.internal.p.d((Object) item6);
                java.util.List list2 = this.i;
                boolean flag = this.k;
                t8.h item7 = this.l;
                return A8.H.k(item5, item6, list2, flag, item7);
            }
            return item4;
        }
        return null;
    }

    public Object invoke(Object object) {
        B8.g item = (B8.g) object;
        A8.O item2 = this.a(item);
        return item2;
    }
}
