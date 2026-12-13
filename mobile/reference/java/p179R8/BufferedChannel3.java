package p179R8;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p159P8.Waiter2;
import p209U8.ConcurrentLinkedList;
import p209U8.OnUndeliveredElement2;
import p323e7.Unit;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R8.j, reason: use source file name */
/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0012J!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b+\u0010\u0010R\u001c\u0010.\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0016048\u0002X\u0082\u0004¨\u00066"}, m34209d2 = {"LR8/j;", "E", "LU8/C;", "", "id", "prev", "LR8/b;", "channel", "", "pointers", "<init>", "(JLR8/j;LR8/b;I)V", "index", "element", "Le7/E;", "B", "(ILjava/lang/Object;)V", "v", "(I)Ljava/lang/Object;", "y", "s", "(I)V", "", "w", "value", "A", "from", "to", "", "r", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "t", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "o", "(ILjava/lang/Throwable;Lj7/g;)V", "receiver", "x", "(IZ)V", "z", "l", "LR8/b;", "_channel", "u", "()LR8/b;", "n", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "data", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class BufferedChannel3<E> extends ConcurrentLinkedList<BufferedChannel3<E>> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final BufferedChannel<E> _channel;

    /* JADX INFO: renamed from: m */
    public final AtomicReferenceArray f8953m;

    public BufferedChannel3(long j10, BufferedChannel3<E> bufferedChannel3, BufferedChannel<E> bufferedChannel, int i10) {
        super(j10, bufferedChannel3, i10);
        this._channel = bufferedChannel;
        this.f8953m = new AtomicReferenceArray(BufferedChannel2.f8925b * 2);
    }

    /* JADX INFO: renamed from: A */
    public final void m10520A(int index, Object value) {
        this.f8953m.set((index * 2) + 1, value);
    }

    /* JADX INFO: renamed from: B */
    public final void m10521B(int index, E element) {
        m10532z(index, element);
    }

    @Override // p209U8.ConcurrentLinkedList
    /* JADX INFO: renamed from: n */
    public int mo10522n() {
        return BufferedChannel2.f8925b;
    }

    @Override // p209U8.ConcurrentLinkedList
    /* JADX INFO: renamed from: o */
    public void mo10523o(int index, Throwable cause, CoroutineContext4 context) {
        Function1<E, Unit> function1;
        Function1<E, Unit> function2;
        int i10 = BufferedChannel2.f8925b;
        boolean z9 = index >= i10;
        if (z9) {
            index -= i10;
        }
        E eM10528v = m10528v(index);
        while (true) {
            Object objM10529w = m10529w(index);
            if ((objM10529w instanceof Waiter2) || (objM10529w instanceof WaiterEB)) {
                if (m10524r(index, objM10529w, z9 ? BufferedChannel2.f8933j : BufferedChannel2.f8934k)) {
                    m10525s(index);
                    m10530x(index, !z9);
                    if (!z9 || (function1 = m10527u().onUndeliveredElement) == null) {
                        return;
                    }
                    OnUndeliveredElement2.m12020b(function1, eM10528v, context);
                    return;
                }
            } else {
                if (objM10529w == BufferedChannel2.f8933j || objM10529w == BufferedChannel2.f8934k) {
                    break;
                }
                if (objM10529w != BufferedChannel2.f8930g && objM10529w != BufferedChannel2.f8929f) {
                    if (objM10529w == BufferedChannel2.f8932i || objM10529w == BufferedChannel2.f8927d || objM10529w == BufferedChannel2.m10498z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM10529w).toString());
                }
            }
        }
        m10525s(index);
        if (!z9 || (function2 = m10527u().onUndeliveredElement) == null) {
            return;
        }
        OnUndeliveredElement2.m12020b(function2, eM10528v, context);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m10524r(int index, Object from, Object to) {
        return C1912i.m10519a(this.f8953m, (index * 2) + 1, from, to);
    }

    /* JADX INFO: renamed from: s */
    public final void m10525s(int index) {
        m10532z(index, null);
    }

    /* JADX INFO: renamed from: t */
    public final Object m10526t(int index, Object update) {
        return this.f8953m.getAndSet((index * 2) + 1, update);
    }

    /* JADX INFO: renamed from: u */
    public final BufferedChannel<E> m10527u() {
        BufferedChannel<E> bufferedChannel = this._channel;
        Intrinsics3.m34264d(bufferedChannel);
        return bufferedChannel;
    }

    /* JADX INFO: renamed from: v */
    public final E m10528v(int index) {
        return (E) this.f8953m.get(index * 2);
    }

    /* JADX INFO: renamed from: w */
    public final Object m10529w(int index) {
        return this.f8953m.get((index * 2) + 1);
    }

    /* JADX INFO: renamed from: x */
    public final void m10530x(int index, boolean receiver) {
        if (receiver) {
            m10527u().m10408I0((this.id * ((long) BufferedChannel2.f8925b)) + ((long) index));
        }
        m11890p();
    }

    /* JADX INFO: renamed from: y */
    public final E m10531y(int index) {
        E eM10528v = m10528v(index);
        m10525s(index);
        return eM10528v;
    }

    /* JADX INFO: renamed from: z */
    public final void m10532z(int index, Object value) {
        this.f8953m.lazySet(index * 2, value);
    }
}
