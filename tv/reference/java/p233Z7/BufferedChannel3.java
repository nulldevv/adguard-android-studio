package p233Z7;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p215X7.Waiter2;
import p267c8.ConcurrentLinkedList;
import p267c8.OnUndeliveredElement2;
import p376m6.Unit;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Z7.j, reason: use source file name */
/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0012J!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b+\u0010\u0010R\u001c\u0010.\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0016048\u0002X\u0082\u0004¨\u00066"}, m19802d2 = {"LZ7/j;", "E", "Lc8/C;", "", "id", "prev", "LZ7/b;", "channel", "", "pointers", "<init>", "(JLZ7/j;LZ7/b;I)V", "index", "element", "Lm6/E;", "B", "(ILjava/lang/Object;)V", "v", "(I)Ljava/lang/Object;", "y", "s", "(I)V", "", "w", "value", "A", "from", "to", "", "r", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "t", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "o", "(ILjava/lang/Throwable;Lr6/g;)V", "receiver", "x", "(IZ)V", "z", "l", "LZ7/b;", "_channel", "u", "()LZ7/b;", "n", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "data", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class BufferedChannel3<E> extends ConcurrentLinkedList<BufferedChannel3<E>> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final BufferedChannel<E> _channel;

    /* JADX INFO: renamed from: m */
    public final AtomicReferenceArray f6920m;

    public BufferedChannel3(long j9, BufferedChannel3<E> bufferedChannel3, BufferedChannel<E> bufferedChannel, int i9) {
        super(j9, bufferedChannel3, i9);
        this._channel = bufferedChannel;
        this.f6920m = new AtomicReferenceArray(BufferedChannel2.f6892b * 2);
    }

    /* JADX INFO: renamed from: A */
    public final void m8633A(int index, Object value) {
        this.f6920m.set((index * 2) + 1, value);
    }

    /* JADX INFO: renamed from: B */
    public final void m8634B(int index, E element) {
        m8645z(index, element);
    }

    @Override // p267c8.ConcurrentLinkedList
    /* JADX INFO: renamed from: n */
    public int mo8635n() {
        return BufferedChannel2.f6892b;
    }

    @Override // p267c8.ConcurrentLinkedList
    /* JADX INFO: renamed from: o */
    public void mo8636o(int index, Throwable cause, CoroutineContext4 context) {
        Function1<E, Unit> function1;
        Function1<E, Unit> function2;
        int i9 = BufferedChannel2.f6892b;
        boolean z9 = index >= i9;
        if (z9) {
            index -= i9;
        }
        E eM8641v = m8641v(index);
        while (true) {
            Object objM8642w = m8642w(index);
            if ((objM8642w instanceof Waiter2) || (objM8642w instanceof WaiterEB)) {
                if (m8637r(index, objM8642w, z9 ? BufferedChannel2.f6900j : BufferedChannel2.f6901k)) {
                    m8638s(index);
                    m8643x(index, !z9);
                    if (!z9 || (function1 = m8640u().onUndeliveredElement) == null) {
                        return;
                    }
                    OnUndeliveredElement2.m10442b(function1, eM8641v, context);
                    return;
                }
            } else {
                if (objM8642w == BufferedChannel2.f6900j || objM8642w == BufferedChannel2.f6901k) {
                    break;
                }
                if (objM8642w != BufferedChannel2.f6897g && objM8642w != BufferedChannel2.f6896f) {
                    if (objM8642w == BufferedChannel2.f6899i || objM8642w == BufferedChannel2.f6894d || objM8642w == BufferedChannel2.m8611z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM8642w).toString());
                }
            }
        }
        m8638s(index);
        if (!z9 || (function2 = m8640u().onUndeliveredElement) == null) {
            return;
        }
        OnUndeliveredElement2.m10442b(function2, eM8641v, context);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m8637r(int index, Object from, Object to) {
        return C1976i.m8632a(this.f6920m, (index * 2) + 1, from, to);
    }

    /* JADX INFO: renamed from: s */
    public final void m8638s(int index) {
        m8645z(index, null);
    }

    /* JADX INFO: renamed from: t */
    public final Object m8639t(int index, Object update) {
        return this.f6920m.getAndSet((index * 2) + 1, update);
    }

    /* JADX INFO: renamed from: u */
    public final BufferedChannel<E> m8640u() {
        BufferedChannel<E> bufferedChannel = this._channel;
        Intrinsics.m19856c(bufferedChannel);
        return bufferedChannel;
    }

    /* JADX INFO: renamed from: v */
    public final E m8641v(int index) {
        return (E) this.f6920m.get(index * 2);
    }

    /* JADX INFO: renamed from: w */
    public final Object m8642w(int index) {
        return this.f6920m.get((index * 2) + 1);
    }

    /* JADX INFO: renamed from: x */
    public final void m8643x(int index, boolean receiver) {
        if (receiver) {
            m8640u().m8521I0((this.id * ((long) BufferedChannel2.f6892b)) + ((long) index));
        }
        m10312p();
    }

    /* JADX INFO: renamed from: y */
    public final E m8644y(int index) {
        E eM8641v = m8641v(index);
        m8638s(index);
        return eM8641v;
    }

    /* JADX INFO: renamed from: z */
    public final void m8645z(int index, Object value) {
        this.f6920m.lazySet(index * 2, value);
    }
}
