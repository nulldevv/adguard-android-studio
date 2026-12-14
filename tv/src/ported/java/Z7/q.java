package Z7;

/** Produce.kt */
public final class q extends Z7.e implements Z7.r {
    public q(r6.g item, Z7.d item2) {
        super(item, item2, true, true);
    }

    public void G0(Throwable throwable, boolean flag) {
        Z7.d item = this.K0();
        boolean flag2 = ((Z7.u) item).e(throwable);
        if (flag2) {
            return;
        }
        if (flag) {
            return;
        }
        r6.g item2 = this.getContext();
        X7.F.a(item2, throwable);
    }

    public void H0(Object object) {
        m6.E item = (m6.E) object;
        this.L0(item);
    }

    public void L0(m6.E item) {
        Z7.d item2 = this.K0();
        Z7.u$a.a((Z7.u) item2, (Throwable) null, 1, (Object) null);
    }

    public Z7.u N() {
        Z7.d item = this.J0();
        return item;
    }

    public boolean f() {
        return super.f();
    }
}
