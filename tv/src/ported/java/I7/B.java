package I7;

/** flexibleTypes.kt */
public final class B extends I7.A implements I7.n {
    public static final I7.B$a l;
    public static boolean m;
    public boolean k;

    static {
        I7.B$a item = new I7.B$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public B(I7.O lowerBound, I7.O upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.p.f((Object) lowerBound, "lowerBound");
        kotlin.jvm.internal.p.f((Object) upperBound, "upperBound");
    }

    public I7.G L0(J7.g item) {
        I7.A item2 = this.U0(item);
        return item2;
    }

    public I7.w0 N0(boolean flag) {
        I7.O item = this.R0();
        I7.O item2 = item.Q0(flag);
        I7.O item3 = this.S0();
        I7.O item4 = item3.Q0(flag);
        return I7.H.d(item2, item4);
    }

    public I7.w0 O0(J7.g item) {
        I7.A item2 = this.U0(item);
        return item2;
    }

    public I7.w0 P0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        I7.O item = this.R0();
        I7.O item2 = item.R0(newAttributes);
        I7.O item3 = this.S0();
        I7.O item4 = item3.R0(newAttributes);
        return I7.H.d(item2, item4);
    }

    public I7.O Q0() {
        this.V0();
        return this.R0();
    }

    public String T0(t7.c renderer, t7.f options) {
        kotlin.jvm.internal.p.f((Object) renderer, "renderer");
        kotlin.jvm.internal.p.f((Object) options, "options");
        boolean flag = options.n();
        if (!flag) {
            I7.O item = this.R0();
            String text = renderer.w((I7.G) item);
            I7.O item2 = this.S0();
            String text2 = renderer.w((I7.G) item2);
            O6.h item3 = N7.a.i((I7.G) this);
            return renderer.t(text, text2, item3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 40);
        I7.O item4 = this.R0();
        String text3 = renderer.w((I7.G) item4);
        stringBuilder.append(text3);
        stringBuilder.append("..");
        I7.O item5 = this.S0();
        String text4 = renderer.w((I7.G) item5);
        stringBuilder.append(text4);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }

    public I7.A U0(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        I7.O item = this.R0();
        I7.G item2 = kotlinTypeRefiner.h((M7.i) item);
        kotlin.jvm.internal.p.d((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        I7.O item3 = (I7.O) item2;
        I7.O item4 = this.S0();
        I7.G item5 = kotlinTypeRefiner.h((M7.i) item4);
        kotlin.jvm.internal.p.d((Object) item5, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        I7.O item6 = (I7.O) item5;
        I7.B item7 = new I7.B(item3, item6);
        return item7;
    }

    public final void V0() {
        boolean flag = I7.B.m;
        if (!flag) {
            return;
        }
        boolean flag2 = this.k;
        if (!flag2) {
            this.k = true;
            I7.O item = this.R0();
            I7.D.b((I7.G) item);
            I7.O item2 = this.S0();
            I7.D.b((I7.G) item2);
            I7.O item3 = this.R0();
            I7.O item4 = this.S0();
            kotlin.jvm.internal.p.a((Object) item3, (Object) item4);
            J7.e item5 = J7.e.a;
            I7.O item6 = this.R0();
            I7.O item7 = this.S0();
            item5.c((I7.G) item6, (I7.G) item7);
            return;
        }
    }

    public I7.G n0(I7.G replacement) {
        kotlin.jvm.internal.p.f((Object) replacement, "replacement");
        I7.w0 item = replacement.M0();
        boolean flag = item instanceof I7.A;
        if (!flag) {
            boolean flag2 = item instanceof I7.O;
            if (!flag2) {
                m6.l item2 = new m6.l();
                throw item2;
            }
            I7.O item3 = (I7.O) item;
            I7.O item4 = item3.Q0(true);
            I7.w0 item5 = I7.H.d(item3, item4);
            I7.w0 item6 = I7.v0.b(item5, (I7.G) item);
            return item6;
        }
        I7.w0 item7 = I7.v0.b(item, (I7.G) item);
        return item7;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 40);
        I7.O item = this.R0();
        stringBuilder.append((Object) item);
        stringBuilder.append("..");
        I7.O item2 = this.S0();
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }

    public boolean y0() {
        I7.O item = this.R0();
        I7.h0 item2 = ((I7.G) item).J0();
        R6.h item3 = item2.q();
        boolean flag = item3 instanceof R6.g0;
        if (!flag) {
            return false;
        }
        I7.O item4 = this.R0();
        I7.h0 item5 = ((I7.G) item4).J0();
        I7.O item6 = this.S0();
        I7.h0 item7 = ((I7.G) item6).J0();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item5, (Object) item7);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
