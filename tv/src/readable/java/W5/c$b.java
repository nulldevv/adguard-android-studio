package W5;

import Y5.b;
import android.os.Handler;
import j6.a;

/** HandlerScheduler.java */
public final class c$b implements Runnable,
b {
    public final Handler e;
    public final Runnable i;
    public volatile boolean j;

    public c$b(Handler handler, Runnable runnable2) {
        this.e = handler;
        this.i = runnable2;
    }

    public void dispose() {
        this.e.removeCallbacks((Runnable)this);
        this.j = true;
    }

    public void run() {
        try {
            this.i.run();
        }
        catch (Throwable throwable) {
            a.k(throwable);
        }
    }
}
