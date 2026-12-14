package g6;

/** ExecutorScheduler.java */
public final class d$a implements Runnable {
    public final g6.d$b e;
    public final g6.d i;

    public d$a(g6.d item, g6.d$b item2) {
        this.i = item;
        this.e = item2;
    }

    public void run() {
        g6.d$b item = this.e;
        b6.d item2 = item.i;
        g6.d item3 = this.i;
        Y5.b item4 = item3.e((Runnable) item);
        item2.a(item4);
    }
}
