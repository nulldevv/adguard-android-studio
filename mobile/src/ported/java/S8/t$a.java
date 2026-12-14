package S8;

/** SharedFlow.kt */
public final class t$a implements P8.U {
    public final S8.t e;
    public long i;
    public final Object j;
    public final j7.d k;

    public t$a(S8.t item, long value, Object object, j7.d item2) {
        this.e = item;
        this.i = value;
        this.j = object;
        this.k = item2;
    }

    public void dispose() {
        S8.t item = this.e;
        S8.t.k(item, this);
    }
}
