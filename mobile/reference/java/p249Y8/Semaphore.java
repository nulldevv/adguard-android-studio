package p249Y8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p159P8.CancellableContinuation2;
import p159P8.Waiter2;
import p179R8.C1912i;
import p209U8.ConcurrentLinkedList;
import p209U8.ConcurrentLinkedList2;
import p209U8.ConcurrentLinkedList3;
import p239X8.Select2;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Y8.d, reason: use source file name */
/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\tJ\u0013\u0010\u0018\u001a\u00020\u0007*\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0012R\u000b\u0010$\u001a\u00020#8\u0002X\u0082\u0004R\u000b\u0010&\u001a\u00020%8\u0002X\u0082\u0004R\u000b\u0010'\u001a\u00020%8\u0002X\u0082\u0004R\u0011\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004R\u0011\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¨\u0006,"}, m34209d2 = {"LY8/d;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "LP8/l;", "Le7/E;", "waiter", "c", "(LP8/l;)V", "h", "()V", "f", "()I", "e", "LP8/M0;", DateTokenConverter.CONVERTER_KEY, "(LP8/M0;)Z", "k", "j", "(Ljava/lang/Object;)Z", "a", "I", "Lkotlin/Function1;", "", "b", "Lkotlin/jvm/functions/Function1;", "onCancellationRelease", "g", "availablePermits", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "enqIdx", "Lkotlinx/atomicfu/AtomicRef;", "LY8/f;", "head", "tail", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class Semaphore {

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater f12518c = AtomicReferenceFieldUpdater.newUpdater(Semaphore.class, Object.class, "head");

    /* JADX INFO: renamed from: d */
    public static final AtomicLongFieldUpdater f12519d = AtomicLongFieldUpdater.newUpdater(Semaphore.class, "deqIdx");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f12520e = AtomicReferenceFieldUpdater.newUpdater(Semaphore.class, Object.class, "tail");

    /* JADX INFO: renamed from: f */
    public static final AtomicLongFieldUpdater f12521f = AtomicLongFieldUpdater.newUpdater(Semaphore.class, "enqIdx");

    /* JADX INFO: renamed from: g */
    public static final AtomicIntegerFieldUpdater f12522g = AtomicIntegerFieldUpdater.newUpdater(Semaphore.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int permits;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<Throwable, Unit> onCancellationRelease;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    /* JADX INFO: renamed from: Y8.d$a */
    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Long, Semaphore3, Semaphore3> {

        /* JADX INFO: renamed from: e */
        public static final a f12525e = new a();

        public a() {
            super(2, Semaphore2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: b */
        public final Semaphore3 m13933b(long j10, Semaphore3 semaphore3) {
            return Semaphore2.m13942h(j10, semaphore3);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Semaphore3 mo40893invoke(Long l10, Semaphore3 semaphore3) {
            return m13933b(l10.longValue(), semaphore3);
        }
    }

    /* JADX INFO: renamed from: Y8.d$b */
    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<Throwable, Unit> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            Semaphore.this.m13929h();
        }
    }

    /* JADX INFO: renamed from: Y8.d$c */
    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Long, Semaphore3, Semaphore3> {

        /* JADX INFO: renamed from: e */
        public static final c f12527e = new c();

        public c() {
            super(2, Semaphore2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: b */
        public final Semaphore3 m13934b(long j10, Semaphore3 semaphore3) {
            return Semaphore2.m13942h(j10, semaphore3);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Semaphore3 mo40893invoke(Long l10, Semaphore3 semaphore3) {
            return m13934b(l10.longValue(), semaphore3);
        }
    }

    public Semaphore(int i10, int i11) {
        this.permits = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        Semaphore3 semaphore3 = new Semaphore3(0L, null, 2);
        this.head = semaphore3;
        this.tail = semaphore3;
        this._availablePermits = i10 - i11;
        this.onCancellationRelease = new b();
    }

    /* JADX INFO: renamed from: c */
    public final void m13924c(CancellableContinuation2<? super Unit> waiter) {
        while (m13927f() <= 0) {
            Intrinsics3.m34265e(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m13925d((Waiter2) waiter)) {
                return;
            }
        }
        waiter.mo9963h(Unit.f31232a, this.onCancellationRelease);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m13925d(Waiter2 waiter) {
        Object objM11940c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12520e;
        Semaphore3 semaphore3 = (Semaphore3) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f12521f.getAndIncrement(this);
        a aVar = a.f12525e;
        long j10 = andIncrement / ((long) Semaphore2.f12533f);
        loop0: while (true) {
            objM11940c = ConcurrentLinkedList3.m11940c(semaphore3, j10, aVar);
            if (!ConcurrentLinkedList2.m11894c(objM11940c)) {
                ConcurrentLinkedList concurrentLinkedListM11893b = ConcurrentLinkedList2.m11893b(objM11940c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM11893b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM11893b.m11891q()) {
                        break;
                    }
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM11893b)) {
                        if (!concurrentLinkedList.m11889m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m11950k();
                        break loop0;
                    }
                    if (concurrentLinkedListM11893b.m11889m()) {
                        concurrentLinkedListM11893b.m11950k();
                    }
                }
            } else {
                break;
            }
        }
        Semaphore3 semaphore4 = (Semaphore3) ConcurrentLinkedList2.m11893b(objM11940c);
        int i10 = (int) (andIncrement % ((long) Semaphore2.f12533f));
        if (C1912i.m10519a(semaphore4.getF12534l(), i10, null, waiter)) {
            waiter.mo9869b(semaphore4, i10);
            return true;
        }
        if (!C1912i.m10519a(semaphore4.getF12534l(), i10, Semaphore2.f12529b, Semaphore2.f12530c)) {
            return false;
        }
        if (waiter instanceof CancellableContinuation2) {
            Intrinsics3.m34265e(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((CancellableContinuation2) waiter).mo9963h(Unit.f31232a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof Select2)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((Select2) waiter).mo13618c(Unit.f31232a);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m13926e() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        int i11;
        do {
            atomicIntegerFieldUpdater = f12522g;
            i10 = atomicIntegerFieldUpdater.get(this);
            i11 = this.permits;
            if (i10 <= i11) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
    }

    /* JADX INFO: renamed from: f */
    public final int m13927f() {
        int andDecrement;
        do {
            andDecrement = f12522g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: renamed from: g */
    public int m13928g() {
        return Math.max(f12522g.get(this), 0);
    }

    /* JADX INFO: renamed from: h */
    public void m13929h() {
        do {
            int andIncrement = f12522g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                m13926e();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m13932k());
    }

    /* JADX INFO: renamed from: i */
    public boolean m13930i() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12522g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 > this.permits) {
                m13926e();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13931j(Object obj) {
        if (!(obj instanceof CancellableContinuation2)) {
            if (obj instanceof Select2) {
                return ((Select2) obj).mo13617a(this, Unit.f31232a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        CancellableContinuation2 cancellableContinuation2 = (CancellableContinuation2) obj;
        Object objMo9962e = cancellableContinuation2.mo9962e(Unit.f31232a, null, this.onCancellationRelease);
        if (objMo9962e == null) {
            return false;
        }
        cancellableContinuation2.mo9965o(objMo9962e);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m13932k() {
        Object objM11940c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12518c;
        Semaphore3 semaphore3 = (Semaphore3) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f12519d.getAndIncrement(this);
        long j10 = andIncrement / ((long) Semaphore2.f12533f);
        c cVar = c.f12527e;
        loop0: while (true) {
            objM11940c = ConcurrentLinkedList3.m11940c(semaphore3, j10, cVar);
            if (ConcurrentLinkedList2.m11894c(objM11940c)) {
                break;
            }
            ConcurrentLinkedList concurrentLinkedListM11893b = ConcurrentLinkedList2.m11893b(objM11940c);
            while (true) {
                ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                if (concurrentLinkedList.id >= concurrentLinkedListM11893b.id) {
                    break loop0;
                }
                if (!concurrentLinkedListM11893b.m11891q()) {
                    break;
                }
                if (C3056a.m14866a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM11893b)) {
                    if (!concurrentLinkedList.m11889m()) {
                        break loop0;
                    }
                    concurrentLinkedList.m11950k();
                    break loop0;
                }
                if (concurrentLinkedListM11893b.m11889m()) {
                    concurrentLinkedListM11893b.m11950k();
                }
            }
        }
        Semaphore3 semaphore4 = (Semaphore3) ConcurrentLinkedList2.m11893b(objM11940c);
        semaphore4.m11942b();
        if (semaphore4.id > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) Semaphore2.f12533f));
        Object andSet = semaphore4.getF12534l().getAndSet(i10, Semaphore2.f12529b);
        if (andSet != null) {
            if (andSet == Semaphore2.f12532e) {
                return false;
            }
            return m13931j(andSet);
        }
        int i11 = Semaphore2.f12528a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (semaphore4.getF12534l().get(i10) == Semaphore2.f12530c) {
                return true;
            }
        }
        return !C1912i.m10519a(semaphore4.getF12534l(), i10, Semaphore2.f12529b, Semaphore2.f12531d);
    }
}
