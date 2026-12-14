package P8;

/** EventLoop.kt */
public abstract class Z extends P8.X {
    public Z() {
        super();
    }

    public abstract Thread Y0();

    public void Z0(long value, P8.Y$a item) {
        P8.L item2 = P8.L.n;
        ((P8.Y) item2).k1(value, item);
    }

    public final void a1() {
        Thread thread = this.Y0();
        Thread thread2 = Thread.currentThread();
        if (thread2 == thread) {
            return;
        }
        P8.b item = P8.c.a();
        if (item == null) {
            if (0 != 0) {
                return;
            }
            java.util.concurrent.locks.LockSupport.unpark(thread);
            return;
        }
        item.f(thread);
        e7.E item2 = e7.E.a;
        if (item2 != null) {
            return;
        }
        java.util.concurrent.locks.LockSupport.unpark(thread);
    }
}
