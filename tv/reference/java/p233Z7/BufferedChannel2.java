package p233Z7;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p079I6.KFunction;
import p215X7.CancellableContinuation2;
import p267c8.C3487I;
import p267c8.Symbol;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: Z7.c, reason: use source file name */
/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b$\u001a3\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\"\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010%\u001a\u00020\u00148\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010'\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$\"\u0014\u0010+\u001a\u00020(8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010*\"\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*\"\u0014\u0010/\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*\"\u0014\u00101\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*\"\u0014\u00103\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*\"\u0014\u00105\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010*\"\u0014\u00107\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010*\"\u0014\u00109\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010*\"\u001a\u0010=\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010*\u001a\u0004\b;\u0010<\"\u0014\u0010?\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010*\"\u0014\u0010A\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010*\"\u0014\u0010C\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010*\"\u0014\u0010E\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010*\"\u0014\u0010G\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010*\"\u0014\u0010I\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010*\"\u0014\u0010K\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010*¨\u0006L"}, m19802d2 = {"E", "Lkotlin/reflect/KFunction2;", "", "LZ7/j;", "y", "()LI6/f;", "id", "prev", "x", "(JLZ7/j;)LZ7/j;", "T", "LX7/l;", "value", "Lkotlin/Function1;", "", "Lm6/E;", "onCancellation", "", "B", "(LX7/l;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "", "capacity", "A", "(I)J", "counter", "closeStatus", "w", "(JI)J", "pauseEB", "v", "(JZ)J", "", "a", "LZ7/j;", "NULL_SEGMENT", "b", "I", "SEGMENT_SIZE", "c", "EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS", "Lc8/F;", DateTokenConverter.CONVERTER_KEY, "Lc8/F;", "BUFFERED", "e", "IN_BUFFER", "f", "RESUMING_BY_RCV", "g", "RESUMING_BY_EB", "h", "POISONED", IntegerTokenConverter.CONVERTER_KEY, "DONE_RCV", "j", "INTERRUPTED_SEND", "k", "INTERRUPTED_RCV", "l", "z", "()Lc8/F;", "CHANNEL_CLOSED", "m", "SUSPEND", "n", "SUSPEND_NO_WAITER", "o", "FAILED", "p", "NO_RECEIVE_RESULT", "q", "CLOSE_HANDLER_CLOSED", "r", "CLOSE_HANDLER_INVOKED", "s", "NO_CLOSE_CAUSE", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class BufferedChannel2 {

    /* JADX INFO: renamed from: a */
    public static final BufferedChannel3<Object> f6891a = new BufferedChannel3<>(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f6892b = C3487I.m10332e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    public static final int f6893c = C3487I.m10332e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: d */
    public static final Symbol f6894d = new Symbol("BUFFERED");

    /* JADX INFO: renamed from: e */
    public static final Symbol f6895e = new Symbol("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f */
    public static final Symbol f6896f = new Symbol("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g */
    public static final Symbol f6897g = new Symbol("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h */
    public static final Symbol f6898h = new Symbol("POISONED");

    /* JADX INFO: renamed from: i */
    public static final Symbol f6899i = new Symbol("DONE_RCV");

    /* JADX INFO: renamed from: j */
    public static final Symbol f6900j = new Symbol("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k */
    public static final Symbol f6901k = new Symbol("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l */
    public static final Symbol f6902l = new Symbol("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m */
    public static final Symbol f6903m = new Symbol("SUSPEND");

    /* JADX INFO: renamed from: n */
    public static final Symbol f6904n = new Symbol("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o */
    public static final Symbol f6905o = new Symbol("FAILED");

    /* JADX INFO: renamed from: p */
    public static final Symbol f6906p = new Symbol("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q */
    public static final Symbol f6907q = new Symbol("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r */
    public static final Symbol f6908r = new Symbol("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s */
    public static final Symbol f6909s = new Symbol("NO_CLOSE_CAUSE");

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: Z7.c$a */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public /* synthetic */ class a<E> extends FunctionReferenceImpl implements Function2<Long, BufferedChannel3<E>, BufferedChannel3<E>> {

        /* JADX INFO: renamed from: e */
        public static final a f6910e = new a();

        public a() {
            super(2, BufferedChannel2.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo26418invoke(Long l9, Object obj) {
            return m8612t(l9.longValue(), (BufferedChannel3) obj);
        }

        /* JADX INFO: renamed from: t */
        public final BufferedChannel3<E> m8612t(long j9, BufferedChannel3<E> bufferedChannel3) {
            return BufferedChannel2.m8609x(j9, bufferedChannel3);
        }
    }

    /* JADX INFO: renamed from: A */
    public static final long m8583A(int i9) {
        if (i9 != 0) {
            return i9 != Integer.MAX_VALUE ? i9 : LocationRequestCompat.PASSIVE_INTERVAL;
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public static final <T> boolean m8584B(CancellableContinuation2<? super T> cancellableContinuation2, T t9, Function1<? super Throwable, Unit> function1) {
        Object objMo7951c = cancellableContinuation2.mo7951c(t9, null, function1);
        if (objMo7951c == null) {
            return false;
        }
        cancellableContinuation2.mo7954p(objMo7951c);
        return true;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ boolean m8585C(CancellableContinuation2 cancellableContinuation2, Object obj, Function1 function1, int i9, Object obj2) {
        if ((i9 & 2) != 0) {
            function1 = null;
        }
        return m8584B(cancellableContinuation2, obj, function1);
    }

    /* JADX INFO: renamed from: v */
    public static final long m8607v(long j9, boolean z9) {
        return (z9 ? 4611686018427387904L : 0L) + j9;
    }

    /* JADX INFO: renamed from: w */
    public static final long m8608w(long j9, int i9) {
        return (((long) i9) << 60) + j9;
    }

    /* JADX INFO: renamed from: x */
    public static final <E> BufferedChannel3<E> m8609x(long j9, BufferedChannel3<E> bufferedChannel3) {
        return new BufferedChannel3<>(j9, bufferedChannel3, bufferedChannel3.m8640u(), 0);
    }

    /* JADX INFO: renamed from: y */
    public static final <E> KFunction<BufferedChannel3<E>> m8610y() {
        return a.f6910e;
    }

    /* JADX INFO: renamed from: z */
    public static final Symbol m8611z() {
        return f6902l;
    }
}
