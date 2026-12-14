package X7;

/** EventLoop.kt */
public abstract class Z extends X7.X {
    public Z() {
        super();
    }

    public abstract Thread T0();

    public void U0(long value, X7.Y$a item) {
        X7.L item2 = X7.L.n;
        ((X7.Y) item2).f1(value, item);
    }

    public final void V0() {
        Thread thread = this.T0();
        Thread thread2 = Thread.currentThread();
        if (thread2 == thread) {
            return;
        }
        X7.b item = X7.c.a();
        if (item == null) {
            if (0 != 0) {
                return;
            }
            java.util.concurrent.locks.LockSupport.unpark(thread);
            return;
        }
        item.f(thread);
        m6.E item2 = m6.E.a;
        if (item2 != null) {
            return;
        }
        java.util.concurrent.locks.LockSupport.unpark(thread);
    }
}
