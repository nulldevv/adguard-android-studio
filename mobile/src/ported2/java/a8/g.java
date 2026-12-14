package a8;

/** typeEnhancement.kt */
public final class g extends A8.r implements A8.L {
    public final A8.O i;

    public g(A8.O delegate) {
        super();
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        this.i = delegate;
    }

    public A8.G A0(A8.G replacement) {
        kotlin.jvm.internal.p.g((Object) replacement, "replacement");
        A8.w0 item = replacement.M0();
        boolean flag = F8.a.t((A8.G) item);
        if (flag) {
            boolean flag2 = item instanceof A8.O;
            if (!flag2) {
                boolean flag3 = item instanceof A8.A;
                if (!flag3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Incorrect type: ");
                    stringBuilder.append((Object) item);
                    String text = stringBuilder.toString();
                    String text2 = text.toString();
                    IllegalStateException illegalStateException = new IllegalStateException(text2);
                    throw illegalStateException;
                }
                A8.A item2 = (A8.A) item;
                A8.O item3 = item2.R0();
                A8.O item4 = this.V0(item3);
                A8.O item5 = item2.S0();
                A8.O item6 = this.V0(item5);
                A8.w0 item7 = A8.H.d(item4, item6);
                A8.G item8 = A8.v0.a((A8.G) item);
                A8.w0 item9 = A8.v0.d(item7, item8);
                return item9;
            }
            A8.O item10 = (A8.O) item;
            A8.O item11 = this.V0(item10);
            return item11;
        }
        boolean flag4 = A8.t0.l((A8.G) item);
        if (flag4) {
            boolean flag5 = item instanceof A8.O;
            if (!flag5) {
                boolean flag6 = item instanceof A8.A;
                if (!flag6) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Incorrect type: ");
                    stringBuilder2.append((Object) item);
                    String text3 = stringBuilder2.toString();
                    String text4 = text3.toString();
                    IllegalStateException illegalStateException2 = new IllegalStateException(text4);
                    throw illegalStateException2;
                }
                A8.A item12 = (A8.A) item;
                A8.O item13 = item12.R0();
                A8.O item14 = this.V0(item13);
                A8.O item15 = item12.S0();
                A8.O item16 = this.V0(item15);
                A8.w0 item17 = A8.H.d(item14, item16);
                A8.G item18 = A8.v0.a((A8.G) item);
                A8.w0 item19 = A8.v0.d(item17, item18);
                return item19;
            }
            A8.O item20 = (A8.O) item;
            A8.O item21 = this.V0(item20);
            return item21;
        }
        return item;
    }

    public boolean K0() {
        return false;
    }

    public A8.w0 N0(boolean flag) {
        A8.O item = this.Q0(flag);
        return item;
    }

    public A8.w0 P0(A8.d0 item) {
        a8.g item2 = this.W0(item);
        return item2;
    }

    public A8.O Q0(boolean flag) {
        if (!flag) {
            return this;
        }
        A8.O item = this.S0();
        A8.O item2 = item.Q0(true);
        return item2;
    }

    public A8.O R0(A8.d0 item) {
        a8.g item2 = this.W0(item);
        return item2;
    }

    public A8.O S0() {
        return this.i;
    }

    public A8.r U0(A8.O item) {
        a8.g item2 = this.X0(item);
        return item2;
    }

    public final A8.O V0(A8.O item) {
        A8.O item2 = item.Q0(false);
        boolean flag = F8.a.t((A8.G) item);
        if (flag) {
            a8.g item3 = new a8.g(item2);
            return item3;
        }
        return item2;
    }

    public a8.g W0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        A8.O item = this.S0();
        A8.O item2 = item.R0(newAttributes);
        return new a8.g(item2);
    }

    public a8.g X0(A8.O delegate) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        return new a8.g(delegate);
    }

    public boolean u0() {
        return true;
    }
}
