package P8;

/** JobSupport.kt */
public final class s extends P8.p0 implements P8.r {
    public final P8.t l;

    public s(P8.t item) {
        super();
        this.l = item;
    }

    public boolean d(Throwable throwable) {
        P8.u0 item = this.u();
        return item.C(throwable);
    }

    public P8.n0 getParent() {
        P8.u0 item = this.u();
        return item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.t(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public void t(Throwable throwable) {
        P8.t item = this.l;
        P8.u0 item2 = this.u();
        item.n((P8.B0) item2);
    }
}
