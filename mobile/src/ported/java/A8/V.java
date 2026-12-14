package A8;

/** StarProjectionImpl.kt */
public final class V extends A8.m0 {
    public final J7.g0 a;
    public final e7.g b;

    public V(J7.g0 typeParameter) {
        super();
        kotlin.jvm.internal.p.g((Object) typeParameter, "typeParameter");
        this.a = typeParameter;
        e7.k item = e7.k.PUBLICATION;
        A8.V$a item2 = new A8.V$a(this);
        e7.g item3 = e7.h.a(item, (t7.a) item2);
        this.b = item3;
    }

    public static final J7.g0 c(A8.V item) {
        return item.a;
    }

    public A8.x0 a() {
        return A8.x0.OUT_VARIANCE;
    }

    public boolean b() {
        return true;
    }

    public final A8.G d() {
        e7.g item = this.b;
        Object object = item.getValue();
        return (A8.G) object;
    }

    public A8.G getType() {
        return this.d();
    }

    public A8.l0 q(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
