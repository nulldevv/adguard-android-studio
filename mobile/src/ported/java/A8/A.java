package A8;

/** KotlinType.kt */
public abstract class A extends A8.w0 implements E8.g {
    public final A8.O i;
    public final A8.O j;

    public A(A8.O lowerBound, A8.O upperBound) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) lowerBound, "lowerBound");
        kotlin.jvm.internal.p.g((Object) upperBound, "upperBound");
        this.i = lowerBound;
        this.j = upperBound;
    }

    public java.util.List H0() {
        A8.O item = this.Q0();
        return ((A8.G) item).H0();
    }

    public A8.d0 I0() {
        A8.O item = this.Q0();
        return ((A8.G) item).I0();
    }

    public A8.h0 J0() {
        A8.O item = this.Q0();
        return ((A8.G) item).J0();
    }

    public boolean K0() {
        A8.O item = this.Q0();
        return ((A8.G) item).K0();
    }

    public abstract A8.O Q0();

    public final A8.O R0() {
        return this.i;
    }

    public final A8.O S0() {
        return this.j;
    }

    public abstract String T0(l8.c item, l8.f item2);

    public t8.h p() {
        A8.O item = this.Q0();
        return ((A8.G) item).p();
    }

    public String toString() {
        l8.c item = l8.c.j;
        return item.w((A8.G) this);
    }
}
