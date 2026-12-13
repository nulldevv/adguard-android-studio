package p217V6;

import java.util.concurrent.atomic.AtomicInteger;
import p268a7.QueueDisposable;

/* JADX INFO: renamed from: V6.a, reason: use source file name */
/* JADX INFO: compiled from: BasicIntQueueDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements QueueDisposable<T> {
    @Override // p268a7.SimpleQueue
    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
