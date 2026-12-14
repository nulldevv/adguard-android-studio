package I7;

/** StarProjectionImpl.kt */
public final class V extends I7.m0 {
    public final R6.g0 a;
    public final m6.g b;

    public V(R6.g0 typeParameter) {
        super();
        kotlin.jvm.internal.p.f((Object) typeParameter, "typeParameter");
        this.a = typeParameter;
        m6.k item = m6.k.PUBLICATION;
        I7.V$a item2 = new I7.V$a(this);
        m6.g item3 = m6.h.b(item, (B6.a) item2);
        this.b = item3;
    }

    public static final R6.g0 c(I7.V item) {
        return item.a;
    }

    public I7.x0 a() {
        return I7.x0.OUT_VARIANCE;
    }

    public boolean b() {
        return true;
    }

    public final I7.G d() {
        m6.g item = this.b;
        Object object = item.getValue();
        return (I7.G) object;
    }

    public I7.G getType() {
        return this.d();
    }

    public I7.l0 p(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
