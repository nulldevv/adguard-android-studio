package W6;

/** ObservableObserveOn.java */
public final class b extends W6.a {
    public final P6.g i;
    public final boolean j;
    public final int k;

    public b(P6.e item, P6.g item2, boolean flag, int value) {
        super(item);
        this.i = item2;
        this.j = flag;
        this.k = value;
    }

    public void j(P6.f item) {
        P6.g item2 = this.i;
        boolean flag = item2 instanceof Y6.m;
        if (!flag) {
            P6.g$b item3 = item2.c();
            P6.e item4 = this.e;
            boolean flag2 = this.j;
            int value = this.k;
            W6.b$a item5 = new W6.b$a(item, item3, flag2, value);
            item4.d((P6.f) item5);
            return;
        }
        P6.e item6 = this.e;
        item6.d(item);
    }
}
