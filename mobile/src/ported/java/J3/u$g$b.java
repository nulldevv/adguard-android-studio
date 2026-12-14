package J3;

/** EventsManagerImpl.kt */
public final class u$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J3.u e;

    public u$g$b(J3.u item) {
        super(1);
        this.e = item;
    }

    public final J3.i a(J3.i item) {
        if (item == null) {
            J3.u item2 = this.e;
            J3.v item3 = J3.u.j(item2);
            return item3.b();
        }
        J3.u item4 = this.e;
        J3.v item5 = J3.u.j(item4);
        J3.i item6 = item5.a(item);
        if (item6 != null) {
            return item6;
        }
        J3.u item7 = this.e;
        J3.v item8 = J3.u.j(item7);
        return item8.b();
    }

    public Object invoke(Object object) {
        J3.i item = (J3.i) object;
        J3.i item2 = this.a(item);
        return item2;
    }
}
