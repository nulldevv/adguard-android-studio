package g6;

/** TrampolineScheduler.java */
public final class m$c$a implements Runnable {
    public final g6.m$b e;
    public final g6.m$c i;

    public m$c$a(g6.m$c item, g6.m$b item2) {
        this.i = item;
        this.e = item2;
    }

    public void run() {
        g6.m$b item = this.e;
        item.k = true;
        g6.m$c item2 = this.i;
        java.util.concurrent.PriorityBlockingQueue priorityBlockingQueue = item2.e;
        g6.m$b item3 = this.e;
        priorityBlockingQueue.remove((Object) item3);
    }
}
