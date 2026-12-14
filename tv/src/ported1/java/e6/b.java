package e6;

/** ObservableObserveOn.java */
public final class b extends e6.a {
    public final X5.g i;
    public final boolean j;
    public final int k;

    public b(X5.e item, X5.g item2, boolean flag, int value) {
        super(item);
        this.i = item2;
        this.j = flag;
        this.k = value;
    }

    public void j(X5.f item) {
        X5.g item2 = this.i;
        boolean flag = item2 instanceof g6.m;
        if (!flag) {
            X5.g$b item3 = item2.c();
            X5.e item4 = this.e;
            boolean flag2 = this.j;
            int value = this.k;
            e6.b$a item5 = new e6.b$a(item, item3, flag2, value);
            item4.d((X5.f) item5);
            return;
        }
        X5.e item6 = this.e;
        item6.d(item);
    }
}
