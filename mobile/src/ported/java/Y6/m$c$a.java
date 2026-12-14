package Y6;

/** TrampolineScheduler.java */
public final class m$c$a implements Runnable {
    public final Y6.m$b e;
    public final Y6.m$c i;

    public m$c$a(Y6.m$c item, Y6.m$b item2) {
        this.i = item;
        this.e = item2;
    }

    public void run() {
        Y6.m$b item = this.e;
        item.k = true;
        Y6.m$c item2 = this.i;
        java.util.concurrent.PriorityBlockingQueue priorityBlockingQueue = item2.e;
        Y6.m$b item3 = this.e;
        priorityBlockingQueue.remove((Object) item3);
    }
}
