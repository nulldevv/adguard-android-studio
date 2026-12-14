package M2;

/** EventsManagerImpl.kt */
public final class t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M2.t e;

    public t$a(M2.t item) {
        super(1);
        this.e = item;
    }

    public final void a(M2.i type) {
        kotlin.jvm.internal.p.f((Object) type, "type");
        M2.t item = this.e;
        M2.t.m(item, type);
    }

    public Object invoke(Object object) {
        M2.i item = (M2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
