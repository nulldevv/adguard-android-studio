package p209U8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: U8.s, reason: use source file name */
/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002\f B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00132\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00132\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u00132\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u00132\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010#\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\nR\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010'R%\u0010*\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00130)8\u0002X\u0082\u0004R\u000b\u0010,\u001a\u00020+8\u0002X\u0082\u0004R\u0013\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010-8\u0002X\u0082\u0004¨\u0006/"}, m34209d2 = {"LU8/s;", "", "E", "", "capacity", "", "singleConsumer", "<init>", "(IZ)V", DateTokenConverter.CONVERTER_KEY, "()Z", "element", "a", "(Ljava/lang/Object;)I", "j", "()Ljava/lang/Object;", IntegerTokenConverter.CONVERTER_KEY, "()LU8/s;", "index", "Lkotlinx/coroutines/internal/Core;", "e", "(ILjava/lang/Object;)LU8/s;", "oldHead", "newHead", "k", "(II)LU8/s;", "", "h", "()J", "state", "c", "(J)LU8/s;", "b", "I", "Z", "mask", "g", "isEmpty", "f", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "_next", "Lkotlinx/atomicfu/AtomicLong;", "_state", "Lkotlinx/atomicfu/AtomicArray;", "array", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class LockFreeTaskQueue2<E> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final AtomicReferenceFieldUpdater f10537f = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue2.class, Object.class, "_next");

    /* JADX INFO: renamed from: g */
    public static final AtomicLongFieldUpdater f10538g = AtomicLongFieldUpdater.newUpdater(LockFreeTaskQueue2.class, "_state");

    /* JADX INFO: renamed from: h */
    public static final Symbol f10539h = new Symbol("REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean singleConsumer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int mask;

    /* JADX INFO: renamed from: d */
    public final AtomicReferenceArray f10543d;

    /* JADX INFO: renamed from: U8.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0011R\u0014\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0014\u0010#\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0011¨\u0006$"}, m34209d2 = {"LU8/s$a;", "", "<init>", "()V", "", "other", DateTokenConverter.CONVERTER_KEY, "(JJ)J", "", "newHead", "b", "(JI)J", "newTail", "c", "a", "(J)I", "ADD_CLOSED", "I", "ADD_FROZEN", "ADD_SUCCESS", "CAPACITY_BITS", "CLOSED_MASK", "J", "CLOSED_SHIFT", "FROZEN_MASK", "FROZEN_SHIFT", "HEAD_MASK", "HEAD_SHIFT", "INITIAL_CAPACITY", "MAX_CAPACITY_MASK", "MIN_ADD_SPIN_CAPACITY", "LU8/F;", "REMOVE_FROZEN", "LU8/F;", "TAIL_MASK", "TAIL_SHIFT", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final int m12007a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* JADX INFO: renamed from: b */
        public final long m12008b(long j10, int i10) {
            return m12010d(j10, 1073741823L) | ((long) i10);
        }

        /* JADX INFO: renamed from: c */
        public final long m12009c(long j10, int i10) {
            return m12010d(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        /* JADX INFO: renamed from: d */
        public final long m12010d(long j10, long j11) {
            return j10 & (~j11);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: U8.s$b */
    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LU8/s$b;", "", "", "index", "<init>", "(I)V", "a", "I", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int index;

        public b(int i10) {
            this.index = i10;
        }
    }

    public LockFreeTaskQueue2(int i10, boolean z9) {
        this.capacity = i10;
        this.singleConsumer = z9;
        int i11 = i10 - 1;
        this.mask = i11;
        this.f10543d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m11996a(E element) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10538g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return INSTANCE.m12007a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.mask;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.singleConsumer && this.f10543d.get(i11 & i12) != null) {
                int i13 = this.capacity;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            } else if (f10538g.compareAndSet(this, j10, INSTANCE.m12009c(j10, (i11 + 1) & 1073741823))) {
                this.f10543d.set(i11 & i12, element);
                LockFreeTaskQueue2<E> lockFreeTaskQueue2M12000e = this;
                while ((f10538g.get(lockFreeTaskQueue2M12000e) & 1152921504606846976L) != 0 && (lockFreeTaskQueue2M12000e = lockFreeTaskQueue2M12000e.m12004i().m12000e(i11, element)) != null) {
                }
                return 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final LockFreeTaskQueue2<E> m11997b(long state) {
        LockFreeTaskQueue2<E> lockFreeTaskQueue2 = new LockFreeTaskQueue2<>(this.capacity * 2, this.singleConsumer);
        int i10 = (int) (1073741823 & state);
        int i11 = (int) ((1152921503533105152L & state) >> 30);
        while (true) {
            int i12 = this.mask;
            if ((i10 & i12) == (i11 & i12)) {
                f10538g.set(lockFreeTaskQueue2, INSTANCE.m12010d(state, 1152921504606846976L));
                return lockFreeTaskQueue2;
            }
            Object bVar = this.f10543d.get(i12 & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            lockFreeTaskQueue2.f10543d.set(lockFreeTaskQueue2.mask & i10, bVar);
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final LockFreeTaskQueue2<E> m11998c(long state) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10537f;
        while (true) {
            LockFreeTaskQueue2<E> lockFreeTaskQueue2 = (LockFreeTaskQueue2) atomicReferenceFieldUpdater.get(this);
            if (lockFreeTaskQueue2 != null) {
                return lockFreeTaskQueue2;
            }
            C3056a.m14866a(f10537f, this, null, m11997b(state));
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11999d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10538g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j10 | 2305843009213693952L));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final LockFreeTaskQueue2<E> m12000e(int index, E element) {
        Object obj = this.f10543d.get(this.mask & index);
        if (!(obj instanceof b) || ((b) obj).index != index) {
            return null;
        }
        this.f10543d.set(index & this.mask, element);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final int m12001f() {
        long j10 = f10538g.get(this);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10))) & 1073741823;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12002g() {
        long j10 = f10538g.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    /* JADX INFO: renamed from: h */
    public final long m12003h() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10538g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = j10 | 1152921504606846976L;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    /* JADX INFO: renamed from: i */
    public final LockFreeTaskQueue2<E> m12004i() {
        return m11998c(m12003h());
    }

    /* JADX INFO: renamed from: j */
    public final Object m12005j() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10538g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f10539h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = this.mask;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i10 & i11)) {
                return null;
            }
            Object obj = this.f10543d.get(i11 & i10);
            if (obj == null) {
                if (this.singleConsumer) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i12 = (i10 + 1) & 1073741823;
                if (f10538g.compareAndSet(this, j10, INSTANCE.m12008b(j10, i12))) {
                    this.f10543d.set(this.mask & i10, null);
                    return obj;
                }
                if (this.singleConsumer) {
                    LockFreeTaskQueue2<E> lockFreeTaskQueue2M12006k = this;
                    do {
                        lockFreeTaskQueue2M12006k = lockFreeTaskQueue2M12006k.m12006k(i10, i12);
                    } while (lockFreeTaskQueue2M12006k != null);
                    return obj;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final LockFreeTaskQueue2<E> m12006k(int oldHead, int newHead) {
        long j10;
        int i10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10538g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i10 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return m12004i();
            }
        } while (!f10538g.compareAndSet(this, j10, INSTANCE.m12008b(j10, newHead)));
        this.f10543d.set(this.mask & i10, null);
        return null;
    }
}
