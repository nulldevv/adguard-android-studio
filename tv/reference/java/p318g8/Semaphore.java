package p318g8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p215X7.CancellableContinuation2;
import p215X7.Waiter2;
import p233Z7.C1976i;
import p267c8.ConcurrentLinkedList;
import p267c8.ConcurrentLinkedList2;
import p267c8.ConcurrentLinkedList3;
import p308f8.Select2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g8.d, reason: use source file name */
/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\tJ\u0013\u0010\u0018\u001a\u00020\u0007*\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0012R\u000b\u0010$\u001a\u00020#8\u0002X\u0082\u0004R\u000b\u0010&\u001a\u00020%8\u0002X\u0082\u0004R\u000b\u0010'\u001a\u00020%8\u0002X\u0082\u0004R\u0011\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004R\u0011\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¨\u0006,"}, m19802d2 = {"Lg8/d;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "LX7/l;", "Lm6/E;", "waiter", "c", "(LX7/l;)V", "h", "()V", "f", "()I", "e", "LX7/M0;", DateTokenConverter.CONVERTER_KEY, "(LX7/M0;)Z", "k", "j", "(Ljava/lang/Object;)Z", "a", "I", "Lkotlin/Function1;", "", "b", "Lkotlin/jvm/functions/Function1;", "onCancellationRelease", "g", "availablePermits", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "enqIdx", "Lkotlinx/atomicfu/AtomicRef;", "Lg8/f;", "head", "tail", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class Semaphore {

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater f13608c = AtomicReferenceFieldUpdater.newUpdater(Semaphore.class, Object.class, "head");

    /* JADX INFO: renamed from: d */
    public static final AtomicLongFieldUpdater f13609d = AtomicLongFieldUpdater.newUpdater(Semaphore.class, "deqIdx");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f13610e = AtomicReferenceFieldUpdater.newUpdater(Semaphore.class, Object.class, "tail");

    /* JADX INFO: renamed from: f */
    public static final AtomicLongFieldUpdater f13611f = AtomicLongFieldUpdater.newUpdater(Semaphore.class, "enqIdx");

    /* JADX INFO: renamed from: g */
    public static final AtomicIntegerFieldUpdater f13612g = AtomicIntegerFieldUpdater.newUpdater(Semaphore.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int permits;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<Throwable, Unit> onCancellationRelease;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    /* JADX INFO: renamed from: g8.d$a */
    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Long, Semaphore3, Semaphore3> {

        /* JADX INFO: renamed from: e */
        public static final a f13615e = new a();

        public a() {
            super(2, Semaphore2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Semaphore3 mo26418invoke(Long l9, Semaphore3 semaphore3) {
            return m15237t(l9.longValue(), semaphore3);
        }

        /* JADX INFO: renamed from: t */
        public final Semaphore3 m15237t(long j9, Semaphore3 semaphore3) {
            return Semaphore2.m15246h(j9, semaphore3);
        }
    }

    /* JADX INFO: renamed from: g8.d$b */
    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "<anonymous parameter 0>", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<Throwable, Unit> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            Semaphore.this.m15233h();
        }
    }

    /* JADX INFO: renamed from: g8.d$c */
    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Long, Semaphore3, Semaphore3> {

        /* JADX INFO: renamed from: e */
        public static final c f13617e = new c();

        public c() {
            super(2, Semaphore2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Semaphore3 mo26418invoke(Long l9, Semaphore3 semaphore3) {
            return m15238t(l9.longValue(), semaphore3);
        }

        /* JADX INFO: renamed from: t */
        public final Semaphore3 m15238t(long j9, Semaphore3 semaphore3) {
            return Semaphore2.m15246h(j9, semaphore3);
        }
    }

    public Semaphore(int i9, int i10) {
        this.permits = i9;
        if (i9 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i9).toString());
        }
        if (i10 < 0 || i10 > i9) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i9).toString());
        }
        Semaphore3 semaphore3 = new Semaphore3(0L, null, 2);
        this.head = semaphore3;
        this.tail = semaphore3;
        this._availablePermits = i9 - i10;
        this.onCancellationRelease = new b();
    }

    /* JADX INFO: renamed from: c */
    public final void m15228c(CancellableContinuation2<? super Unit> waiter) {
        while (m15231f() <= 0) {
            Intrinsics.m19857d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m15229d((Waiter2) waiter)) {
                return;
            }
        }
        waiter.mo7952h(Unit.f18551a, this.onCancellationRelease);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m15229d(Waiter2 waiter) {
        Object objM10362c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13610e;
        Semaphore3 semaphore3 = (Semaphore3) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f13611f.getAndIncrement(this);
        a aVar = a.f13615e;
        long j9 = andIncrement / ((long) Semaphore2.f13623f);
        loop0: while (true) {
            objM10362c = ConcurrentLinkedList3.m10362c(semaphore3, j9, aVar);
            if (!ConcurrentLinkedList2.m10316c(objM10362c)) {
                ConcurrentLinkedList concurrentLinkedListM10315b = ConcurrentLinkedList2.m10315b(objM10362c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM10315b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM10315b.m10313q()) {
                        break;
                    }
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM10315b)) {
                        if (!concurrentLinkedList.m10311m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m10372k();
                        break loop0;
                    }
                    if (concurrentLinkedListM10315b.m10311m()) {
                        concurrentLinkedListM10315b.m10372k();
                    }
                }
            } else {
                break;
            }
        }
        Semaphore3 semaphore4 = (Semaphore3) ConcurrentLinkedList2.m10315b(objM10362c);
        int i9 = (int) (andIncrement % ((long) Semaphore2.f13623f));
        if (C1976i.m8632a(semaphore4.getF13624l(), i9, null, waiter)) {
            waiter.mo7858d(semaphore4, i9);
            return true;
        }
        if (!C1976i.m8632a(semaphore4.getF13624l(), i9, Semaphore2.f13619b, Semaphore2.f13620c)) {
            return false;
        }
        if (waiter instanceof CancellableContinuation2) {
            Intrinsics.m19857d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((CancellableContinuation2) waiter).mo7952h(Unit.f18551a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof Select2)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((Select2) waiter).mo14977b(Unit.f18551a);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m15230e() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        int i10;
        do {
            atomicIntegerFieldUpdater = f13612g;
            i9 = atomicIntegerFieldUpdater.get(this);
            i10 = this.permits;
            if (i9 <= i10) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, i10));
    }

    /* JADX INFO: renamed from: f */
    public final int m15231f() {
        int andDecrement;
        do {
            andDecrement = f13612g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: renamed from: g */
    public int m15232g() {
        return Math.max(f13612g.get(this), 0);
    }

    /* JADX INFO: renamed from: h */
    public void m15233h() {
        do {
            int andIncrement = f13612g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                m15230e();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m15236k());
    }

    /* JADX INFO: renamed from: i */
    public boolean m15234i() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13612g;
            int i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 > this.permits) {
                m15230e();
            } else {
                if (i9 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i9, i9 - 1)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m15235j(Object obj) {
        if (!(obj instanceof CancellableContinuation2)) {
            if (obj instanceof Select2) {
                return ((Select2) obj).mo14976a(this, Unit.f18551a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        CancellableContinuation2 cancellableContinuation2 = (CancellableContinuation2) obj;
        Object objMo7951c = cancellableContinuation2.mo7951c(Unit.f18551a, null, this.onCancellationRelease);
        if (objMo7951c == null) {
            return false;
        }
        cancellableContinuation2.mo7954p(objMo7951c);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m15236k() {
        Object objM10362c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13608c;
        Semaphore3 semaphore3 = (Semaphore3) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f13609d.getAndIncrement(this);
        long j9 = andIncrement / ((long) Semaphore2.f13623f);
        c cVar = c.f13617e;
        loop0: while (true) {
            objM10362c = ConcurrentLinkedList3.m10362c(semaphore3, j9, cVar);
            if (ConcurrentLinkedList2.m10316c(objM10362c)) {
                break;
            }
            ConcurrentLinkedList concurrentLinkedListM10315b = ConcurrentLinkedList2.m10315b(objM10362c);
            while (true) {
                ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                if (concurrentLinkedList.id >= concurrentLinkedListM10315b.id) {
                    break loop0;
                }
                if (!concurrentLinkedListM10315b.m10313q()) {
                    break;
                }
                if (C2335a.m9216a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM10315b)) {
                    if (!concurrentLinkedList.m10311m()) {
                        break loop0;
                    }
                    concurrentLinkedList.m10372k();
                    break loop0;
                }
                if (concurrentLinkedListM10315b.m10311m()) {
                    concurrentLinkedListM10315b.m10372k();
                }
            }
        }
        Semaphore3 semaphore4 = (Semaphore3) ConcurrentLinkedList2.m10315b(objM10362c);
        semaphore4.m10364b();
        if (semaphore4.id > j9) {
            return false;
        }
        int i9 = (int) (andIncrement % ((long) Semaphore2.f13623f));
        Object andSet = semaphore4.getF13624l().getAndSet(i9, Semaphore2.f13619b);
        if (andSet != null) {
            if (andSet == Semaphore2.f13622e) {
                return false;
            }
            return m15235j(andSet);
        }
        int i10 = Semaphore2.f13618a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (semaphore4.getF13624l().get(i9) == Semaphore2.f13620c) {
                return true;
            }
        }
        return !C1976i.m8632a(semaphore4.getF13624l(), i9, Semaphore2.f13619b, Semaphore2.f13621d);
    }
}
