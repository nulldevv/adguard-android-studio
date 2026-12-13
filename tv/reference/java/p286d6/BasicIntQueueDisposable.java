package p286d6;

import java.util.concurrent.atomic.AtomicInteger;
import p336i6.QueueDisposable;

/* JADX INFO: renamed from: d6.a, reason: use source file name */
/* JADX INFO: compiled from: BasicIntQueueDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements QueueDisposable<T> {
    @Override // p336i6.SimpleQueue
    public final boolean offer(T t9) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
