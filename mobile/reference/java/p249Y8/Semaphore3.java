package p249Y8;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p209U8.ConcurrentLinkedList;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Y8.f, reason: use source file name */
/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178\u0006¨\u0006\u001a"}, m34209d2 = {"LY8/f;", "LU8/C;", "", "id", "prev", "", "pointers", "<init>", "(JLY8/f;I)V", "index", "", "cause", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "o", "(ILjava/lang/Throwable;Lj7/g;)V", "", "toString", "()Ljava/lang/String;", "n", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "", "acquirers", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Semaphore3 extends ConcurrentLinkedList<Semaphore3> {

    /* JADX INFO: renamed from: l */
    public final AtomicReferenceArray f12534l;

    public Semaphore3(long j10, Semaphore3 semaphore3, int i10) {
        super(j10, semaphore3, i10);
        this.f12534l = new AtomicReferenceArray(Semaphore2.f12533f);
    }

    @Override // p209U8.ConcurrentLinkedList
    /* JADX INFO: renamed from: n */
    public int mo10522n() {
        return Semaphore2.f12533f;
    }

    @Override // p209U8.ConcurrentLinkedList
    /* JADX INFO: renamed from: o */
    public void mo10523o(int index, Throwable cause, CoroutineContext4 context) {
        getF12534l().set(index, Semaphore2.f12532e);
        m11890p();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final AtomicReferenceArray getF12534l() {
        return this.f12534l;
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.id + ", hashCode=" + hashCode() + ']';
    }
}
