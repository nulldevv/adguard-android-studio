package A8;

/** flexibleTypes.kt */
public final class B extends A8.A implements A8.n {
    public static final A8.B$a l;
    public static boolean m;
    public boolean k;

    static {
        A8.B$a item = new A8.B$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public B(A8.O lowerBound, A8.O upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.p.g((Object) lowerBound, "lowerBound");
        kotlin.jvm.internal.p.g((Object) upperBound, "upperBound");
    }

    public A8.G A0(A8.G replacement) {
        kotlin.jvm.internal.p.g((Object) replacement, "replacement");
        A8.w0 item = replacement.M0();
        boolean flag = item instanceof A8.A;
        if (!flag) {
            boolean flag2 = item instanceof A8.O;
            if (!flag2) {
                e7.l item2 = new e7.l();
                throw item2;
            }
            A8.O item3 = (A8.O) item;
            A8.O item4 = item3.Q0(true);
            A8.w0 item5 = A8.H.d(item3, item4);
            A8.w0 item6 = A8.v0.b(item5, (A8.G) item);
            return item6;
        }
        A8.w0 item7 = A8.v0.b(item, (A8.G) item);
        return item7;
    }

    public A8.G L0(B8.g item) {
        A8.A item2 = this.U0(item);
        return item2;
    }

    public A8.w0 N0(boolean flag) {
        A8.O item = this.R0();
        A8.O item2 = item.Q0(flag);
        A8.O item3 = this.S0();
        A8.O item4 = item3.Q0(flag);
        return A8.H.d(item2, item4);
    }

    public A8.w0 O0(B8.g item) {
        A8.A item2 = this.U0(item);
        return item2;
    }

    public A8.w0 P0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        A8.O item = this.R0();
        A8.O item2 = item.R0(newAttributes);
        A8.O item3 = this.S0();
        A8.O item4 = item3.R0(newAttributes);
        return A8.H.d(item2, item4);
    }

    public A8.O Q0() {
        this.V0();
        return this.R0();
    }

    public String T0(l8.c renderer, l8.f options) {
        kotlin.jvm.internal.p.g((Object) renderer, "renderer");
        kotlin.jvm.internal.p.g((Object) options, "options");
        boolean flag = options.n();
        if (!flag) {
            A8.O item = this.R0();
            String text = renderer.w((A8.G) item);
            A8.O item2 = this.S0();
            String text2 = renderer.w((A8.G) item2);
            G7.h item3 = F8.a.i((A8.G) this);
            return renderer.t(text, text2, item3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 40);
        A8.O item4 = this.R0();
        String text3 = renderer.w((A8.G) item4);
        stringBuilder.append(text3);
        stringBuilder.append("..");
        A8.O item5 = this.S0();
        String text4 = renderer.w((A8.G) item5);
        stringBuilder.append(text4);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }

    public A8.A U0(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.O item = this.R0();
        A8.G item2 = kotlinTypeRefiner.h((E8.i) item);
        kotlin.jvm.internal.p.e((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        A8.O item3 = (A8.O) item2;
        A8.O item4 = this.S0();
        A8.G item5 = kotlinTypeRefiner.h((E8.i) item4);
        kotlin.jvm.internal.p.e((Object) item5, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        A8.O item6 = (A8.O) item5;
        A8.B item7 = new A8.B(item3, item6);
        return item7;
    }

    public final void V0() {
        boolean flag = A8.B.m;
        if (!flag) {
            return;
        }
        boolean flag2 = this.k;
        if (!flag2) {
            this.k = true;
            A8.O item = this.R0();
            A8.D.b((A8.G) item);
            A8.O item2 = this.S0();
            A8.D.b((A8.G) item2);
            A8.O item3 = this.R0();
            A8.O item4 = this.S0();
            kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
            B8.e item5 = B8.e.a;
            A8.O item6 = this.R0();
            A8.O item7 = this.S0();
            item5.b((A8.G) item6, (A8.G) item7);
            return;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 40);
        A8.O item = this.R0();
        stringBuilder.append((Object) item);
        stringBuilder.append("..");
        A8.O item2 = this.S0();
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }

    public boolean u0() {
        A8.O item = this.R0();
        A8.h0 item2 = ((A8.G) item).J0();
        J7.h item3 = item2.r();
        boolean flag = item3 instanceof J7.g0;
        if (!flag) {
            return false;
        }
        A8.O item4 = this.R0();
        A8.h0 item5 = ((A8.G) item4).J0();
        A8.O item6 = this.S0();
        A8.h0 item7 = ((A8.G) item6).J0();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item5, (Object) item7);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
