package Y6;

/** ExecutorScheduler.java */
public final class d$c$c implements Runnable {
    public final T6.d e;
    public final Runnable i;
    public final Y6.d$c j;

    public d$c$c(Y6.d$c item, T6.d item2, Runnable runnable) {
        this.j = item;
        this.e = item2;
        this.i = runnable;
    }

    public void run() {
        T6.d item = this.e;
        Y6.d$c item2 = this.j;
        Runnable runnable = this.i;
        Q6.b item3 = item2.b(runnable);
        item.a(item3);
    }
}
