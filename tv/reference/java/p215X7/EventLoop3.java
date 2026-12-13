package p215X7;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.f, reason: use source file name */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LX7/f;", "LX7/Y;", "Ljava/lang/Thread;", "thread", "<init>", "(Ljava/lang/Thread;)V", "n", "Ljava/lang/Thread;", "T0", "()Ljava/lang/Thread;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class EventLoop3 extends AbstractC1809Y {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Thread thread;

    public EventLoop3(Thread thread) {
        this.thread = thread;
    }

    @Override // p215X7.EventLoop
    /* JADX INFO: renamed from: T0, reason: from getter */
    public Thread getThread() {
        return this.thread;
    }
}
