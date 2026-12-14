package I7;

/** StarProjectionImpl.kt */
public final class U extends I7.m0 {
    public final I7.G a;

    public U(O6.h kotlinBuiltIns) {
        super();
        kotlin.jvm.internal.p.f((Object) kotlinBuiltIns, "kotlinBuiltIns");
        I7.O item = kotlinBuiltIns.I();
        kotlin.jvm.internal.p.e((Object) item, "getNullableAnyType(...)");
        this.a = item;
    }

    public I7.x0 a() {
        return I7.x0.OUT_VARIANCE;
    }

    public boolean b() {
        return true;
    }

    public I7.G getType() {
        return this.a;
    }

    public I7.l0 p(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
