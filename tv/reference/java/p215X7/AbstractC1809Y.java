package p215X7;

import androidx.concurrent.futures.C2335a;
import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p070H6._Ranges;
import p267c8.LockFreeTaskQueue2;
import p267c8.ThreadSafeHeap;
import p267c8.ThreadSafeHeap2;
import p376m6.Unit;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.Y */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u0002:\u000278B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00052\n\u0010\u0011\u001a\u00060\fj\u0002`\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0019\u0010\u0004J\u001b\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0011\u001a\u00060\fj\u0002`\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004R$\u0010+\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u001a8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b,\u0010(R\u0014\u0010/\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\tR\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101008\u0002X\u0082\u0004R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004R\u0013\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105008\u0002X\u0082\u0004¨\u00069"}, m19802d2 = {"LX7/Y;", "LX7/Z;", "LX7/N;", "<init>", "()V", "Lm6/E;", "shutdown", "", "Q0", "()J", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "dispatch", "(Lr6/g;Ljava/lang/Runnable;)V", "task", "Z0", "(Ljava/lang/Runnable;)V", "now", "LX7/Y$a;", "delayedTask", "f1", "(JLX7/Y$a;)V", "e1", "", "a1", "(Ljava/lang/Runnable;)Z", "Y0", "()Ljava/lang/Runnable;", "X0", "i1", "(LX7/Y$a;)Z", "", "g1", "(JLX7/Y$a;)I", "d1", "value", "b1", "()Z", "h1", "(Z)V", "isCompleted", "c1", "isEmpty", "L0", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "LX7/Y$b;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "", "_queue", "a", "b", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class AbstractC1809Y extends EventLoop implements Delay {

    /* JADX INFO: renamed from: k */
    public static final AtomicReferenceFieldUpdater f6439k = AtomicReferenceFieldUpdater.newUpdater(AbstractC1809Y.class, Object.class, "_queue");

    /* JADX INFO: renamed from: l */
    public static final AtomicReferenceFieldUpdater f6440l = AtomicReferenceFieldUpdater.newUpdater(AbstractC1809Y.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: m */
    public static final AtomicIntegerFieldUpdater f6441m = AtomicIntegerFieldUpdater.newUpdater(AbstractC1809Y.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* JADX INFO: renamed from: X7.Y$a */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010'\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\"\u0010&R0\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010(2\f\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b\u001d\u0010,¨\u0006."}, m19802d2 = {"LX7/Y$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "LX7/U;", "Lc8/O;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "other", "", "j", "(LX7/Y$a;)I", "", "now", "", "l", "(J)Z", "LX7/Y$b;", "delayed", "LX7/Y;", "eventLoop", "k", "(JLX7/Y$b;LX7/Y;)I", "Lm6/E;", "dispose", "()V", "", "toString", "()Ljava/lang/String;", "e", "J", "nanoTime", "_heap", "Ljava/lang/Object;", IntegerTokenConverter.CONVERTER_KEY, "I", "f", "()I", "(I)V", "index", "Lc8/N;", "value", "g", "()Lc8/N;", "(Lc8/N;)V", "heap", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static abstract class a implements Runnable, Comparable<a>, Job2, ThreadSafeHeap2 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int index;

        @Override // p215X7.Job2
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C1814b0.f6446a) {
                        return;
                    }
                    b bVar = obj instanceof b ? (b) obj : null;
                    if (bVar != null) {
                        bVar.m10347g(this);
                    }
                    this._heap = C1814b0.f6446a;
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p267c8.ThreadSafeHeap2
        /* JADX INFO: renamed from: e */
        public void mo7905e(ThreadSafeHeap<?> threadSafeHeap) {
            if (this._heap == C1814b0.f6446a) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = threadSafeHeap;
        }

        @Override // p267c8.ThreadSafeHeap2
        /* JADX INFO: renamed from: f, reason: from getter */
        public int getIndex() {
            return this.index;
        }

        @Override // p267c8.ThreadSafeHeap2
        /* JADX INFO: renamed from: g */
        public ThreadSafeHeap<?> mo7907g() {
            Object obj = this._heap;
            if (obj instanceof ThreadSafeHeap) {
                return (ThreadSafeHeap) obj;
            }
            return null;
        }

        @Override // p267c8.ThreadSafeHeap2
        /* JADX INFO: renamed from: i */
        public void mo7908i(int i9) {
            this.index = i9;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compareTo(a other) {
            long j9 = this.nanoTime - other.nanoTime;
            if (j9 > 0) {
                return 1;
            }
            return j9 < 0 ? -1 : 0;
        }

        /* JADX INFO: renamed from: k */
        public final int m7910k(long now, b delayed, AbstractC1809Y eventLoop) {
            synchronized (this) {
                if (this._heap == C1814b0.f6446a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        a aVarM10342b = delayed.m10342b();
                        if (eventLoop.m7894b1()) {
                            return 1;
                        }
                        if (aVarM10342b == null) {
                            delayed.timeNow = now;
                        } else {
                            long j9 = aVarM10342b.nanoTime;
                            if (j9 - now < 0) {
                                now = j9;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j10 = this.nanoTime;
                        long j11 = delayed.timeNow;
                        if (j10 - j11 < 0) {
                            this.nanoTime = j11;
                        }
                        delayed.m10341a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: l */
        public final boolean m7911l(long now) {
            return now - this.nanoTime >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: renamed from: X7.Y$b */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LX7/Y$b;", "Lc8/N;", "LX7/Y$a;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class b extends ThreadSafeHeap<a> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long timeNow;

        public b(long j9) {
            this.timeNow = j9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public final boolean m7894b1() {
        return f6441m.get(this) != 0;
    }

    @Override // p215X7.AbstractC1808X
    /* JADX INFO: renamed from: L0 */
    public long mo7885L0() {
        a aVarM10345e;
        if (super.mo7885L0() == 0) {
            return 0L;
        }
        Object obj = f6439k.get(this);
        if (obj != null) {
            if (!(obj instanceof LockFreeTaskQueue2)) {
                if (obj == C1814b0.f6447b) {
                    return LocationRequestCompat.PASSIVE_INTERVAL;
                }
                return 0L;
            }
            if (!((LockFreeTaskQueue2) obj).m10424g()) {
                return 0L;
            }
        }
        b bVar = (b) f6440l.get(this);
        if (bVar == null || (aVarM10345e = bVar.m10345e()) == null) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        long j9 = aVarM10345e.nanoTime;
        AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
        return _Ranges.m2280d(j9 - (abstractTimeSourceM7932a != null ? abstractTimeSourceM7932a.m7922a() : System.nanoTime()), 0L);
    }

    @Override // p215X7.AbstractC1808X
    /* JADX INFO: renamed from: Q0 */
    public long mo7890Q0() {
        a aVarM10348h;
        if (m7891R0()) {
            return 0L;
        }
        b bVar = (b) f6440l.get(this);
        if (bVar != null && !bVar.m10344d()) {
            AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
            long jM7922a = abstractTimeSourceM7932a != null ? abstractTimeSourceM7932a.m7922a() : System.nanoTime();
            do {
                synchronized (bVar) {
                    a aVarM10342b = bVar.m10342b();
                    aVarM10348h = null;
                    if (aVarM10342b != null) {
                        a aVar = aVarM10342b;
                        if (aVar.m7911l(jM7922a) && m7897a1(aVar)) {
                            aVarM10348h = bVar.m10348h(0);
                        }
                    }
                }
            } while (aVarM10348h != null);
        }
        Runnable runnableM7896Y0 = m7896Y0();
        if (runnableM7896Y0 == null) {
            return mo7885L0();
        }
        runnableM7896Y0.run();
        return 0L;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m7895X0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6439k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (C2335a.m9216a(f6439k, this, null, C1814b0.f6447b)) {
                    return;
                }
            } else if (obj instanceof LockFreeTaskQueue2) {
                ((LockFreeTaskQueue2) obj).m10421d();
                return;
            } else {
                if (obj == C1814b0.f6447b) {
                    return;
                }
                LockFreeTaskQueue2 lockFreeTaskQueue2 = new LockFreeTaskQueue2(8, true);
                Intrinsics.m19857d(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                lockFreeTaskQueue2.m10418a((Runnable) obj);
                if (C2335a.m9216a(f6439k, this, obj, lockFreeTaskQueue2)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final Runnable m7896Y0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6439k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof LockFreeTaskQueue2) {
                Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) obj;
                Object objM10427j = lockFreeTaskQueue2.m10427j();
                if (objM10427j != LockFreeTaskQueue2.f8616h) {
                    return (Runnable) objM10427j;
                }
                C2335a.m9216a(f6439k, this, obj, lockFreeTaskQueue2.m10426i());
            } else {
                if (obj == C1814b0.f6447b) {
                    return null;
                }
                if (C2335a.m9216a(f6439k, this, obj, null)) {
                    Intrinsics.m19857d(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public void mo7849Z0(Runnable task) {
        if (m7897a1(task)) {
            m7912V0();
        } else {
            DefaultExecutor.f6420n.mo7849Z0(task);
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m7897a1(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6439k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m7894b1()) {
                return false;
            }
            if (obj == null) {
                if (C2335a.m9216a(f6439k, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof LockFreeTaskQueue2) {
                Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) obj;
                int iM10418a = lockFreeTaskQueue2.m10418a(task);
                if (iM10418a == 0) {
                    return true;
                }
                if (iM10418a == 1) {
                    C2335a.m9216a(f6439k, this, obj, lockFreeTaskQueue2.m10426i());
                } else if (iM10418a == 2) {
                    return false;
                }
            } else {
                if (obj == C1814b0.f6447b) {
                    return false;
                }
                LockFreeTaskQueue2 lockFreeTaskQueue3 = new LockFreeTaskQueue2(8, true);
                Intrinsics.m19857d(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                lockFreeTaskQueue3.m10418a((Runnable) obj);
                lockFreeTaskQueue3.m10418a(task);
                if (C2335a.m9216a(f6439k, this, obj, lockFreeTaskQueue3)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    public boolean m7898c1() {
        if (!m7889P0()) {
            return false;
        }
        b bVar = (b) f6440l.get(this);
        if (bVar != null && !bVar.m10344d()) {
            return false;
        }
        Object obj = f6439k.get(this);
        if (obj != null) {
            if (obj instanceof LockFreeTaskQueue2) {
                return ((LockFreeTaskQueue2) obj).m10424g();
            }
            if (obj != C1814b0.f6447b) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m7899d1() {
        a aVarM10349i;
        AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
        long jM7922a = abstractTimeSourceM7932a != null ? abstractTimeSourceM7932a.m7922a() : System.nanoTime();
        while (true) {
            b bVar = (b) f6440l.get(this);
            if (bVar == null || (aVarM10349i = bVar.m10349i()) == null) {
                return;
            } else {
                mo7848U0(jM7922a, aVarM10349i);
            }
        }
    }

    @Override // p215X7.CoroutineDispatcher
    public final void dispatch(CoroutineContext4 context, Runnable block) {
        mo7849Z0(block);
    }

    /* JADX INFO: renamed from: e1 */
    public final void m7900e1() {
        f6439k.set(this, null);
        f6440l.set(this, null);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m7901f1(long now, a delayedTask) {
        int iM7902g1 = m7902g1(now, delayedTask);
        if (iM7902g1 == 0) {
            if (m7904i1(delayedTask)) {
                m7912V0();
            }
        } else if (iM7902g1 == 1) {
            mo7848U0(now, delayedTask);
        } else if (iM7902g1 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final int m7902g1(long now, a delayedTask) {
        if (m7894b1()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6440l;
        b bVar = (b) atomicReferenceFieldUpdater.get(this);
        if (bVar == null) {
            C2335a.m9216a(atomicReferenceFieldUpdater, this, null, new b(now));
            Object obj = atomicReferenceFieldUpdater.get(this);
            Intrinsics.m19856c(obj);
            bVar = (b) obj;
        }
        return delayedTask.m7910k(now, bVar, this);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m7903h1(boolean z9) {
        f6441m.set(this, z9 ? 1 : 0);
    }

    /* JADX INFO: renamed from: i1 */
    public final boolean m7904i1(a task) {
        b bVar = (b) f6440l.get(this);
        return (bVar != null ? bVar.m10345e() : null) == task;
    }

    @Override // p215X7.AbstractC1808X
    public void shutdown() {
        C1788I0.f6416a.m7839c();
        m7903h1(true);
        m7895X0();
        while (mo7890Q0() <= 0) {
        }
        m7899d1();
    }
}
