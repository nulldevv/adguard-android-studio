package A8;

/** SpecialTypes.kt */
public final class J extends A8.y0 {
    public final z8.n i;
    public final t7.a j;
    public final z8.i k;

    public J(z8.n storageManager, t7.a computation) {
        super();
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) computation, "computation");
        this.i = storageManager;
        this.j = computation;
        z8.i item = storageManager.f(computation);
        this.k = item;
    }

    public static final t7.a P0(A8.J item) {
        return item.j;
    }

    public A8.G L0(B8.g item) {
        A8.J item2 = this.Q0(item);
        return item2;
    }

    public A8.G N0() {
        z8.i item = this.k;
        Object object = ((t7.a) item).invoke();
        return (A8.G) object;
    }

    public boolean O0() {
        z8.i item = this.k;
        return item.k();
    }

    public A8.J Q0(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        z8.n item = this.i;
        A8.J$a item2 = new A8.J$a(kotlinTypeRefiner, this);
        return new A8.J(item, (t7.a) item2);
    }
}
