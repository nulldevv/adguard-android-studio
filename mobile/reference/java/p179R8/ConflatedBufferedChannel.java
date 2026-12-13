package p179R8;

import p159P8.Waiter2;
import p209U8.OnUndeliveredElement;
import p209U8.OnUndeliveredElement2;
import p323e7.C8050b;
import p323e7.Unit;
import p378j7.Continuation;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R8.o, reason: use source file name */
/* JADX INFO: compiled from: ConflatedBufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m34209d2 = {"LR8/o;", "E", "LR8/b;", "", "capacity", "LR8/a;", "onBufferOverflow", "Lkotlin/Function1;", "Le7/E;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILR8/a;Lkotlin/jvm/functions/Function1;)V", "element", "a", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "LR8/h;", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "isSendOp", "M0", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "K0", "L0", "t", "I", "u", "LR8/a;", "a0", "()Z", "isConflatedDropOldest", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class ConflatedBufferedChannel<E> extends BufferedChannel<E> {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int i10, BufferOverflow bufferOverflow, Function1<? super E, Unit> function1) {
        super(i10, function1);
        this.capacity = i10;
        this.onBufferOverflow = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.m34216b(BufferedChannel.class).mo2019o() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    /* JADX INFO: renamed from: J0 */
    public static /* synthetic */ <E> Object m10535J0(ConflatedBufferedChannel<E> conflatedBufferedChannel, E e10, Continuation<? super Unit> continuation) throws Throwable {
        OnUndeliveredElement onUndeliveredElementM12022d;
        Object objM10538M0 = conflatedBufferedChannel.m10538M0(e10, true);
        if (!(objM10538M0 instanceof Channel4.Closed)) {
            return Unit.f31232a;
        }
        Channel4.m10509e(objM10538M0);
        Function1<E, Unit> function1 = conflatedBufferedChannel.onUndeliveredElement;
        if (function1 == null || (onUndeliveredElementM12022d = OnUndeliveredElement2.m12022d(function1, e10, null, 2, null)) == null) {
            throw conflatedBufferedChannel.m10414P();
        }
        C8050b.m27653a(onUndeliveredElementM12022d, conflatedBufferedChannel.m10414P());
        throw onUndeliveredElementM12022d;
    }

    /* JADX INFO: renamed from: K0 */
    public final Object m10536K0(E element, boolean isSendOp) {
        Function1<E, Unit> function1;
        OnUndeliveredElement onUndeliveredElementM12022d;
        Object objMo10441l = super.mo10441l(element);
        if (Channel4.m10513i(objMo10441l) || Channel4.m10512h(objMo10441l)) {
            return objMo10441l;
        }
        if (!isSendOp || (function1 = this.onUndeliveredElement) == null || (onUndeliveredElementM12022d = OnUndeliveredElement2.m12022d(function1, element, null, 2, null)) == null) {
            return Channel4.INSTANCE.m10518c(Unit.f31232a);
        }
        throw onUndeliveredElementM12022d;
    }

    /* JADX INFO: renamed from: L0 */
    public final Object m10537L0(E element) {
        BufferedChannel3 bufferedChannel3;
        Object obj = BufferedChannel2.f8927d;
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) BufferedChannel.f8897o.get(this);
        while (true) {
            long andIncrement = BufferedChannel.f8893k.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM10423Z = m10423Z(andIncrement);
            int i10 = BufferedChannel2.f8925b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (bufferedChannel4.id != j11) {
                BufferedChannel3 bufferedChannel3M10409J = m10409J(j11, bufferedChannel4);
                if (bufferedChannel3M10409J != null) {
                    bufferedChannel3 = bufferedChannel3M10409J;
                } else if (zM10423Z) {
                    return Channel4.INSTANCE.m10516a(m10414P());
                }
            } else {
                bufferedChannel3 = bufferedChannel4;
            }
            int iM10400E0 = m10400E0(bufferedChannel3, i11, element, j10, obj, zM10423Z);
            if (iM10400E0 == 0) {
                bufferedChannel3.m11942b();
                return Channel4.INSTANCE.m10518c(Unit.f31232a);
            }
            if (iM10400E0 == 1) {
                return Channel4.INSTANCE.m10518c(Unit.f31232a);
            }
            if (iM10400E0 == 2) {
                if (zM10423Z) {
                    bufferedChannel3.m11890p();
                    return Channel4.INSTANCE.m10516a(m10414P());
                }
                Waiter2 waiter2 = obj instanceof Waiter2 ? (Waiter2) obj : null;
                if (waiter2 != null) {
                    m10446o0(waiter2, bufferedChannel3, i11);
                }
                m10401F((bufferedChannel3.id * ((long) i10)) + ((long) i11));
                return Channel4.INSTANCE.m10518c(Unit.f31232a);
            }
            if (iM10400E0 == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iM10400E0 == 4) {
                if (j10 < m10413O()) {
                    bufferedChannel3.m11942b();
                }
                return Channel4.INSTANCE.m10516a(m10414P());
            }
            if (iM10400E0 == 5) {
                bufferedChannel3.m11942b();
            }
            bufferedChannel4 = bufferedChannel3;
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final Object m10538M0(E element, boolean isSendOp) {
        return this.onBufferOverflow == BufferOverflow.DROP_LATEST ? m10536K0(element, isSendOp) : m10537L0(element);
    }

    @Override // p179R8.BufferedChannel, p179R8.Channel8
    /* JADX INFO: renamed from: a */
    public Object mo10424a(E e10, Continuation<? super Unit> continuation) {
        return m10535J0(this, e10, continuation);
    }

    @Override // p179R8.BufferedChannel
    /* JADX INFO: renamed from: a0 */
    public boolean mo10425a0() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    @Override // p179R8.BufferedChannel, p179R8.Channel8
    /* JADX INFO: renamed from: l */
    public Object mo10441l(E element) {
        return m10538M0(element, false);
    }
}
