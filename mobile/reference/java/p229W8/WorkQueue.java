package p229W8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p179R8.C1912i;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: W8.n, reason: use source file name */
/* JADX INFO: compiled from: WorkQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0006J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000fH\u0002¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b(\u0010\u0006J\u0015\u0010)\u001a\u00020\u0017*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u00100\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004R\u000b\u00105\u001a\u0002038\u0002X\u0082\u0004R\u0013\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004068\u0002X\u0082\u0004R\u000b\u00108\u001a\u0002038\u0002X\u0082\u0004¨\u00069"}, m34209d2 = {"LW8/n;", "", "<init>", "()V", "LW8/h;", "g", "()LW8/h;", "task", "", "fair", "a", "(LW8/h;Z)LW8/h;", "", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "Lkotlin/jvm/internal/G;", "stolenTaskRef", "", "n", "(ILkotlin/jvm/internal/G;)J", "h", "LW8/d;", "globalQueue", "Le7/E;", "f", "(LW8/d;)V", "b", "(LW8/h;)LW8/h;", "l", "(I)LW8/h;", "onlyBlocking", "k", "(Z)LW8/h;", "index", "m", "(IZ)LW8/h;", "o", "queue", "j", "(LW8/d;)Z", IntegerTokenConverter.CONVERTER_KEY, "c", "(LW8/h;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "e", "()I", "size", DateTokenConverter.CONVERTER_KEY, "bufferSize", "Lkotlinx/atomicfu/AtomicInt;", "blockingTasksInBuffer", "consumerIndex", "Lkotlinx/atomicfu/AtomicRef;", "lastScheduledTask", "producerIndex", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class WorkQueue {

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater f12017b = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c */
    public static final AtomicIntegerFieldUpdater f12018c = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex");

    /* JADX INFO: renamed from: d */
    public static final AtomicIntegerFieldUpdater f12019d = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex");

    /* JADX INFO: renamed from: e */
    public static final AtomicIntegerFieldUpdater f12020e = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AtomicReferenceArray<Tasks4> buffer = new AtomicReferenceArray<>(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    /* JADX INFO: renamed from: a */
    public final Tasks4 m13368a(Tasks4 task, boolean fair) {
        if (fair) {
            return m13369b(task);
        }
        Tasks4 tasks4 = (Tasks4) f12017b.getAndSet(this, task);
        if (tasks4 == null) {
            return null;
        }
        return m13369b(tasks4);
    }

    /* JADX INFO: renamed from: b */
    public final Tasks4 m13369b(Tasks4 task) {
        if (m13371d() == 127) {
            return task;
        }
        if (task.taskContext.getTaskMode() == 1) {
            f12020e.incrementAndGet(this);
        }
        int i10 = f12018c.get(this) & 127;
        while (this.buffer.get(i10) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(i10, task);
        f12018c.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m13370c(Tasks4 tasks4) {
        if (tasks4 == null || tasks4.taskContext.getTaskMode() != 1) {
            return;
        }
        f12020e.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: d */
    public final int m13371d() {
        return f12018c.get(this) - f12019d.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final int m13372e() {
        return f12017b.get(this) != null ? m13371d() + 1 : m13371d();
    }

    /* JADX INFO: renamed from: f */
    public final void m13373f(Tasks globalQueue) {
        Tasks4 tasks4 = (Tasks4) f12017b.getAndSet(this, null);
        if (tasks4 != null) {
            globalQueue.m11992a(tasks4);
        }
        while (m13377j(globalQueue)) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final Tasks4 m13374g() {
        Tasks4 tasks4 = (Tasks4) f12017b.getAndSet(this, null);
        return tasks4 == null ? m13376i() : tasks4;
    }

    /* JADX INFO: renamed from: h */
    public final Tasks4 m13375h() {
        return m13378k(true);
    }

    /* JADX INFO: renamed from: i */
    public final Tasks4 m13376i() {
        Tasks4 andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12019d;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 - f12018c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1) && (andSet = this.buffer.getAndSet(i11, null)) != null) {
                m13370c(andSet);
                return andSet;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13377j(Tasks queue) {
        Tasks4 tasks4M13376i = m13376i();
        if (tasks4M13376i == null) {
            return false;
        }
        queue.m11992a(tasks4M13376i);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final Tasks4 m13378k(boolean onlyBlocking) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Tasks4 tasks4;
        do {
            atomicReferenceFieldUpdater = f12017b;
            tasks4 = (Tasks4) atomicReferenceFieldUpdater.get(this);
            if (tasks4 != null) {
                if ((tasks4.taskContext.getTaskMode() == 1) == onlyBlocking) {
                }
            }
            int i10 = f12019d.get(this);
            int i11 = f12018c.get(this);
            while (i10 != i11) {
                if (onlyBlocking && f12020e.get(this) == 0) {
                    return null;
                }
                i11--;
                Tasks4 tasks4M13380m = m13380m(i11, onlyBlocking);
                if (tasks4M13380m != null) {
                    return tasks4M13380m;
                }
            }
            return null;
        } while (!C3056a.m14866a(atomicReferenceFieldUpdater, this, tasks4, null));
        return tasks4;
    }

    /* JADX INFO: renamed from: l */
    public final Tasks4 m13379l(int stealingMode) {
        int i10 = f12019d.get(this);
        int i11 = f12018c.get(this);
        boolean z9 = stealingMode == 1;
        while (i10 != i11) {
            if (z9 && f12020e.get(this) == 0) {
                return null;
            }
            int i12 = i10 + 1;
            Tasks4 tasks4M13380m = m13380m(i10, z9);
            if (tasks4M13380m != null) {
                return tasks4M13380m;
            }
            i10 = i12;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final Tasks4 m13380m(int index, boolean onlyBlocking) {
        int i10 = index & 127;
        Tasks4 tasks4 = this.buffer.get(i10);
        if (tasks4 != null) {
            if ((tasks4.taskContext.getTaskMode() == 1) == onlyBlocking && C1912i.m10519a(this.buffer, i10, tasks4, null)) {
                if (onlyBlocking) {
                    f12020e.decrementAndGet(this);
                }
                return tasks4;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final long m13381n(int stealingMode, Ref4<Tasks4> stolenTaskRef) {
        T tM13376i = stealingMode == 3 ? m13376i() : m13379l(stealingMode);
        if (tM13376i == 0) {
            return m13382o(stealingMode, stolenTaskRef);
        }
        stolenTaskRef.f36707e = tM13376i;
        return -1L;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, W8.h, java.lang.Object] */
    /* JADX INFO: renamed from: o */
    public final long m13382o(int stealingMode, Ref4<Tasks4> stolenTaskRef) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? r10;
        do {
            atomicReferenceFieldUpdater = f12017b;
            r10 = (Tasks4) atomicReferenceFieldUpdater.get(this);
            if (r10 == 0) {
                return -2L;
            }
            if (((r10.taskContext.getTaskMode() != 1 ? 2 : 1) & stealingMode) == 0) {
                return -2L;
            }
            long jMo13363a = Tasks8.f12013f.mo13363a() - r10.submissionTime;
            long j10 = Tasks8.f12009b;
            if (jMo13363a < j10) {
                return j10 - jMo13363a;
            }
        } while (!C3056a.m14866a(atomicReferenceFieldUpdater, this, r10, null));
        stolenTaskRef.f36707e = r10;
        return -1L;
    }
}
