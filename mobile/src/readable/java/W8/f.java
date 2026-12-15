package W8;

import P8.d0;
import j7.g;
import kotlin.jvm.internal.h;

/** Dispatcher.kt */
@kotlin.Metadata(
    d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016\u00a2\u0006\u0004\b\u0013\u0010\u0012J+\u0010\u0017\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b%\u0010&\u00a8\u0006("},
    d2 = {"LW8/f;", "LP8/d0;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lj7/g;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Le7/E;", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "dispatchYield", "LW8/i;", "", "tailDispatch", "E0", "(Ljava/lang/Runnable;LW8/i;Z)V", "close", "()V", "LW8/a;", "N", "()LW8/a;", "i", "I", "maxPoolSize", "idleWorkerKeepAliveNs", "J", "schedulerName", "Ljava/lang/String;", "coroutineScheduler", "LW8/a;", "coroutineScheduler", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public class f extends d0 {
    public final int i;
    public final int maxPoolSize;
    public final long idleWorkerKeepAliveNs;
    public final String schedulerName;
    public a coroutineScheduler;

    public f() {
        this(0, 0, 0L, null, 15, null);
    }

    public f(int corePoolSize, int maxPoolSize, long idleWorkerKeepAliveNs, String schedulerName) {
        this.i = corePoolSize;
        this.maxPoolSize = maxPoolSize;
        this.idleWorkerKeepAliveNs = idleWorkerKeepAliveNs;
        this.schedulerName = schedulerName;
        this.coroutineScheduler = this.N();
    }

    public f(int number, int number2, long number3, String text, int number4, h value) {
        this(((number4 & 1) != 0 ? W8.l.c : number), ((number4 & 2) != 0 ? W8.l.d : number2), ((number4 & 4) != 0 ? W8.l.e : number3), ((number4 & 8) != 0 ? "CoroutineScheduler" : text));
    }

    public final void E0(Runnable block, i context, boolean tailDispatch) {
        this.coroutineScheduler.D(block, context, tailDispatch);
    }

    public final a N() {
        return new a(this.i, this.maxPoolSize, this.idleWorkerKeepAliveNs, this.schedulerName);
    }

    public void close() {
        this.coroutineScheduler.close();
    }

    public void dispatch(g context, Runnable block) {
        a.K(this.coroutineScheduler, block, null, false, 6, null);
    }

    public void dispatchYield(g context, Runnable block) {
        a.K(this.coroutineScheduler, block, null, true, 2, null);
    }
}
