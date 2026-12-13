package p159P8;

import androidx.concurrent.futures.C3056a;
import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p209U8.LockFreeTaskQueue2;
import p209U8.ThreadSafeHeap;
import p209U8.ThreadSafeHeap2;
import p323e7.Unit;
import p378j7.CoroutineContext4;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.Y */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u0002:\u000278B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00052\n\u0010\u0011\u001a\u00060\fj\u0002`\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0019\u0010\u0004J\u001b\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0011\u001a\u00060\fj\u0002`\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004R$\u0010+\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u001a8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b,\u0010(R\u0014\u0010/\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\tR\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101008\u0002X\u0082\u0004R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004R\u0013\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105008\u0002X\u0082\u0004¨\u00069"}, m34209d2 = {"LP8/Y;", "LP8/Z;", "LP8/N;", "<init>", "()V", "Le7/E;", "shutdown", "", "V0", "()J", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "task", "e1", "(Ljava/lang/Runnable;)V", "now", "LP8/Y$a;", "delayedTask", "k1", "(JLP8/Y$a;)V", "j1", "", "f1", "(Ljava/lang/Runnable;)Z", "d1", "()Ljava/lang/Runnable;", "c1", "n1", "(LP8/Y$a;)Z", "", "l1", "(JLP8/Y$a;)I", "i1", "value", "g1", "()Z", "m1", "(Z)V", "isCompleted", "h1", "isEmpty", "Q0", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "LP8/Y$b;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "", "_queue", "a", "b", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class AbstractC1734Y extends EventLoop implements Delay {

    /* JADX INFO: renamed from: k */
    public static final AtomicReferenceFieldUpdater f8492k = AtomicReferenceFieldUpdater.newUpdater(AbstractC1734Y.class, Object.class, "_queue");

    /* JADX INFO: renamed from: l */
    public static final AtomicReferenceFieldUpdater f8493l = AtomicReferenceFieldUpdater.newUpdater(AbstractC1734Y.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: m */
    public static final AtomicIntegerFieldUpdater f8494m = AtomicIntegerFieldUpdater.newUpdater(AbstractC1734Y.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* JADX INFO: renamed from: P8.Y$a */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010'\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\"\u0010&R0\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010(2\f\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010*\"\u0004\b+\u0010,¨\u0006."}, m34209d2 = {"LP8/Y$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "LP8/U;", "LU8/O;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "other", "", "j", "(LP8/Y$a;)I", "", "now", "", "l", "(J)Z", "LP8/Y$b;", "delayed", "LP8/Y;", "eventLoop", "k", "(JLP8/Y$b;LP8/Y;)I", "Le7/E;", "dispose", "()V", "", "toString", "()Ljava/lang/String;", "e", "J", "nanoTime", "_heap", "Ljava/lang/Object;", IntegerTokenConverter.CONVERTER_KEY, "I", "f", "()I", "(I)V", "index", "LU8/N;", "value", "()LU8/N;", "c", "(LU8/N;)V", "heap", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static abstract class a implements Runnable, Comparable<a>, Job2, ThreadSafeHeap2 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int index;

        @Override // p209U8.ThreadSafeHeap2
        /* JADX INFO: renamed from: c */
        public void mo9916c(ThreadSafeHeap<?> threadSafeHeap) {
            if (this._heap == C1739b0.f8499a) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = threadSafeHeap;
        }

        @Override // p159P8.Job2
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C1739b0.f8499a) {
                        return;
                    }
                    b bVar = obj instanceof b ? (b) obj : null;
                    if (bVar != null) {
                        bVar.m11925g(this);
                    }
                    this._heap = C1739b0.f8499a;
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p209U8.ThreadSafeHeap2
        /* JADX INFO: renamed from: e */
        public ThreadSafeHeap<?> mo9917e() {
            Object obj = this._heap;
            if (obj instanceof ThreadSafeHeap) {
                return (ThreadSafeHeap) obj;
            }
            return null;
        }

        @Override // p209U8.ThreadSafeHeap2
        /* JADX INFO: renamed from: f, reason: from getter */
        public int getIndex() {
            return this.index;
        }

        @Override // p209U8.ThreadSafeHeap2
        /* JADX INFO: renamed from: i */
        public void mo9919i(int i10) {
            this.index = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compareTo(a other) {
            long j10 = this.nanoTime - other.nanoTime;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        /* JADX INFO: renamed from: k */
        public final int m9921k(long now, b delayed, AbstractC1734Y eventLoop) {
            synchronized (this) {
                if (this._heap == C1739b0.f8499a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        a aVarM11920b = delayed.m11920b();
                        if (eventLoop.m9905g1()) {
                            return 1;
                        }
                        if (aVarM11920b == null) {
                            delayed.timeNow = now;
                        } else {
                            long j10 = aVarM11920b.nanoTime;
                            if (j10 - now < 0) {
                                now = j10;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j11 = this.nanoTime;
                        long j12 = delayed.timeNow;
                        if (j11 - j12 < 0) {
                            this.nanoTime = j12;
                        }
                        delayed.m11919a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: l */
        public final boolean m9922l(long now) {
            return now - this.nanoTime >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: renamed from: P8.Y$b */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LP8/Y$b;", "LU8/N;", "LP8/Y$a;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class b extends ThreadSafeHeap<a> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long timeNow;

        public b(long j10) {
            this.timeNow = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public final boolean m9905g1() {
        return f8494m.get(this) != 0;
    }

    @Override // p159P8.AbstractC1733X
    /* JADX INFO: renamed from: Q0 */
    public long mo9897Q0() {
        a aVarM11923e;
        if (super.mo9897Q0() == 0) {
            return 0L;
        }
        Object obj = f8492k.get(this);
        if (obj != null) {
            if (!(obj instanceof LockFreeTaskQueue2)) {
                if (obj == C1739b0.f8500b) {
                    return LocationRequestCompat.PASSIVE_INTERVAL;
                }
                return 0L;
            }
            if (!((LockFreeTaskQueue2) obj).m12002g()) {
                return 0L;
            }
        }
        b bVar = (b) f8493l.get(this);
        if (bVar == null || (aVarM11923e = bVar.m11923e()) == null) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        long j10 = aVarM11923e.nanoTime;
        AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
        return _Ranges.m40820d(j10 - (abstractTimeSourceM9943a != null ? abstractTimeSourceM9943a.m9933a() : System.nanoTime()), 0L);
    }

    @Override // p159P8.AbstractC1733X
    /* JADX INFO: renamed from: V0 */
    public long mo9901V0() {
        a aVarM11926h;
        if (m9902W0()) {
            return 0L;
        }
        b bVar = (b) f8493l.get(this);
        if (bVar != null && !bVar.m11922d()) {
            AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
            long jM9933a = abstractTimeSourceM9943a != null ? abstractTimeSourceM9943a.m9933a() : System.nanoTime();
            do {
                synchronized (bVar) {
                    a aVarM11920b = bVar.m11920b();
                    aVarM11926h = null;
                    if (aVarM11920b != null) {
                        a aVar = aVarM11920b;
                        if (aVar.m9922l(jM9933a) && m9908f1(aVar)) {
                            aVarM11926h = bVar.m11926h(0);
                        }
                    }
                }
            } while (aVarM11926h != null);
        }
        Runnable runnableM9907d1 = m9907d1();
        if (runnableM9907d1 == null) {
            return mo9897Q0();
        }
        runnableM9907d1.run();
        return 0L;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m9906c1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8492k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (C3056a.m14866a(f8492k, this, null, C1739b0.f8500b)) {
                    return;
                }
            } else if (obj instanceof LockFreeTaskQueue2) {
                ((LockFreeTaskQueue2) obj).m11999d();
                return;
            } else {
                if (obj == C1739b0.f8500b) {
                    return;
                }
                LockFreeTaskQueue2 lockFreeTaskQueue2 = new LockFreeTaskQueue2(8, true);
                Intrinsics3.m34265e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                lockFreeTaskQueue2.m11996a((Runnable) obj);
                if (C3056a.m14866a(f8492k, this, obj, lockFreeTaskQueue2)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final Runnable m9907d1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8492k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof LockFreeTaskQueue2) {
                Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) obj;
                Object objM12005j = lockFreeTaskQueue2.m12005j();
                if (objM12005j != LockFreeTaskQueue2.f10539h) {
                    return (Runnable) objM12005j;
                }
                C3056a.m14866a(f8492k, this, obj, lockFreeTaskQueue2.m12004i());
            } else {
                if (obj == C1739b0.f8500b) {
                    return null;
                }
                if (C3056a.m14866a(f8492k, this, obj, null)) {
                    Intrinsics3.m34265e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    @Override // p159P8.CoroutineDispatcher
    public final void dispatch(CoroutineContext4 context, Runnable block) {
        mo9860e1(block);
    }

    /* JADX INFO: renamed from: e1 */
    public void mo9860e1(Runnable task) {
        if (m9908f1(task)) {
            m9923a1();
        } else {
            DefaultExecutor.f8473n.mo9860e1(task);
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final boolean m9908f1(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8492k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m9905g1()) {
                return false;
            }
            if (obj == null) {
                if (C3056a.m14866a(f8492k, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof LockFreeTaskQueue2) {
                Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) obj;
                int iM11996a = lockFreeTaskQueue2.m11996a(task);
                if (iM11996a == 0) {
                    return true;
                }
                if (iM11996a == 1) {
                    C3056a.m14866a(f8492k, this, obj, lockFreeTaskQueue2.m12004i());
                } else if (iM11996a == 2) {
                    return false;
                }
            } else {
                if (obj == C1739b0.f8500b) {
                    return false;
                }
                LockFreeTaskQueue2 lockFreeTaskQueue3 = new LockFreeTaskQueue2(8, true);
                Intrinsics3.m34265e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                lockFreeTaskQueue3.m11996a((Runnable) obj);
                lockFreeTaskQueue3.m11996a(task);
                if (C3056a.m14866a(f8492k, this, obj, lockFreeTaskQueue3)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h1 */
    public boolean m9909h1() {
        if (!m9900U0()) {
            return false;
        }
        b bVar = (b) f8493l.get(this);
        if (bVar != null && !bVar.m11922d()) {
            return false;
        }
        Object obj = f8492k.get(this);
        if (obj != null) {
            if (obj instanceof LockFreeTaskQueue2) {
                return ((LockFreeTaskQueue2) obj).m12002g();
            }
            if (obj != C1739b0.f8500b) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m9910i1() {
        a aVarM11927i;
        AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
        long jM9933a = abstractTimeSourceM9943a != null ? abstractTimeSourceM9943a.m9933a() : System.nanoTime();
        while (true) {
            b bVar = (b) f8493l.get(this);
            if (bVar == null || (aVarM11927i = bVar.m11927i()) == null) {
                return;
            } else {
                mo9859Z0(jM9933a, aVarM11927i);
            }
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m9911j1() {
        f8492k.set(this, null);
        f8493l.set(this, null);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m9912k1(long now, a delayedTask) {
        int iM9913l1 = m9913l1(now, delayedTask);
        if (iM9913l1 == 0) {
            if (m9915n1(delayedTask)) {
                m9923a1();
            }
        } else if (iM9913l1 == 1) {
            mo9859Z0(now, delayedTask);
        } else if (iM9913l1 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    /* JADX INFO: renamed from: l1 */
    public final int m9913l1(long now, a delayedTask) {
        if (m9905g1()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8493l;
        b bVar = (b) atomicReferenceFieldUpdater.get(this);
        if (bVar == null) {
            C3056a.m14866a(atomicReferenceFieldUpdater, this, null, new b(now));
            Object obj = atomicReferenceFieldUpdater.get(this);
            Intrinsics3.m34264d(obj);
            bVar = (b) obj;
        }
        return delayedTask.m9921k(now, bVar, this);
    }

    /* JADX INFO: renamed from: m1 */
    public final void m9914m1(boolean z9) {
        f8494m.set(this, z9 ? 1 : 0);
    }

    /* JADX INFO: renamed from: n1 */
    public final boolean m9915n1(a task) {
        b bVar = (b) f8493l.get(this);
        return (bVar != null ? bVar.m11923e() : null) == task;
    }

    @Override // p159P8.AbstractC1733X
    public void shutdown() {
        C1713I0.f8469a.m9850c();
        m9914m1(true);
        m9906c1();
        while (mo9901V0() <= 0) {
        }
        m9910i1();
    }
}
