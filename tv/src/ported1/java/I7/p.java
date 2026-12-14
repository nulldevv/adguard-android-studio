package I7;

/** SpecialTypes.kt */
public final class p extends I7.r implements I7.n, M7.e {
    public static final I7.p$a k;
    public final I7.O i;
    public final boolean j;

    static {
        I7.p$a item = new I7.p$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public p(I7.O item, boolean flag) {
        super();
        this.i = item;
        this.j = flag;
    }

    public p(I7.O item, boolean flag, kotlin.jvm.internal.h item2) {
        this(item, flag);
    }

    public boolean K0() {
        return false;
    }

    public I7.w0 N0(boolean flag) {
        I7.O item = this.Q0(flag);
        return item;
    }

    public I7.w0 P0(I7.d0 item) {
        I7.O item2 = this.R0(item);
        return item2;
    }

    public I7.O Q0(boolean flag) {
        if (!flag) {
            return this;
        }
        I7.O item = this.S0();
        I7.O item2 = item.Q0(flag);
        return item2;
    }

    public I7.O R0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        I7.O item = this.S0();
        I7.O item2 = item.R0(newAttributes);
        boolean flag = this.j;
        I7.p item3 = new I7.p(item2, flag);
        return item3;
    }

    public I7.O S0() {
        return this.i;
    }

    public I7.r U0(I7.O item) {
        I7.p item2 = this.W0(item);
        return item2;
    }

    public final I7.O V0() {
        return this.i;
    }

    public I7.p W0(I7.O delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        boolean flag = this.j;
        return new I7.p(delegate, flag);
    }

    public I7.G n0(I7.G replacement) {
        kotlin.jvm.internal.p.f((Object) replacement, "replacement");
        I7.w0 item = replacement.M0();
        boolean flag = this.j;
        I7.w0 item2 = I7.T.e(item, flag);
        return item2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        I7.O item = this.S0();
        stringBuilder.append((Object) item);
        stringBuilder.append(" & Any");
        return stringBuilder.toString();
    }

    public boolean y0() {
        I7.O item = this.S0();
        I7.h0 item2 = ((I7.G) item).J0();
        boolean flag = item2 instanceof J7.n;
        if (flag) {
            return true;
        }
        I7.O item3 = this.S0();
        I7.h0 item4 = ((I7.G) item3).J0();
        R6.h item5 = item4.q();
        boolean flag2 = item5 instanceof R6.g0;
        if (!flag2) {
            return false;
        }
        return true;
    }
}
