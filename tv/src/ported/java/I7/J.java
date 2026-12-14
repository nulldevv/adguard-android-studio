package I7;

/** SpecialTypes.kt */
public final class J extends I7.y0 {
    public final H7.n i;
    public final B6.a j;
    public final H7.i k;

    public J(H7.n storageManager, B6.a computation) {
        super();
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) computation, "computation");
        this.i = storageManager;
        this.j = computation;
        H7.i item = storageManager.a(computation);
        this.k = item;
    }

    public static final B6.a P0(I7.J item) {
        return item.j;
    }

    public I7.G L0(J7.g item) {
        I7.J item2 = this.Q0(item);
        return item2;
    }

    public I7.G N0() {
        H7.i item = this.k;
        Object object = ((B6.a) item).invoke();
        return (I7.G) object;
    }

    public boolean O0() {
        H7.i item = this.k;
        return item.i();
    }

    public I7.J Q0(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        H7.n item = this.i;
        I7.J$a item2 = new I7.J$a(kotlinTypeRefiner, this);
        return new I7.J(item, (B6.a) item2);
    }
}
