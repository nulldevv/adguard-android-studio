package A8;

/** KotlinTypeFactory.kt */
public final class H$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A8.h0 e;
    public final java.util.List i;
    public final A8.d0 j;
    public final boolean k;

    public H$c(A8.h0 item, java.util.List list, A8.d0 item2, boolean flag) {
        super(1);
        this.e = item;
        this.i = list;
        this.j = item2;
        this.k = flag;
    }

    public final A8.O a(B8.g refiner) {
        kotlin.jvm.internal.p.g((Object) refiner, "refiner");
        A8.H item = A8.H.a;
        A8.h0 item2 = this.e;
        java.util.List list = this.i;
        A8.H$b item3 = A8.H.a(item, item2, refiner, list);
        if (item3 != null) {
            A8.O item4 = item3.a();
            if (item4 == null) {
                A8.d0 item5 = this.j;
                A8.h0 item6 = item3.b();
                kotlin.jvm.internal.p.d((Object) item6);
                java.util.List list2 = this.i;
                boolean flag = this.k;
                return A8.H.i(item5, item6, list2, flag, refiner);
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
