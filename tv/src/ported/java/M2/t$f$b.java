package M2;

/** EventsManagerImpl.kt */
public final class t$f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M2.t e;

    public t$f$b(M2.t item) {
        super(1);
        this.e = item;
    }

    public final M2.h a(M2.h item) {
        if (item == null) {
            M2.t item2 = this.e;
            M2.u item3 = M2.t.i(item2);
            return item3.a();
        }
        M2.t item4 = this.e;
        M2.u item5 = M2.t.i(item4);
        M2.h item6 = item5.b(item);
        if (item6 != null) {
            return item6;
        }
        M2.t item7 = this.e;
        M2.u item8 = M2.t.i(item7);
        return item8.a();
    }

    public Object invoke(Object object) {
        M2.h item = (M2.h) object;
        M2.h item2 = this.a(item);
        return item2;
    }
}
