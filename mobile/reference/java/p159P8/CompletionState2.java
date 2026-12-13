package p159P8;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.p, reason: use source file name */
/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u000b\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¨\u0006\u000e"}, m34209d2 = {"LP8/p;", "LP8/w;", "Lj7/d;", "continuation", "", "cause", "", "handled", "<init>", "(Lj7/d;Ljava/lang/Throwable;Z)V", "c", "()Z", "Lkotlinx/atomicfu/AtomicBoolean;", "_resumed", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class CompletionState2 extends CompletionState3 {

    /* JADX INFO: renamed from: c */
    public static final AtomicIntegerFieldUpdater f8525c = AtomicIntegerFieldUpdater.newUpdater(CompletionState2.class, "_resumed");
    private volatile int _resumed;

    public CompletionState2(Continuation<?> continuation, Throwable th, boolean z9) {
        if (th == null) {
            th = new CancellationException("Continuation " + continuation + " was cancelled normally");
        }
        super(th, z9);
        this._resumed = 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10010c() {
        return f8525c.compareAndSet(this, 0, 1);
    }
}
