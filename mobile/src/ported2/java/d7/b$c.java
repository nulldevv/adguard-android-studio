package d7;

/** ReplaySubject.java */
public final class b$c extends java.util.concurrent.atomic.AtomicInteger implements Q6.b {
    public final P6.f e;
    public final d7.b i;
    public Object j;
    public volatile boolean k;

    public b$c(P6.f item, d7.b item2) {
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
        d7.b item = this.i;
        item.n(this);
    }
}
