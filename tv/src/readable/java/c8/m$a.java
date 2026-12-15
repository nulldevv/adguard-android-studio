package c8;

import X7.F;
import c8.m;
import r6.g;
import r6.h;

/** LimitedDispatcher.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"Lc8/m$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lc8/m;Ljava/lang/Runnable;)V", "Lm6/E;", "run", "()V", "currentTask", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public final class m$a implements Runnable {
    public Runnable currentTask;
    public final m i;

    public m$a(m m3, Runnable runnable2) {
        this.i = m3;
        this.currentTask = runnable2;
    }

    public void run() {
        int n3 = 0;
        while (true) {
            int n4;
            try {
                this.currentTask.run();
            }
            catch (Throwable throwable) {
                F.a((g)h.e, throwable);
            }
            Runnable runnable2 = m.A0(this.i);
            if (runnable2 == null) {
                return;
            }
            this.currentTask = runnable2;
            n3 = n4 = n3 + 1;
            if (n4 < 16) continue;
            n3 = n4;
            if (m.N(this.i).isDispatchNeeded((g)this.i)) break;
        }
        m.N(this.i).dispatch((g)this.i, this);
    }
}
