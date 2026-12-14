package A8;

/** StarProjectionImpl.kt */
public final class U extends A8.m0 {
    public final A8.G a;

    public U(G7.h kotlinBuiltIns) {
        super();
        kotlin.jvm.internal.p.g((Object) kotlinBuiltIns, "kotlinBuiltIns");
        A8.O item = kotlinBuiltIns.I();
        kotlin.jvm.internal.p.f((Object) item, "getNullableAnyType(...)");
        this.a = item;
    }

    public A8.x0 a() {
        return A8.x0.OUT_VARIANCE;
    }

    public boolean b() {
        return true;
    }

    public A8.G getType() {
        return this.a;
    }

    public A8.l0 q(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
