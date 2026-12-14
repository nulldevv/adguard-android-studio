package I7;

/** SpecialTypes.kt */
public abstract class r extends I7.O {
    public r() {
        super();
    }

    public java.util.List H0() {
        I7.O item = this.S0();
        return ((I7.G) item).H0();
    }

    public I7.d0 I0() {
        I7.O item = this.S0();
        return ((I7.G) item).I0();
    }

    public I7.h0 J0() {
        I7.O item = this.S0();
        return ((I7.G) item).J0();
    }

    public boolean K0() {
        I7.O item = this.S0();
        return ((I7.G) item).K0();
    }

    public I7.G L0(J7.g item) {
        I7.O item2 = this.T0(item);
        return item2;
    }

    public I7.w0 O0(J7.g item) {
        I7.O item2 = this.T0(item);
        return item2;
    }

    public abstract I7.O S0();

    public I7.O T0(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        I7.O item = this.S0();
        I7.G item2 = kotlinTypeRefiner.h((M7.i) item);
        kotlin.jvm.internal.p.d((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        I7.O item3 = (I7.O) item2;
        I7.r item4 = this.U0(item3);
        return item4;
    }

    public abstract I7.r U0(I7.O item);

    public B7.h o() {
        I7.O item = this.S0();
        return ((I7.G) item).o();
    }
}
