package A8;

/** SpecialTypes.kt */
public final class p extends A8.r implements A8.n, E8.e {
    public static final A8.p$a k;
    public final A8.O i;
    public final boolean j;

    static {
        A8.p$a item = new A8.p$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public p(A8.O item, boolean flag) {
        super();
        this.i = item;
        this.j = flag;
    }

    public p(A8.O item, boolean flag, kotlin.jvm.internal.h item2) {
        this(item, flag);
    }

    public A8.G A0(A8.G replacement) {
        kotlin.jvm.internal.p.g((Object) replacement, "replacement");
        A8.w0 item = replacement.M0();
        boolean flag = this.j;
        A8.w0 item2 = A8.T.e(item, flag);
        return item2;
    }

    public boolean K0() {
        return false;
    }

    public A8.w0 N0(boolean flag) {
        A8.O item = this.Q0(flag);
        return item;
    }

    public A8.w0 P0(A8.d0 item) {
        A8.O item2 = this.R0(item);
        return item2;
    }

    public A8.O Q0(boolean flag) {
        if (!flag) {
            return this;
        }
        A8.O item = this.S0();
        A8.O item2 = item.Q0(flag);
        return item2;
    }

    public A8.O R0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        A8.O item = this.S0();
        A8.O item2 = item.R0(newAttributes);
        boolean flag = this.j;
        A8.p item3 = new A8.p(item2, flag);
        return item3;
    }

    public A8.O S0() {
        return this.i;
    }

    public A8.r U0(A8.O item) {
        A8.p item2 = this.W0(item);
        return item2;
    }

    public final A8.O V0() {
        return this.i;
    }

    public A8.p W0(A8.O delegate) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        boolean flag = this.j;
        return new A8.p(delegate, flag);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        A8.O item = this.S0();
        stringBuilder.append((Object) item);
        stringBuilder.append(" & Any");
        return stringBuilder.toString();
    }

    public boolean u0() {
        A8.O item = this.S0();
        A8.h0 item2 = ((A8.G) item).J0();
        boolean flag = item2 instanceof B8.n;
        if (flag) {
            return true;
        }
        A8.O item3 = this.S0();
        A8.h0 item4 = ((A8.G) item3).J0();
        J7.h item5 = item4.r();
        boolean flag2 = item5 instanceof J7.g0;
        if (!flag2) {
            return false;
        }
        return true;
    }
}
