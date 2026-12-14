package I7;

/** TypeWithEnhancement.kt */
public final class S extends I7.r implements I7.u0 {
    public final I7.O i;
    public final I7.G j;

    public S(I7.O delegate, I7.G enhancement) {
        super();
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        kotlin.jvm.internal.p.f((Object) enhancement, "enhancement");
        this.i = delegate;
        this.j = enhancement;
    }

    public I7.G E() {
        return this.j;
    }

    public I7.G L0(J7.g item) {
        I7.S item2 = this.W0(item);
        return item2;
    }

    public I7.w0 N0(boolean flag) {
        I7.O item = this.Q0(flag);
        return item;
    }

    public I7.w0 O0(J7.g item) {
        I7.S item2 = this.W0(item);
        return item2;
    }

    public I7.w0 P0(I7.d0 item) {
        I7.O item2 = this.R0(item);
        return item2;
    }

    public I7.O Q0(boolean flag) {
        I7.O item = this.V0();
        I7.O item2 = item.Q0(flag);
        I7.G item3 = this.E();
        I7.w0 item4 = item3.M0();
        I7.w0 item5 = item4.N0(flag);
        I7.w0 item6 = I7.v0.d((I7.w0) item2, (I7.G) item5);
        kotlin.jvm.internal.p.d((Object) item6, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (I7.O) item6;
    }

    public I7.O R0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        I7.O item = this.V0();
        I7.O item2 = item.R0(newAttributes);
        I7.G item3 = this.E();
        I7.w0 item4 = I7.v0.d((I7.w0) item2, item3);
        kotlin.jvm.internal.p.d((Object) item4, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (I7.O) item4;
    }

    public I7.O S0() {
        return this.i;
    }

    public I7.O T0(J7.g item) {
        I7.S item2 = this.W0(item);
        return item2;
    }

    public I7.r U0(I7.O item) {
        I7.S item2 = this.X0(item);
        return item2;
    }

    public I7.O V0() {
        return this.S0();
    }

    public I7.S W0(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        I7.O item = this.S0();
        I7.G item2 = kotlinTypeRefiner.h((M7.i) item);
        kotlin.jvm.internal.p.d((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        I7.O item3 = (I7.O) item2;
        I7.G item4 = this.E();
        I7.G item5 = kotlinTypeRefiner.h((M7.i) item4);
        return new I7.S(item3, item5);
    }

    public I7.S X0(I7.O delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        I7.G item = this.E();
        return new I7.S(delegate, item);
    }

    public I7.w0 getOrigin() {
        I7.O item = this.V0();
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[@EnhancedForWarnings(");
        I7.G item = this.E();
        stringBuilder.append((Object) item);
        stringBuilder.append(")] ");
        I7.O item2 = this.V0();
        stringBuilder.append((Object) item2);
        return stringBuilder.toString();
    }
}
