package f7;

/** SlidingWindow.kt */
public final class U$a extends f7.b {
    public int j;
    public int k;
    public final f7.U l;

    public U$a(f7.U item) {
        super();
        this.l = item;
        int value = ((f7.a) item).size();
        this.j = value;
        int value2 = f7.U.d(item);
        this.k = value2;
    }

    public void a() {
        int value = this.j;
        if (value != 0) {
            f7.U item = this.l;
            Object[] array = f7.U.b(item);
            int value2 = this.k;
            Object object = array[value2];
            this.c(object);
            f7.U item2 = this.l;
            int value3 = this.k;
            int value4 = (value3 + 1);
            int value5 = f7.U.c(item2);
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
