package Y6;

/** ExecutorScheduler.java */
public final class d$a implements Runnable {
    public final Y6.d$b e;
    public final Y6.d i;

    public d$a(Y6.d item, Y6.d$b item2) {
        this.i = item;
        this.e = item2;
    }

    public void run() {
        Y6.d$b item = this.e;
        T6.d item2 = item.i;
        Y6.d item3 = this.i;
        Q6.b item4 = item3.e((Runnable) item);
        item2.a(item4);
    }
}
