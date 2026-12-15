package Y6;

import Q6.b;
import b7.a;
import java.util.concurrent.atomic.AtomicBoolean;

/** ExecutorScheduler.java */
public final class d$c$a extends AtomicBoolean implements Runnable,
b {
    public final Runnable e;

    public d$c$a(Runnable runnable2) {
        this.e = runnable2;
    }

    public void dispose() {
        this.lazySet(true);
    }

    public void run() {
        if (this.get()) {
            return;
        }
        try {
            this.e.run();
            this.lazySet(true);
            return;
        }
        catch (Throwable throwable) {
            try {
                a.k(throwable);
                throw throwable;
            }
            catch (Throwable throwable2) {
                this.lazySet(true);
                throw throwable2;
            }
        }
    }
}
