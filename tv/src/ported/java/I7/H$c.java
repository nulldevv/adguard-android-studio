package I7;

/** KotlinTypeFactory.kt */
public final class H$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I7.h0 e;
    public final java.util.List i;
    public final I7.d0 j;
    public final boolean k;

    public H$c(I7.h0 item, java.util.List list, I7.d0 item2, boolean flag) {
        super(1);
        this.e = item;
        this.i = list;
        this.j = item2;
        this.k = flag;
    }

    public final I7.O a(J7.g refiner) {
        kotlin.jvm.internal.p.f((Object) refiner, "refiner");
        I7.H item = I7.H.a;
        I7.h0 item2 = this.e;
        java.util.List list = this.i;
        I7.H$b item3 = I7.H.a(item, item2, refiner, list);
        if (item3 != null) {
            I7.O item4 = item3.a();
            if (item4 == null) {
                I7.d0 item5 = this.j;
                I7.h0 item6 = item3.b();
                kotlin.jvm.internal.p.c((Object) item6);
                java.util.List list2 = this.i;
                boolean flag = this.k;
                return I7.H.i(item5, item6, list2, flag, refiner);
            }
            return item4;
        }
        return null;
    }

    public Object invoke(Object object) {
        J7.g item = (J7.g) object;
        I7.O item2 = this.a(item);
        return item2;
    }
}
