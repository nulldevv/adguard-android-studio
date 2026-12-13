package p243a8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import p215X7.C1846r0;
import p215X7.CancellableContinuation3;
import p215X7.CancellableContinuationImpl5;
import p215X7.Job2;
import p215X7.Job3;
import p233Z7.BufferOverflow;
import p267c8.Symbol;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p446t6.DebugProbes2;
import p520b8.AbstractSharedFlow;
import p520b8.AbstractSharedFlow2;
import p520b8.AbstractSharedFlow3;
import p520b8.ChannelFlow5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a8.t, reason: use source file name */
/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001CB\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001d2\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010#\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J/\u0010-\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u0010\u0015J\u0019\u00101\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0004\u0018\u00010\u00052\u0006\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107J\u001b\u00108\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b8\u00109J3\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001d2\u0014\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001dH\u0002¢\u0006\u0004\b<\u0010=J!\u0010A\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0096@ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\bC\u0010\u0011J\u001b\u0010D\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\bD\u0010$J\u000f\u0010E\u001a\u00020\u0016H\u0000¢\u0006\u0004\bE\u0010FJ%\u0010\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001d2\u0006\u0010G\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0001\u0010HJ\u000f\u0010I\u001a\u00020\u0003H\u0014¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001d2\u0006\u0010K\u001a\u00020\u0007H\u0014¢\u0006\u0004\bL\u0010MJ-\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000Q2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010SR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010UR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR \u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u00106R\u0016\u0010_\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u00106R\u0016\u0010a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010UR\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010UR\u0014\u0010e\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010FR\u0014\u0010h\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010gR\u0014\u0010l\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010FR\u0014\u0010n\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010FR\u001a\u0010q\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\bp\u0010\u0015\u001a\u0004\bU\u0010o\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006r"}, m19802d2 = {"La8/t;", "T", "Lb8/a;", "La8/v;", "La8/n;", "", "Lb8/m;", "", "replay", "bufferCapacity", "LZ7/a;", "onBufferOverflow", "<init>", "(IILZ7/a;)V", "value", "", "O", "(Ljava/lang/Object;)Z", "P", "Lm6/E;", "B", "()V", "", "newHead", "y", "(J)V", "item", "E", "(Ljava/lang/Object;)V", "", "curBuffer", "curSize", "newSize", "N", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "D", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "La8/t$a;", "emitter", "v", "(La8/t$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "S", "(JJJJ)V", "w", "slot", "R", "(La8/v;)Ljava/lang/Object;", "Q", "(La8/v;)J", "index", "J", "(J)Ljava/lang/Object;", "u", "(La8/v;Lr6/d;)Ljava/lang/Object;", "Lr6/d;", "resumesIn", "F", "([Lr6/d;)[Lr6/d;", "La8/f;", "collector", "", "collect", "(La8/f;Lr6/d;)Ljava/lang/Object;", "a", "emit", "U", "()J", "oldIndex", "(J)[Lr6/d;", "z", "()La8/v;", "size", "A", "(I)[La8/v;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "capacity", "La8/e;", "b", "(Lr6/g;ILZ7/a;)La8/e;", "l", "I", "m", "n", "LZ7/a;", "o", "[Ljava/lang/Object;", "buffer", "p", "replayIndex", "q", "minCollectorIndex", "r", "bufferSize", "s", "queueSize", "H", "head", "L", "()I", "replaySize", "M", "totalSize", "G", "bufferEndIndex", "K", "queueEndIndex", "()Ljava/lang/Object;", "getLastReplayedLocked$annotations", "lastReplayedLocked", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class SharedFlow3<T> extends AbstractSharedFlow<SharedFlow5> implements SharedFlow<T>, Flow3, ChannelFlow5<T> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int replay;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int bufferCapacity;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final BufferOverflow onBufferOverflow;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Object[] buffer;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public long replayIndex;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long minCollectorIndex;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int bufferSize;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int queueSize;

    /* JADX INFO: renamed from: a8.t$a */
    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"La8/t$a;", "LX7/U;", "La8/t;", "flow", "", "index", "", "value", "Lr6/d;", "Lm6/E;", "cont", "<init>", "(La8/t;JLjava/lang/Object;Lr6/d;)V", "dispose", "()V", "e", "La8/t;", IntegerTokenConverter.CONVERTER_KEY, "J", "j", "Ljava/lang/Object;", "k", "Lr6/d;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class a implements Job2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final SharedFlow3<?> flow;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public long index;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Object value;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Continuation<Unit> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SharedFlow3<?> sharedFlow3, long j9, Object obj, Continuation<? super Unit> continuation) {
            this.flow = sharedFlow3;
            this.index = j9;
            this.value = obj;
            this.cont = continuation;
        }

        @Override // p215X7.Job2
        public void dispose() {
            this.flow.m8965v(this);
        }
    }

    /* JADX INFO: renamed from: a8.t$b */
    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7164a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7164a = iArr;
        }
    }

    /* JADX INFO: renamed from: a8.t$c */
    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.SharedFlowImpl", m24785f = "SharedFlow.kt", m24786l = {372, 379, 382}, m24787m = "collect$suspendImpl")
    public static final class c<T> extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f7165e;

        /* JADX INFO: renamed from: i */
        public Object f7166i;

        /* JADX INFO: renamed from: j */
        public Object f7167j;

        /* JADX INFO: renamed from: k */
        public Object f7168k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f7169l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SharedFlow3<T> f7170m;

        /* JADX INFO: renamed from: n */
        public int f7171n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedFlow3<T> sharedFlow3, Continuation<? super c> continuation) {
            super(continuation);
            this.f7170m = sharedFlow3;
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f7169l = obj;
            this.f7171n |= Integer.MIN_VALUE;
            return SharedFlow3.m8941x(this.f7170m, null, this);
        }
    }

    public SharedFlow3(int i9, int i10, BufferOverflow bufferOverflow) {
        this.replay = i9;
        this.bufferCapacity = i10;
        this.onBufferOverflow = bufferOverflow;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ <T> Object m8930C(SharedFlow3<T> sharedFlow3, T t9, Continuation<? super Unit> continuation) {
        if (sharedFlow3.mo8928a(t9)) {
            return Unit.f18551a;
        }
        Object objM8944D = sharedFlow3.m8944D(t9, continuation);
        return objM8944D == Intrinsics3.m23916d() ? objM8944D : Unit.f18551a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public static /* synthetic */ <T> Object m8941x(SharedFlow3<T> sharedFlow3, FlowCollector<? super T> flowCollector, Continuation<?> continuation) throws Throwable {
        c cVar;
        SharedFlow3<T> sharedFlow4;
        Throwable th;
        SharedFlow5 sharedFlow5;
        FlowCollector<? super T> flowCollector2;
        Job3 job3;
        FlowCollector flowCollector3;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i9 = cVar.f7171n;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                cVar.f7171n = i9 - Integer.MIN_VALUE;
            } else {
                cVar = new c(sharedFlow3, continuation);
            }
        } else {
            cVar = new c(sharedFlow3, continuation);
        }
        Object obj = cVar.f7169l;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = cVar.f7171n;
        if (i10 != 0) {
            if (i10 == 1) {
                sharedFlow5 = (SharedFlow5) cVar.f7167j;
                FlowCollector<? super T> flowCollector4 = (FlowCollector) cVar.f7166i;
                SharedFlow3<T> sharedFlow6 = (SharedFlow3) cVar.f7165e;
                try {
                    Result3.m21617b(obj);
                    flowCollector2 = flowCollector4;
                    sharedFlow3 = sharedFlow6;
                    try {
                        job3 = (Job3) cVar.getContext().get(Job3.INSTANCE);
                        flowCollector3 = flowCollector2;
                    } catch (Throwable th2) {
                        sharedFlow4 = sharedFlow3;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sharedFlow4 = sharedFlow6;
                }
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Job3 job4 = (Job3) cVar.f7168k;
                sharedFlow5 = (SharedFlow5) cVar.f7167j;
                FlowCollector flowCollector5 = (FlowCollector) cVar.f7166i;
                sharedFlow4 = (SharedFlow3) cVar.f7165e;
                try {
                    Result3.m21617b(obj);
                    flowCollector3 = flowCollector5;
                    job3 = job4;
                    sharedFlow3 = sharedFlow4;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            sharedFlow4.m10071h(sharedFlow5);
            throw th;
        }
        Result3.m21617b(obj);
        SharedFlow5 sharedFlow5M10070e = sharedFlow3.m10070e();
        try {
            if (flowCollector instanceof Share) {
                cVar.f7165e = sharedFlow3;
                cVar.f7166i = flowCollector;
                cVar.f7167j = sharedFlow5M10070e;
                cVar.f7171n = 1;
                if (((Share) flowCollector).m8902b(cVar) == objM23916d) {
                    return objM23916d;
                }
            }
            flowCollector2 = flowCollector;
            sharedFlow5 = sharedFlow5M10070e;
            job3 = (Job3) cVar.getContext().get(Job3.INSTANCE);
            flowCollector3 = flowCollector2;
        } catch (Throwable th5) {
            sharedFlow4 = sharedFlow3;
            th = th5;
            sharedFlow5 = sharedFlow5M10070e;
        }
        while (true) {
            Object objM8958R = sharedFlow3.m8958R(sharedFlow5);
            if (objM8958R == SharedFlow4.f7172a) {
                cVar.f7165e = sharedFlow3;
                cVar.f7166i = flowCollector3;
                cVar.f7167j = sharedFlow5;
                cVar.f7168k = job3;
                cVar.f7171n = 2;
                if (sharedFlow3.m8964u(sharedFlow5, cVar) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (job3 != null) {
                    C1846r0.m8008e(job3);
                }
                cVar.f7165e = sharedFlow3;
                cVar.f7166i = flowCollector3;
                cVar.f7167j = sharedFlow5;
                cVar.f7168k = job3;
                cVar.f7171n = 3;
                if (flowCollector3.emit(objM8958R, cVar) == objM23916d) {
                    return objM23916d;
                }
            }
        }
    }

    @Override // p520b8.AbstractSharedFlow
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public SharedFlow5[] mo8963g(int size) {
        return new SharedFlow5[size];
    }

    /* JADX INFO: renamed from: B */
    public final void m8943B() {
        Object[] objArr = this.buffer;
        Intrinsics.m19856c(objArr);
        SharedFlow4.m8975g(objArr, m8948H(), null);
        this.bufferSize--;
        long jM8948H = m8948H() + 1;
        if (this.replayIndex < jM8948H) {
            this.replayIndex = jM8948H;
        }
        if (this.minCollectorIndex < jM8948H) {
            m8967y(jM8948H);
        }
    }

    /* JADX INFO: renamed from: D */
    public final Object m8944D(T t9, Continuation<? super Unit> continuation) {
        Continuation<Unit>[] continuationArrM8946F;
        a aVar;
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        Continuation<Unit>[] continuationArrM8946F2 = AbstractSharedFlow2.f8350a;
        synchronized (this) {
            try {
                if (m8955O(t9)) {
                    Result2.Companion companion = Result2.INSTANCE;
                    cancellableContinuationImpl5.resumeWith(Result2.m21612a(Unit.f18551a));
                    continuationArrM8946F = m8946F(continuationArrM8946F2);
                    aVar = null;
                } else {
                    a aVar2 = new a(this, ((long) m8953M()) + m8948H(), t9, cancellableContinuationImpl5);
                    m8945E(aVar2);
                    this.queueSize++;
                    if (this.bufferCapacity == 0) {
                        continuationArrM8946F2 = m8946F(continuationArrM8946F2);
                    }
                    continuationArrM8946F = continuationArrM8946F2;
                    aVar = aVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            CancellableContinuation3.m7997a(cancellableContinuationImpl5, aVar);
        }
        for (Continuation<Unit> continuation2 : continuationArrM8946F) {
            if (continuation2 != null) {
                Result2.Companion companion2 = Result2.INSTANCE;
                continuation2.resumeWith(Result2.m21612a(Unit.f18551a));
            }
        }
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w == Intrinsics3.m23916d() ? objM7981w : Unit.f18551a;
    }

    /* JADX INFO: renamed from: E */
    public final void m8945E(Object item) {
        int iM8953M = m8953M();
        Object[] objArrM8954N = this.buffer;
        if (objArrM8954N == null) {
            objArrM8954N = m8954N(null, 0, 2);
        } else if (iM8953M >= objArrM8954N.length) {
            objArrM8954N = m8954N(objArrM8954N, iM8953M, objArrM8954N.length * 2);
        }
        SharedFlow4.m8975g(objArrM8954N, m8948H() + ((long) iM8953M), item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [r6.d<m6.E>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: F */
    public final Continuation<Unit>[] m8946F(Continuation<Unit>[] resumesIn) {
        AbstractSharedFlow3[] abstractSharedFlow3Arr;
        SharedFlow5 sharedFlow5;
        Continuation<? super Unit> continuation;
        int length = resumesIn.length;
        if (this.nCollectors != 0 && (abstractSharedFlow3Arr = this.slots) != null) {
            int length2 = abstractSharedFlow3Arr.length;
            int i9 = 0;
            resumesIn = resumesIn;
            while (i9 < length2) {
                AbstractSharedFlow3 abstractSharedFlow3 = abstractSharedFlow3Arr[i9];
                if (abstractSharedFlow3 != null && (continuation = (sharedFlow5 = (SharedFlow5) abstractSharedFlow3).cont) != null && m8957Q(sharedFlow5) >= 0) {
                    int length3 = resumesIn.length;
                    resumesIn = resumesIn;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) resumesIn, Math.max(2, resumesIn.length * 2));
                        Intrinsics.m19858e(objArrCopyOf, "copyOf(this, newSize)");
                        resumesIn = objArrCopyOf;
                    }
                    ((Continuation[]) resumesIn)[length] = continuation;
                    sharedFlow5.cont = null;
                    length++;
                }
                i9++;
                resumesIn = resumesIn;
            }
        }
        return (Continuation[]) resumesIn;
    }

    /* JADX INFO: renamed from: G */
    public final long m8947G() {
        return m8948H() + ((long) this.bufferSize);
    }

    /* JADX INFO: renamed from: H */
    public final long m8948H() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    /* JADX INFO: renamed from: I */
    public final T m8949I() {
        Object[] objArr = this.buffer;
        Intrinsics.m19856c(objArr);
        return (T) SharedFlow4.m8974f(objArr, (this.replayIndex + ((long) m8952L())) - 1);
    }

    /* JADX INFO: renamed from: J */
    public final Object m8950J(long index) {
        Object[] objArr = this.buffer;
        Intrinsics.m19856c(objArr);
        Object objM8974f = SharedFlow4.m8974f(objArr, index);
        return objM8974f instanceof a ? ((a) objM8974f).value : objM8974f;
    }

    /* JADX INFO: renamed from: K */
    public final long m8951K() {
        return m8948H() + ((long) this.bufferSize) + ((long) this.queueSize);
    }

    /* JADX INFO: renamed from: L */
    public final int m8952L() {
        return (int) ((m8948H() + ((long) this.bufferSize)) - this.replayIndex);
    }

    /* JADX INFO: renamed from: M */
    public final int m8953M() {
        return this.bufferSize + this.queueSize;
    }

    /* JADX INFO: renamed from: N */
    public final Object[] m8954N(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer == null) {
            return objArr;
        }
        long jM8948H = m8948H();
        for (int i9 = 0; i9 < curSize; i9++) {
            long j9 = ((long) i9) + jM8948H;
            SharedFlow4.m8975g(objArr, j9, SharedFlow4.m8974f(curBuffer, j9));
        }
        return objArr;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m8955O(T value) {
        if (getNCollectors() == 0) {
            return m8956P(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i9 = b.f7164a[this.onBufferOverflow.ordinal()];
            if (i9 == 1) {
                return false;
            }
            if (i9 == 2) {
                return true;
            }
        }
        m8945E(value);
        int i10 = this.bufferSize + 1;
        this.bufferSize = i10;
        if (i10 > this.bufferCapacity) {
            m8943B();
        }
        if (m8952L() > this.replay) {
            m8959S(this.replayIndex + 1, this.minCollectorIndex, m8947G(), m8951K());
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m8956P(T value) {
        if (this.replay == 0) {
            return true;
        }
        m8945E(value);
        int i9 = this.bufferSize + 1;
        this.bufferSize = i9;
        if (i9 > this.replay) {
            m8943B();
        }
        this.minCollectorIndex = m8948H() + ((long) this.bufferSize);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final long m8957Q(SharedFlow5 slot) {
        long j9 = slot.index;
        if (j9 < m8947G()) {
            return j9;
        }
        if (this.bufferCapacity <= 0 && j9 <= m8948H() && this.queueSize != 0) {
            return j9;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: R */
    public final Object m8958R(SharedFlow5 slot) {
        Object obj;
        Continuation<Unit>[] continuationArrM8960T = AbstractSharedFlow2.f8350a;
        synchronized (this) {
            try {
                long jM8957Q = m8957Q(slot);
                if (jM8957Q < 0) {
                    obj = SharedFlow4.f7172a;
                } else {
                    long j9 = slot.index;
                    Object objM8950J = m8950J(jM8957Q);
                    slot.index = jM8957Q + 1;
                    continuationArrM8960T = m8960T(j9);
                    obj = objM8950J;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM8960T) {
            if (continuation != null) {
                Result2.Companion companion = Result2.INSTANCE;
                continuation.resumeWith(Result2.m21612a(Unit.f18551a));
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: S */
    public final void m8959S(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jM8948H = m8948H(); jM8948H < jMin; jM8948H++) {
            Object[] objArr = this.buffer;
            Intrinsics.m19856c(objArr);
            SharedFlow4.m8975g(objArr, jM8948H, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    /* JADX INFO: renamed from: T */
    public final Continuation<Unit>[] m8960T(long oldIndex) {
        long j9;
        long j10;
        long j11;
        AbstractSharedFlow3[] abstractSharedFlow3Arr;
        if (oldIndex > this.minCollectorIndex) {
            return AbstractSharedFlow2.f8350a;
        }
        long jM8948H = m8948H();
        long j12 = ((long) this.bufferSize) + jM8948H;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j12++;
        }
        if (this.nCollectors != 0 && (abstractSharedFlow3Arr = this.slots) != null) {
            for (AbstractSharedFlow3 abstractSharedFlow3 : abstractSharedFlow3Arr) {
                if (abstractSharedFlow3 != null) {
                    long j13 = ((SharedFlow5) abstractSharedFlow3).index;
                    if (j13 >= 0 && j13 < j12) {
                        j12 = j13;
                    }
                }
            }
        }
        if (j12 <= this.minCollectorIndex) {
            return AbstractSharedFlow2.f8350a;
        }
        long jM8947G = m8947G();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jM8947G - j12))) : this.queueSize;
        Continuation<Unit>[] continuationArr = AbstractSharedFlow2.f8350a;
        long j14 = ((long) this.queueSize) + jM8947G;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.buffer;
            Intrinsics.m19856c(objArr);
            long j15 = jM8947G;
            int i9 = 0;
            while (true) {
                if (jM8947G >= j14) {
                    j9 = j12;
                    j10 = j14;
                    break;
                }
                Object objM8974f = SharedFlow4.m8974f(objArr, jM8947G);
                j9 = j12;
                Symbol symbol = SharedFlow4.f7172a;
                if (objM8974f != symbol) {
                    Intrinsics.m19857d(objM8974f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objM8974f;
                    int i10 = i9 + 1;
                    j10 = j14;
                    continuationArr[i9] = aVar.cont;
                    SharedFlow4.m8975g(objArr, jM8947G, symbol);
                    SharedFlow4.m8975g(objArr, j15, aVar.value);
                    j11 = 1;
                    j15++;
                    if (i10 >= iMin) {
                        break;
                    }
                    i9 = i10;
                } else {
                    j10 = j14;
                    j11 = 1;
                }
                jM8947G += j11;
                j12 = j9;
                j14 = j10;
            }
            jM8947G = j15;
        } else {
            j9 = j12;
            j10 = j14;
        }
        int i11 = (int) (jM8947G - jM8948H);
        long j16 = getNCollectors() == 0 ? jM8947G : j9;
        long jMax = Math.max(this.replayIndex, jM8947G - ((long) Math.min(this.replay, i11)));
        if (this.bufferCapacity == 0 && jMax < j10) {
            Object[] objArr2 = this.buffer;
            Intrinsics.m19856c(objArr2);
            if (Intrinsics.m19854a(SharedFlow4.m8974f(objArr2, jMax), SharedFlow4.f7172a)) {
                jM8947G++;
                jMax++;
            }
        }
        m8959S(jMax, j16, jM8947G, j10);
        m8966w();
        return (continuationArr.length == 0) ^ true ? m8946F(continuationArr) : continuationArr;
    }

    /* JADX INFO: renamed from: U */
    public final long m8961U() {
        long j9 = this.replayIndex;
        if (j9 < this.minCollectorIndex) {
            this.minCollectorIndex = j9;
        }
        return j9;
    }

    @Override // p243a8.SharedFlow
    /* JADX INFO: renamed from: a */
    public boolean mo8928a(T value) {
        int i9;
        boolean z9;
        Continuation<Unit>[] continuationArrM8946F = AbstractSharedFlow2.f8350a;
        synchronized (this) {
            if (m8955O(value)) {
                continuationArrM8946F = m8946F(continuationArrM8946F);
                z9 = true;
            } else {
                z9 = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM8946F) {
            if (continuation != null) {
                Result2.Companion companion = Result2.INSTANCE;
                continuation.resumeWith(Result2.m21612a(Unit.f18551a));
            }
        }
        return z9;
    }

    @Override // p520b8.ChannelFlow5
    /* JADX INFO: renamed from: b */
    public Flow3<T> mo8929b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return SharedFlow4.m8973e(this, context, capacity, onBufferOverflow);
    }

    @Override // p243a8.SharedFlow2, p243a8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<?> continuation) {
        return m8941x(this, flowCollector, continuation);
    }

    @Override // p243a8.FlowCollector
    public Object emit(T t9, Continuation<? super Unit> continuation) {
        return m8930C(this, t9, continuation);
    }

    /* JADX INFO: renamed from: u */
    public final Object m8964u(SharedFlow5 sharedFlow5, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        synchronized (this) {
            try {
                if (m8957Q(sharedFlow5) < 0) {
                    sharedFlow5.cont = cancellableContinuationImpl5;
                } else {
                    Result2.Companion companion = Result2.INSTANCE;
                    cancellableContinuationImpl5.resumeWith(Result2.m21612a(Unit.f18551a));
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w == Intrinsics3.m23916d() ? objM7981w : Unit.f18551a;
    }

    /* JADX INFO: renamed from: v */
    public final void m8965v(a emitter) {
        synchronized (this) {
            if (emitter.index < m8948H()) {
                return;
            }
            Object[] objArr = this.buffer;
            Intrinsics.m19856c(objArr);
            if (SharedFlow4.m8974f(objArr, emitter.index) != emitter) {
                return;
            }
            SharedFlow4.m8975g(objArr, emitter.index, SharedFlow4.f7172a);
            m8966w();
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8966w() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            Intrinsics.m19856c(objArr);
            while (this.queueSize > 0 && SharedFlow4.m8974f(objArr, (m8948H() + ((long) m8953M())) - 1) == SharedFlow4.f7172a) {
                this.queueSize--;
                SharedFlow4.m8975g(objArr, m8948H() + ((long) m8953M()), null);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m8967y(long newHead) {
        AbstractSharedFlow3[] abstractSharedFlow3Arr;
        if (this.nCollectors != 0 && (abstractSharedFlow3Arr = this.slots) != null) {
            for (AbstractSharedFlow3 abstractSharedFlow3 : abstractSharedFlow3Arr) {
                if (abstractSharedFlow3 != null) {
                    SharedFlow5 sharedFlow5 = (SharedFlow5) abstractSharedFlow3;
                    long j9 = sharedFlow5.index;
                    if (j9 >= 0 && j9 < newHead) {
                        sharedFlow5.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    @Override // p520b8.AbstractSharedFlow
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public SharedFlow5 mo8962f() {
        return new SharedFlow5();
    }
}
