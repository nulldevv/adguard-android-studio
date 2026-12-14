package l6;

/** ReplaySubject.java */
public final class b$c extends java.util.concurrent.atomic.AtomicInteger implements Y5.b {
    public final X5.f e;
    public final l6.b i;
    public Object j;
    public volatile boolean k;

    public b$c(X5.f item, l6.b item2) {
        super();
        this.e = item;
        this.i = item2;
    }

    public void dispose() {
        boolean flag = this.k;
        if (flag) {
            return;
        }
        this.k = true;
        l6.b item = this.i;
        item.n(this);
    }
}
