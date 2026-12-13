package p233Z7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p215X7.Waiter2;
import p267c8.OnUndeliveredElement;
import p267c8.OnUndeliveredElement2;
import p376m6.C6618b;
import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z7.o, reason: use source file name */
/* JADX INFO: compiled from: ConflatedBufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m19802d2 = {"LZ7/o;", "E", "LZ7/b;", "", "capacity", "LZ7/a;", "onBufferOverflow", "Lkotlin/Function1;", "Lm6/E;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILZ7/a;Lkotlin/jvm/functions/Function1;)V", "element", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "LZ7/h;", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "isSendOp", "M0", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "K0", "L0", "t", "I", "u", "LZ7/a;", "a0", "()Z", "isConflatedDropOldest", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class ConflatedBufferedChannel<E> extends BufferedChannel<E> {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int i9, BufferOverflow bufferOverflow, Function1<? super E, Unit> function1) {
        super(i9, function1);
        this.capacity = i9;
        this.onBufferOverflow = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.m19809b(BufferedChannel.class).mo3863o() + " instead").toString());
        }
        if (i9 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i9 + " was specified").toString());
    }

    /* JADX INFO: renamed from: J0 */
    public static /* synthetic */ <E> Object m8648J0(ConflatedBufferedChannel<E> conflatedBufferedChannel, E e9, Continuation<? super Unit> continuation) throws Throwable {
        OnUndeliveredElement onUndeliveredElementM10444d;
        Object objM8651M0 = conflatedBufferedChannel.m8651M0(e9, true);
        if (!(objM8651M0 instanceof Channel4.Closed)) {
            return Unit.f18551a;
        }
        Channel4.m8622e(objM8651M0);
        Function1<E, Unit> function1 = conflatedBufferedChannel.onUndeliveredElement;
        if (function1 == null || (onUndeliveredElementM10444d = OnUndeliveredElement2.m10444d(function1, e9, null, 2, null)) == null) {
            throw conflatedBufferedChannel.m8527P();
        }
        C6618b.m21597a(onUndeliveredElementM10444d, conflatedBufferedChannel.m8527P());
        throw onUndeliveredElementM10444d;
    }

    /* JADX INFO: renamed from: K0 */
    public final Object m8649K0(E element, boolean isSendOp) {
        Function1<E, Unit> function1;
        OnUndeliveredElement onUndeliveredElementM10444d;
        Object objMo8554l = super.mo8554l(element);
        if (Channel4.m8626i(objMo8554l) || Channel4.m8625h(objMo8554l)) {
            return objMo8554l;
        }
        if (!isSendOp || (function1 = this.onUndeliveredElement) == null || (onUndeliveredElementM10444d = OnUndeliveredElement2.m10444d(function1, element, null, 2, null)) == null) {
            return Channel4.INSTANCE.m8631c(Unit.f18551a);
        }
        throw onUndeliveredElementM10444d;
    }

    /* JADX INFO: renamed from: L0 */
    public final Object m8650L0(E element) {
        BufferedChannel3 bufferedChannel3;
        Object obj = BufferedChannel2.f6894d;
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) BufferedChannel.f6864o.get(this);
        while (true) {
            long andIncrement = BufferedChannel.f6860k.getAndIncrement(this);
            long j9 = andIncrement & 1152921504606846975L;
            boolean zM8536Z = m8536Z(andIncrement);
            int i9 = BufferedChannel2.f6892b;
            long j10 = j9 / ((long) i9);
            int i10 = (int) (j9 % ((long) i9));
            if (bufferedChannel4.id != j10) {
                BufferedChannel3 bufferedChannel3M8522J = m8522J(j10, bufferedChannel4);
                if (bufferedChannel3M8522J != null) {
                    bufferedChannel3 = bufferedChannel3M8522J;
                } else if (zM8536Z) {
                    return Channel4.INSTANCE.m8629a(m8527P());
                }
            } else {
                bufferedChannel3 = bufferedChannel4;
            }
            int iM8513E0 = m8513E0(bufferedChannel3, i10, element, j9, obj, zM8536Z);
            if (iM8513E0 == 0) {
                bufferedChannel3.m10364b();
                return Channel4.INSTANCE.m8631c(Unit.f18551a);
            }
            if (iM8513E0 == 1) {
                return Channel4.INSTANCE.m8631c(Unit.f18551a);
            }
            if (iM8513E0 == 2) {
                if (zM8536Z) {
                    bufferedChannel3.m10312p();
                    return Channel4.INSTANCE.m8629a(m8527P());
                }
                Waiter2 waiter2 = obj instanceof Waiter2 ? (Waiter2) obj : null;
                if (waiter2 != null) {
                    m8559o0(waiter2, bufferedChannel3, i10);
                }
                m8514F((bufferedChannel3.id * ((long) i9)) + ((long) i10));
                return Channel4.INSTANCE.m8631c(Unit.f18551a);
            }
            if (iM8513E0 == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iM8513E0 == 4) {
                if (j9 < m8526O()) {
                    bufferedChannel3.m10364b();
                }
                return Channel4.INSTANCE.m8629a(m8527P());
            }
            if (iM8513E0 == 5) {
                bufferedChannel3.m10364b();
            }
            bufferedChannel4 = bufferedChannel3;
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final Object m8651M0(E element, boolean isSendOp) {
        return this.onBufferOverflow == BufferOverflow.DROP_LATEST ? m8649K0(element, isSendOp) : m8650L0(element);
    }

    @Override // p233Z7.BufferedChannel
    /* JADX INFO: renamed from: a0 */
    public boolean mo8538a0() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    @Override // p233Z7.BufferedChannel, p233Z7.Channel8
    /* JADX INFO: renamed from: d */
    public Object mo8541d(E e9, Continuation<? super Unit> continuation) {
        return m8648J0(this, e9, continuation);
    }

    @Override // p233Z7.BufferedChannel, p233Z7.Channel8
    /* JADX INFO: renamed from: l */
    public Object mo8554l(E element) {
        return m8651M0(element, false);
    }
}
