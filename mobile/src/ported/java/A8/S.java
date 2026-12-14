package A8;

/** TypeWithEnhancement.kt */
public final class S extends A8.r implements A8.u0 {
    public final A8.O i;
    public final A8.G j;

    public S(A8.O delegate, A8.G enhancement) {
        super();
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        kotlin.jvm.internal.p.g((Object) enhancement, "enhancement");
        this.i = delegate;
        this.j = enhancement;
    }

    public A8.G G() {
        return this.j;
    }

    public A8.G L0(B8.g item) {
        A8.S item2 = this.W0(item);
        return item2;
    }

    public A8.w0 N0(boolean flag) {
        A8.O item = this.Q0(flag);
        return item;
    }

    public A8.w0 O0(B8.g item) {
        A8.S item2 = this.W0(item);
        return item2;
    }

    public A8.w0 P0(A8.d0 item) {
        A8.O item2 = this.R0(item);
        return item2;
    }

    public A8.O Q0(boolean flag) {
        A8.O item = this.V0();
        A8.O item2 = item.Q0(flag);
        A8.G item3 = this.G();
        A8.w0 item4 = item3.M0();
        A8.w0 item5 = item4.N0(flag);
        A8.w0 item6 = A8.v0.d((A8.w0) item2, (A8.G) item5);
        kotlin.jvm.internal.p.e((Object) item6, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (A8.O) item6;
    }

    public A8.O R0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        A8.O item = this.V0();
        A8.O item2 = item.R0(newAttributes);
        A8.G item3 = this.G();
        A8.w0 item4 = A8.v0.d((A8.w0) item2, item3);
        kotlin.jvm.internal.p.e((Object) item4, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (A8.O) item4;
    }

    public A8.O S0() {
        return this.i;
    }

    public A8.O T0(B8.g item) {
        A8.S item2 = this.W0(item);
        return item2;
    }

    public A8.r U0(A8.O item) {
        A8.S item2 = this.X0(item);
        return item2;
    }

    public A8.O V0() {
        return this.S0();
    }

    public A8.S W0(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.O item = this.S0();
        A8.G item2 = kotlinTypeRefiner.h((E8.i) item);
        kotlin.jvm.internal.p.e((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        A8.O item3 = (A8.O) item2;
        A8.G item4 = this.G();
        A8.G item5 = kotlinTypeRefiner.h((E8.i) item4);
        return new A8.S(item3, item5);
    }

    public A8.S X0(A8.O delegate) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        A8.G item = this.G();
        return new A8.S(delegate, item);
    }

    public A8.w0 getOrigin() {
        A8.O item = this.V0();
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[@EnhancedForWarnings(");
        A8.G item = this.G();
        stringBuilder.append((Object) item);
        stringBuilder.append(")] ");
        A8.O item2 = this.V0();
        stringBuilder.append((Object) item2);
        return stringBuilder.toString();
    }
}
