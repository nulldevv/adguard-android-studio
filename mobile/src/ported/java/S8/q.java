package S8;

/** Share.kt */
public final class q implements S8.w, S8.e, T8.m {
    public final P8.n0 e;
    public final S8.w i;

    public q(S8.w item, P8.n0 item2) {
        this.e = item2;
        this.i = item;
    }

    public S8.e b(j7.g item, int value, R8.a item2) {
        return S8.y.d((S8.w) this, item, value, item2);
    }

    public Object collect(S8.f item, j7.d item2) {
        S8.w item3 = this.i;
        return ((S8.s) item3).collect(item, item2);
    }

    public Object getValue() {
        S8.w item = this.i;
        return item.getValue();
    }
}
