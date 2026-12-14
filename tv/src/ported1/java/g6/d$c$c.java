package g6;

/** ExecutorScheduler.java */
public final class d$c$c implements Runnable {
    public final b6.d e;
    public final Runnable i;
    public final g6.d$c j;

    public d$c$c(g6.d$c item, b6.d item2, Runnable runnable) {
        this.j = item;
        this.e = item2;
        this.i = runnable;
    }

    public void run() {
        b6.d item = this.e;
        g6.d$c item2 = this.j;
        Runnable runnable = this.i;
        Y5.b item3 = item2.b(runnable);
        item.a(item3);
    }
}
