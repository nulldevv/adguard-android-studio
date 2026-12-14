package X7;

/** JobSupport.kt */
public final class s extends X7.p0 implements X7.r {
    public final X7.t l;

    public s(X7.t item) {
        super();
        this.l = item;
    }

    public boolean d(Throwable throwable) {
        X7.u0 item = this.u();
        return item.D(throwable);
    }

    public X7.n0 getParent() {
        X7.u0 item = this.u();
        return item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.t(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public void t(Throwable throwable) {
        X7.t item = this.l;
        X7.u0 item2 = this.u();
        item.o((X7.B0) item2);
    }
}
