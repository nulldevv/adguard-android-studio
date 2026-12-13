package p215X7;

import java.util.concurrent.locks.LockSupport;
import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.Z, reason: use source file name */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"LX7/Z;", "LX7/X;", "<init>", "()V", "Lm6/E;", "V0", "", "now", "LX7/Y$a;", "delayedTask", "U0", "(JLX7/Y$a;)V", "Ljava/lang/Thread;", "T0", "()Ljava/lang/Thread;", "thread", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class EventLoop extends AbstractC1808X {
    /* JADX INFO: renamed from: T0 */
    public abstract Thread getThread();

    /* JADX INFO: renamed from: U0 */
    public void mo7848U0(long now, AbstractC1809Y.a delayedTask) {
        DefaultExecutor.f6420n.m7901f1(now, delayedTask);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m7912V0() {
        Unit unit;
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
            if (abstractTimeSourceM7932a != null) {
                abstractTimeSourceM7932a.m7927f(thread);
                unit = Unit.f18551a;
            } else {
                unit = null;
            }
            if (unit == null) {
                LockSupport.unpark(thread);
            }
        }
    }
}
