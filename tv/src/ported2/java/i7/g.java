package i7;

/** typeEnhancement.kt */
public final class g extends I7.r implements I7.L {
    public final I7.O i;

    public g(I7.O delegate) {
        super();
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        this.i = delegate;
    }

    public boolean K0() {
        return false;
    }

    public I7.w0 N0(boolean flag) {
        I7.O item = this.Q0(flag);
        return item;
    }

    public I7.w0 P0(I7.d0 item) {
        i7.g item2 = this.W0(item);
        return item2;
    }

    public I7.O Q0(boolean flag) {
        if (!flag) {
            return this;
        }
        I7.O item = this.S0();
        I7.O item2 = item.Q0(true);
        return item2;
    }

    public I7.O R0(I7.d0 item) {
        i7.g item2 = this.W0(item);
        return item2;
    }

    public I7.O S0() {
        return this.i;
    }

    public I7.r U0(I7.O item) {
        i7.g item2 = this.X0(item);
        return item2;
    }

    public final I7.O V0(I7.O item) {
        I7.O item2 = item.Q0(false);
        boolean flag = N7.a.t((I7.G) item);
        if (flag) {
            i7.g item3 = new i7.g(item2);
            return item3;
        }
        return item2;
    }

    public i7.g W0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        I7.O item = this.S0();
        I7.O item2 = item.R0(newAttributes);
        return new i7.g(item2);
    }

    public i7.g X0(I7.O delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        return new i7.g(delegate);
    }

    public I7.G n0(I7.G replacement) {
        kotlin.jvm.internal.p.f((Object) replacement, "replacement");
        I7.w0 item = replacement.M0();
        boolean flag = N7.a.t((I7.G) item);
        if (flag) {
            boolean flag2 = item instanceof I7.O;
            if (!flag2) {
                boolean flag3 = item instanceof I7.A;
                if (!flag3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Incorrect type: ");
                    stringBuilder.append((Object) item);
                    String text = stringBuilder.toString();
                    String text2 = text.toString();
                    IllegalStateException illegalStateException = new IllegalStateException(text2);
                    throw illegalStateException;
                }
                I7.A item2 = (I7.A) item;
                I7.O item3 = item2.R0();
                I7.O item4 = this.V0(item3);
                I7.O item5 = item2.S0();
                I7.O item6 = this.V0(item5);
                I7.w0 item7 = I7.H.d(item4, item6);
                I7.G item8 = I7.v0.a((I7.G) item);
                I7.w0 item9 = I7.v0.d(item7, item8);
                return item9;
            }
            I7.O item10 = (I7.O) item;
            I7.O item11 = this.V0(item10);
            return item11;
        }
        boolean flag4 = I7.t0.l((I7.G) item);
        if (flag4) {
            boolean flag5 = item instanceof I7.O;
            if (!flag5) {
                boolean flag6 = item instanceof I7.A;
                if (!flag6) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Incorrect type: ");
                    stringBuilder2.append((Object) item);
                    String text3 = stringBuilder2.toString();
                    String text4 = text3.toString();
                    IllegalStateException illegalStateException2 = new IllegalStateException(text4);
                    throw illegalStateException2;
                }
                I7.A item12 = (I7.A) item;
                I7.O item13 = item12.R0();
                I7.O item14 = this.V0(item13);
                I7.O item15 = item12.S0();
                I7.O item16 = this.V0(item15);
                I7.w0 item17 = I7.H.d(item14, item16);
                I7.G item18 = I7.v0.a((I7.G) item);
                I7.w0 item19 = I7.v0.d(item17, item18);
                return item19;
            }
            I7.O item20 = (I7.O) item;
            I7.O item21 = this.V0(item20);
            return item21;
        }
        return item;
    }

    public boolean y0() {
        return true;
    }
}
