package n6;

/** SlidingWindow.kt */
public final class U$a extends n6.b {
    public int j;
    public int k;
    public final n6.U l;

    public U$a(n6.U item) {
        super();
        this.l = item;
        int value = ((n6.a) item).size();
        this.j = value;
        int value2 = n6.U.d(item);
        this.k = value2;
    }

    public void a() {
        int value = this.j;
        if (value != 0) {
            n6.U item = this.l;
            Object[] array = n6.U.b(item);
            int value2 = this.k;
            Object object = array[value2];
            this.c(object);
            n6.U item2 = this.l;
            int value3 = this.k;
            int value4 = (value3 + 1);
            int value5 = n6.U.c(item2);
            int value6 = (value4 % value5);
            this.k = value6;
            int value7 = this.j;
            int value8 = (value7 + -1);
            this.j = value8;
            return;
        }
        this.b();
    }
}
