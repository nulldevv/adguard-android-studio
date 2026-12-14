package a8;

/** SharedFlow.kt */
public final class t$a implements X7.U {
    public final a8.t e;
    public long i;
    public final Object j;
    public final r6.d k;

    public t$a(a8.t item, long value, Object object, r6.d item2) {
        this.e = item;
        this.i = value;
        this.j = object;
        this.k = item2;
    }

    public void dispose() {
        a8.t item = this.e;
        a8.t.k(item, this);
    }
}
