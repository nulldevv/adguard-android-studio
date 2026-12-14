package A8;

/** SpecialTypes.kt */
public abstract class r extends A8.O {
    public r() {
        super();
    }

    public java.util.List H0() {
        A8.O item = this.S0();
        return ((A8.G) item).H0();
    }

    public A8.d0 I0() {
        A8.O item = this.S0();
        return ((A8.G) item).I0();
    }

    public A8.h0 J0() {
        A8.O item = this.S0();
        return ((A8.G) item).J0();
    }

    public boolean K0() {
        A8.O item = this.S0();
        return ((A8.G) item).K0();
    }

    public A8.G L0(B8.g item) {
        A8.O item2 = this.T0(item);
        return item2;
    }

    public A8.w0 O0(B8.g item) {
        A8.O item2 = this.T0(item);
        return item2;
    }

    public abstract A8.O S0();

    public A8.O T0(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.O item = this.S0();
        A8.G item2 = kotlinTypeRefiner.h((E8.i) item);
        kotlin.jvm.internal.p.e((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        A8.O item3 = (A8.O) item2;
        A8.r item4 = this.U0(item3);
        return item4;
    }

    public abstract A8.r U0(A8.O item);

    public t8.h p() {
        A8.O item = this.S0();
        return ((A8.G) item).p();
    }
}
