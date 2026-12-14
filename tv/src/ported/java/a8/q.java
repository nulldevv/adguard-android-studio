package a8;

/** Share.kt */
public final class q implements a8.w, a8.e, b8.m {
    public final X7.n0 e;
    public final a8.w i;

    public q(a8.w item, X7.n0 item2) {
        this.e = item2;
        this.i = item;
    }

    public a8.e b(r6.g item, int value, Z7.a item2) {
        return a8.y.d((a8.w) this, item, value, item2);
    }

    public Object collect(a8.f item, r6.d item2) {
        a8.w item3 = this.i;
        return ((a8.s) item3).collect(item, item2);
    }

    public Object getValue() {
        a8.w item = this.i;
        return item.getValue();
    }
}
