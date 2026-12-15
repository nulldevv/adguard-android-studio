package Y6;

import P6.g;
import P6.g$b;
import java.util.concurrent.ThreadFactory;

/** NewThreadScheduler.java */
public final class f extends g {
    public static final h d = new h("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5))));
    public final ThreadFactory c;

    public f() {
        this(d);
    }

    public f(ThreadFactory threadFactory) {
        this.c = threadFactory;
    }

    public g$b c() {
        return new Y6.g(this.c);
    }
}
