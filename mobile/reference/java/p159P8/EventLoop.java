package p159P8;

import java.util.concurrent.locks.LockSupport;
import p323e7.Unit;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.Z, reason: use source file name */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LP8/Z;", "LP8/X;", "<init>", "()V", "Le7/E;", "a1", "", "now", "LP8/Y$a;", "delayedTask", "Z0", "(JLP8/Y$a;)V", "Ljava/lang/Thread;", "Y0", "()Ljava/lang/Thread;", "thread", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class EventLoop extends AbstractC1733X {
    /* JADX INFO: renamed from: Y0 */
    public abstract Thread getThread();

    /* JADX INFO: renamed from: Z0 */
    public void mo9859Z0(long now, AbstractC1734Y.a delayedTask) {
        DefaultExecutor.f8473n.m9912k1(now, delayedTask);
    }

    /* JADX INFO: renamed from: a1 */
    public final void m9923a1() {
        Unit unit;
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
            if (abstractTimeSourceM9943a != null) {
                abstractTimeSourceM9943a.m9938f(thread);
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
            if (unit == null) {
                LockSupport.unpark(thread);
            }
        }
    }
}
