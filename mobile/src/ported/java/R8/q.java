package R8;

/** Produce.kt */
public final class q extends R8.e implements R8.r {
    public q(j7.g item, R8.d item2) {
        super(item, item2, true, true);
    }

    public void G0(Throwable throwable, boolean flag) {
        R8.d item = this.K0();
        boolean flag2 = ((R8.u) item).g(throwable);
        if (flag2) {
            return;
        }
        if (flag) {
            return;
        }
        j7.g item2 = this.getContext();
        P8.F.a(item2, throwable);
    }

    public void H0(Object object) {
        e7.E item = (e7.E) object;
        this.L0(item);
    }

    public void L0(e7.E item) {
        R8.d item2 = this.K0();
        R8.u$a.a((R8.u) item2, (Throwable) null, 1, (Object) null);
    }

    public R8.u N() {
        R8.d item = this.J0();
        return item;
    }

    public boolean f() {
        return super.f();
    }
}
