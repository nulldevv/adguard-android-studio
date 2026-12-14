package I7;

/** KotlinType.kt */
public abstract class A extends I7.w0 implements M7.g {
    public final I7.O i;
    public final I7.O j;

    public A(I7.O lowerBound, I7.O upperBound) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) lowerBound, "lowerBound");
        kotlin.jvm.internal.p.f((Object) upperBound, "upperBound");
        this.i = lowerBound;
        this.j = upperBound;
    }

    public java.util.List H0() {
        I7.O item = this.Q0();
        return ((I7.G) item).H0();
    }

    public I7.d0 I0() {
        I7.O item = this.Q0();
        return ((I7.G) item).I0();
    }

    public I7.h0 J0() {
        I7.O item = this.Q0();
        return ((I7.G) item).J0();
    }

    public boolean K0() {
        I7.O item = this.Q0();
        return ((I7.G) item).K0();
    }

    public abstract I7.O Q0();

    public final I7.O R0() {
        return this.i;
    }

    public final I7.O S0() {
        return this.j;
    }

    public abstract String T0(t7.c item, t7.f item2);

    public B7.h o() {
        I7.O item = this.Q0();
        return ((I7.G) item).o();
    }

    public String toString() {
        t7.c item = t7.c.j;
        return item.w((I7.G) this);
    }
}
