package p298e8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p233Z7.C1976i;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: e8.n, reason: use source file name */
/* JADX INFO: compiled from: WorkQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0006J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000fH\u0002¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b(\u0010\u0006J\u0015\u0010)\u001a\u00020\u0017*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u00100\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004R\u000b\u00105\u001a\u0002038\u0002X\u0082\u0004R\u0013\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004068\u0002X\u0082\u0004R\u000b\u00108\u001a\u0002038\u0002X\u0082\u0004¨\u00069"}, m19802d2 = {"Le8/n;", "", "<init>", "()V", "Le8/h;", "g", "()Le8/h;", "task", "", "fair", "a", "(Le8/h;Z)Le8/h;", "", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "Lkotlin/jvm/internal/F;", "stolenTaskRef", "", "n", "(ILkotlin/jvm/internal/F;)J", "h", "Le8/d;", "globalQueue", "Lm6/E;", "f", "(Le8/d;)V", "b", "(Le8/h;)Le8/h;", "l", "(I)Le8/h;", "onlyBlocking", "k", "(Z)Le8/h;", "index", "m", "(IZ)Le8/h;", "o", "queue", "j", "(Le8/d;)Z", IntegerTokenConverter.CONVERTER_KEY, "c", "(Le8/h;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "e", "()I", "size", DateTokenConverter.CONVERTER_KEY, "bufferSize", "Lkotlinx/atomicfu/AtomicInt;", "blockingTasksInBuffer", "consumerIndex", "Lkotlinx/atomicfu/AtomicRef;", "lastScheduledTask", "producerIndex", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class WorkQueue {

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater f13119b = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c */
    public static final AtomicIntegerFieldUpdater f13120c = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex");

    /* JADX INFO: renamed from: d */
    public static final AtomicIntegerFieldUpdater f13121d = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex");

    /* JADX INFO: renamed from: e */
    public static final AtomicIntegerFieldUpdater f13122e = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AtomicReferenceArray<Tasks4> buffer = new AtomicReferenceArray<>(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    /* JADX INFO: renamed from: a */
    public final Tasks4 m14776a(Tasks4 task, boolean fair) {
        if (fair) {
            return m14777b(task);
        }
        Tasks4 tasks4 = (Tasks4) f13119b.getAndSet(this, task);
        if (tasks4 == null) {
            return null;
        }
        return m14777b(tasks4);
    }

    /* JADX INFO: renamed from: b */
    public final Tasks4 m14777b(Tasks4 task) {
        if (m14779d() == 127) {
            return task;
        }
        if (task.taskContext.getTaskMode() == 1) {
            f13122e.incrementAndGet(this);
        }
        int i9 = f13120c.get(this) & 127;
        while (this.buffer.get(i9) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(i9, task);
        f13120c.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m14778c(Tasks4 tasks4) {
        if (tasks4 == null || tasks4.taskContext.getTaskMode() != 1) {
            return;
        }
        f13122e.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: d */
    public final int m14779d() {
        return f13120c.get(this) - f13121d.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final int m14780e() {
        return f13119b.get(this) != null ? m14779d() + 1 : m14779d();
    }

    /* JADX INFO: renamed from: f */
    public final void m14781f(Tasks globalQueue) {
        Tasks4 tasks4 = (Tasks4) f13119b.getAndSet(this, null);
        if (tasks4 != null) {
            globalQueue.m10414a(tasks4);
        }
        while (m14785j(globalQueue)) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final Tasks4 m14782g() {
        Tasks4 tasks4 = (Tasks4) f13119b.getAndSet(this, null);
        return tasks4 == null ? m14784i() : tasks4;
    }

    /* JADX INFO: renamed from: h */
    public final Tasks4 m14783h() {
        return m14786k(true);
    }

    /* JADX INFO: renamed from: i */
    public final Tasks4 m14784i() {
        Tasks4 andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13121d;
            int i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 - f13120c.get(this) == 0) {
                return null;
            }
            int i10 = i9 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i9, i9 + 1) && (andSet = this.buffer.getAndSet(i10, null)) != null) {
                m14778c(andSet);
                return andSet;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m14785j(Tasks queue) {
        Tasks4 tasks4M14784i = m14784i();
        if (tasks4M14784i == null) {
            return false;
        }
        queue.m10414a(tasks4M14784i);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final Tasks4 m14786k(boolean onlyBlocking) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Tasks4 tasks4;
        do {
            atomicReferenceFieldUpdater = f13119b;
            tasks4 = (Tasks4) atomicReferenceFieldUpdater.get(this);
            if (tasks4 != null) {
                if ((tasks4.taskContext.getTaskMode() == 1) == onlyBlocking) {
                }
            }
            int i9 = f13121d.get(this);
            int i10 = f13120c.get(this);
            while (i9 != i10) {
                if (onlyBlocking && f13122e.get(this) == 0) {
                    return null;
                }
                i10--;
                Tasks4 tasks4M14788m = m14788m(i10, onlyBlocking);
                if (tasks4M14788m != null) {
                    return tasks4M14788m;
                }
            }
            return null;
        } while (!C2335a.m9216a(atomicReferenceFieldUpdater, this, tasks4, null));
        return tasks4;
    }

    /* JADX INFO: renamed from: l */
    public final Tasks4 m14787l(int stealingMode) {
        int i9 = f13121d.get(this);
        int i10 = f13120c.get(this);
        boolean z9 = stealingMode == 1;
        while (i9 != i10) {
            if (z9 && f13122e.get(this) == 0) {
                return null;
            }
            int i11 = i9 + 1;
            Tasks4 tasks4M14788m = m14788m(i9, z9);
            if (tasks4M14788m != null) {
                return tasks4M14788m;
            }
            i9 = i11;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final Tasks4 m14788m(int index, boolean onlyBlocking) {
        int i9 = index & 127;
        Tasks4 tasks4 = this.buffer.get(i9);
        if (tasks4 != null) {
            if ((tasks4.taskContext.getTaskMode() == 1) == onlyBlocking && C1976i.m8632a(this.buffer, i9, tasks4, null)) {
                if (onlyBlocking) {
                    f13122e.decrementAndGet(this);
                }
                return tasks4;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final long m14789n(int stealingMode, Ref3<Tasks4> stolenTaskRef) {
        T tM14784i = stealingMode == 3 ? m14784i() : m14787l(stealingMode);
        if (tM14784i == 0) {
            return m14790o(stealingMode, stolenTaskRef);
        }
        stolenTaskRef.f16745e = tM14784i;
        return -1L;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, e8.h, java.lang.Object] */
    /* JADX INFO: renamed from: o */
    public final long m14790o(int stealingMode, Ref3<Tasks4> stolenTaskRef) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? r9;
        do {
            atomicReferenceFieldUpdater = f13119b;
            r9 = (Tasks4) atomicReferenceFieldUpdater.get(this);
            if (r9 == 0) {
                return -2L;
            }
            if (((r9.taskContext.getTaskMode() != 1 ? 2 : 1) & stealingMode) == 0) {
                return -2L;
            }
            long jMo14771a = Tasks8.f13115f.mo14771a() - r9.submissionTime;
            long j9 = Tasks8.f13111b;
            if (jMo14771a < j9) {
                return j9 - jMo14771a;
            }
        } while (!C2335a.m9216a(atomicReferenceFieldUpdater, this, r9, null));
        stolenTaskRef.f16745e = r9;
        return -1L;
    }
}
