package J3;

/** EventsManagerImpl.kt */
public final class u$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J3.u e;

    public u$a(J3.u item) {
        super(1);
        this.e = item;
    }

    public final void a(J3.j type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        J3.u item = this.e;
        J3.u.n(item, type);
    }

    public Object invoke(Object object) {
        J3.j item = (J3.j) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
