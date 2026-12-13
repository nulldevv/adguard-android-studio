package p189S8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import p159P8.C1771r0;
import p159P8.CancellableContinuation3;
import p159P8.CancellableContinuationImpl5;
import p159P8.Job2;
import p159P8.Job3;
import p179R8.BufferOverflow;
import p209U8.Symbol;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p400l7.DebugProbes2;
import p559T8.AbstractSharedFlow;
import p559T8.AbstractSharedFlow2;
import p559T8.AbstractSharedFlow3;
import p559T8.ChannelFlow5;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S8.t, reason: use source file name */
/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001CB\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001d2\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010#\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J/\u0010-\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u0010\u0015J\u0019\u00101\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0004\u0018\u00010\u00052\u0006\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107J\u001b\u00108\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b8\u00109J3\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001d2\u0014\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001dH\u0002¢\u0006\u0004\b<\u0010=J!\u0010A\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0096@ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\bC\u0010\u0011J\u001b\u0010D\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\bD\u0010$J\u000f\u0010E\u001a\u00020\u0016H\u0000¢\u0006\u0004\bE\u0010FJ%\u0010\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001d2\u0006\u0010G\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0001\u0010HJ\u000f\u0010I\u001a\u00020\u0003H\u0014¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001d2\u0006\u0010K\u001a\u00020\u0007H\u0014¢\u0006\u0004\bL\u0010MJ-\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000Q2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010SR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010UR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR \u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u00106R\u0016\u0010_\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u00106R\u0016\u0010a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010UR\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010UR\u0014\u0010e\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010FR\u0014\u0010h\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010gR\u0014\u0010l\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010FR\u0014\u0010n\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010FR\u001a\u0010q\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\bp\u0010\u0015\u001a\u0004\bU\u0010o\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006r"}, m34209d2 = {"LS8/t;", "T", "LT8/a;", "LS8/v;", "LS8/n;", "", "LT8/m;", "", "replay", "bufferCapacity", "LR8/a;", "onBufferOverflow", "<init>", "(IILR8/a;)V", "value", "", "O", "(Ljava/lang/Object;)Z", "P", "Le7/E;", "B", "()V", "", "newHead", "y", "(J)V", "item", "E", "(Ljava/lang/Object;)V", "", "curBuffer", "curSize", "newSize", "N", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "D", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "LS8/t$a;", "emitter", "v", "(LS8/t$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "S", "(JJJJ)V", "w", "slot", "R", "(LS8/v;)Ljava/lang/Object;", "Q", "(LS8/v;)J", "index", "J", "(J)Ljava/lang/Object;", "u", "(LS8/v;Lj7/d;)Ljava/lang/Object;", "Lj7/d;", "resumesIn", "F", "([Lj7/d;)[Lj7/d;", "LS8/f;", "collector", "", "collect", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "a", "emit", "U", "()J", "oldIndex", "(J)[Lj7/d;", "z", "()LS8/v;", "size", "A", "(I)[LS8/v;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "capacity", "LS8/e;", "b", "(Lj7/g;ILR8/a;)LS8/e;", "l", "I", "m", "n", "LR8/a;", "o", "[Ljava/lang/Object;", "buffer", "p", "replayIndex", "q", "minCollectorIndex", "r", "bufferSize", "s", "queueSize", "H", "head", "L", "()I", "replaySize", "M", "totalSize", "G", "bufferEndIndex", "K", "queueEndIndex", "()Ljava/lang/Object;", "getLastReplayedLocked$annotations", "lastReplayedLocked", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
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

    /* JADX INFO: renamed from: S8.t$a */
    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LS8/t$a;", "LP8/U;", "LS8/t;", "flow", "", "index", "", "value", "Lj7/d;", "Le7/E;", "cont", "<init>", "(LS8/t;JLjava/lang/Object;Lj7/d;)V", "dispose", "()V", "e", "LS8/t;", IntegerTokenConverter.CONVERTER_KEY, "J", "j", "Ljava/lang/Object;", "k", "Lj7/d;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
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
        public a(SharedFlow3<?> sharedFlow3, long j10, Object obj, Continuation<? super Unit> continuation) {
            this.flow = sharedFlow3;
            this.index = j10;
            this.value = obj;
            this.cont = continuation;
        }

        @Override // p159P8.Job2
        public void dispose() {
            this.flow.m11094v(this);
        }
    }

    /* JADX INFO: renamed from: S8.t$b */
    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9600a;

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
            f9600a = iArr;
        }
    }

    /* JADX INFO: renamed from: S8.t$c */
    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.SharedFlowImpl", m34386f = "SharedFlow.kt", m34387l = {372, 379, 382}, m34388m = "collect$suspendImpl")
    public static final class c<T> extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f9601e;

        /* JADX INFO: renamed from: i */
        public Object f9602i;

        /* JADX INFO: renamed from: j */
        public Object f9603j;

        /* JADX INFO: renamed from: k */
        public Object f9604k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f9605l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SharedFlow3<T> f9606m;

        /* JADX INFO: renamed from: n */
        public int f9607n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedFlow3<T> sharedFlow3, Continuation<? super c> continuation) {
            super(continuation);
            this.f9606m = sharedFlow3;
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f9605l = obj;
            this.f9607n |= Integer.MIN_VALUE;
            return SharedFlow3.m11070x(this.f9606m, null, this);
        }
    }

    public SharedFlow3(int i10, int i11, BufferOverflow bufferOverflow) {
        this.replay = i10;
        this.bufferCapacity = i11;
        this.onBufferOverflow = bufferOverflow;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ <T> Object m11059C(SharedFlow3<T> sharedFlow3, T t10, Continuation<? super Unit> continuation) {
        if (sharedFlow3.mo11057a(t10)) {
            return Unit.f31232a;
        }
        Object objM11073D = sharedFlow3.m11073D(t10, continuation);
        return objM11073D == Intrinsics2.m33856d() ? objM11073D : Unit.f31232a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public static /* synthetic */ <T> Object m11070x(SharedFlow3<T> sharedFlow3, FlowCollector<? super T> flowCollector, Continuation<?> continuation) throws Throwable {
        c cVar;
        SharedFlow3<T> sharedFlow4;
        Throwable th;
        SharedFlow5 sharedFlow5;
        FlowCollector<? super T> flowCollector2;
        Job3 job3;
        FlowCollector flowCollector3;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f9607n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9607n = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(sharedFlow3, continuation);
            }
        } else {
            cVar = new c(sharedFlow3, continuation);
        }
        Object obj = cVar.f9605l;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = cVar.f9607n;
        if (i11 != 0) {
            if (i11 == 1) {
                sharedFlow5 = (SharedFlow5) cVar.f9603j;
                FlowCollector<? super T> flowCollector4 = (FlowCollector) cVar.f9602i;
                SharedFlow3<T> sharedFlow6 = (SharedFlow3) cVar.f9601e;
                try {
                    Result3.m27673b(obj);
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
                if (i11 != 2 && i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Job3 job4 = (Job3) cVar.f9604k;
                sharedFlow5 = (SharedFlow5) cVar.f9603j;
                FlowCollector flowCollector5 = (FlowCollector) cVar.f9602i;
                sharedFlow4 = (SharedFlow3) cVar.f9601e;
                try {
                    Result3.m27673b(obj);
                    flowCollector3 = flowCollector5;
                    job3 = job4;
                    sharedFlow3 = sharedFlow4;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            sharedFlow4.m11672h(sharedFlow5);
            throw th;
        }
        Result3.m27673b(obj);
        SharedFlow5 sharedFlow5M11671e = sharedFlow3.m11671e();
        try {
            if (flowCollector instanceof Share) {
                cVar.f9601e = sharedFlow3;
                cVar.f9602i = flowCollector;
                cVar.f9603j = sharedFlow5M11671e;
                cVar.f9607n = 1;
                if (((Share) flowCollector).m11031b(cVar) == objM33856d) {
                    return objM33856d;
                }
            }
            flowCollector2 = flowCollector;
            sharedFlow5 = sharedFlow5M11671e;
            job3 = (Job3) cVar.getContext().get(Job3.INSTANCE);
            flowCollector3 = flowCollector2;
        } catch (Throwable th5) {
            sharedFlow4 = sharedFlow3;
            th = th5;
            sharedFlow5 = sharedFlow5M11671e;
        }
        while (true) {
            Object objM11087R = sharedFlow3.m11087R(sharedFlow5);
            if (objM11087R == SharedFlow4.f9608a) {
                cVar.f9601e = sharedFlow3;
                cVar.f9602i = flowCollector3;
                cVar.f9603j = sharedFlow5;
                cVar.f9604k = job3;
                cVar.f9607n = 2;
                if (sharedFlow3.m11093u(sharedFlow5, cVar) == objM33856d) {
                    return objM33856d;
                }
            } else {
                if (job3 != null) {
                    C1771r0.m10019e(job3);
                }
                cVar.f9601e = sharedFlow3;
                cVar.f9602i = flowCollector3;
                cVar.f9603j = sharedFlow5;
                cVar.f9604k = job3;
                cVar.f9607n = 3;
                if (flowCollector3.emit(objM11087R, cVar) == objM33856d) {
                    return objM33856d;
                }
            }
        }
    }

    @Override // p559T8.AbstractSharedFlow
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public SharedFlow5[] mo11092g(int size) {
        return new SharedFlow5[size];
    }

    /* JADX INFO: renamed from: B */
    public final void m11072B() {
        Object[] objArr = this.buffer;
        Intrinsics3.m34264d(objArr);
        SharedFlow4.m11104g(objArr, m11077H(), null);
        this.bufferSize--;
        long jM11077H = m11077H() + 1;
        if (this.replayIndex < jM11077H) {
            this.replayIndex = jM11077H;
        }
        if (this.minCollectorIndex < jM11077H) {
            m11096y(jM11077H);
        }
    }

    /* JADX INFO: renamed from: D */
    public final Object m11073D(T t10, Continuation<? super Unit> continuation) {
        Continuation<Unit>[] continuationArrM11075F;
        a aVar;
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        Continuation<Unit>[] continuationArrM11075F2 = AbstractSharedFlow2.f10161a;
        synchronized (this) {
            try {
                if (m11084O(t10)) {
                    Result2.Companion companion = Result2.INSTANCE;
                    cancellableContinuationImpl5.resumeWith(Result2.m27668a(Unit.f31232a));
                    continuationArrM11075F = m11075F(continuationArrM11075F2);
                    aVar = null;
                } else {
                    a aVar2 = new a(this, ((long) m11082M()) + m11077H(), t10, cancellableContinuationImpl5);
                    m11074E(aVar2);
                    this.queueSize++;
                    if (this.bufferCapacity == 0) {
                        continuationArrM11075F2 = m11075F(continuationArrM11075F2);
                    }
                    continuationArrM11075F = continuationArrM11075F2;
                    aVar = aVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            CancellableContinuation3.m10008a(cancellableContinuationImpl5, aVar);
        }
        for (Continuation<Unit> continuation2 : continuationArrM11075F) {
            if (continuation2 != null) {
                Result2.Companion companion2 = Result2.INSTANCE;
                continuation2.resumeWith(Result2.m27668a(Unit.f31232a));
            }
        }
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9992w == Intrinsics2.m33856d() ? objM9992w : Unit.f31232a;
    }

    /* JADX INFO: renamed from: E */
    public final void m11074E(Object item) {
        int iM11082M = m11082M();
        Object[] objArrM11083N = this.buffer;
        if (objArrM11083N == null) {
            objArrM11083N = m11083N(null, 0, 2);
        } else if (iM11082M >= objArrM11083N.length) {
            objArrM11083N = m11083N(objArrM11083N, iM11082M, objArrM11083N.length * 2);
        }
        SharedFlow4.m11104g(objArrM11083N, m11077H() + ((long) iM11082M), item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [j7.d<e7.E>[]] */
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
    public final Continuation<Unit>[] m11075F(Continuation<Unit>[] resumesIn) {
        AbstractSharedFlow3[] abstractSharedFlow3Arr;
        SharedFlow5 sharedFlow5;
        Continuation<? super Unit> continuation;
        int length = resumesIn.length;
        if (this.nCollectors != 0 && (abstractSharedFlow3Arr = this.slots) != null) {
            int length2 = abstractSharedFlow3Arr.length;
            int i10 = 0;
            resumesIn = resumesIn;
            while (i10 < length2) {
                AbstractSharedFlow3 abstractSharedFlow3 = abstractSharedFlow3Arr[i10];
                if (abstractSharedFlow3 != null && (continuation = (sharedFlow5 = (SharedFlow5) abstractSharedFlow3).cont) != null && m11086Q(sharedFlow5) >= 0) {
                    int length3 = resumesIn.length;
                    resumesIn = resumesIn;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) resumesIn, Math.max(2, resumesIn.length * 2));
                        Intrinsics3.m34266f(objArrCopyOf, "copyOf(this, newSize)");
                        resumesIn = objArrCopyOf;
                    }
                    ((Continuation[]) resumesIn)[length] = continuation;
                    sharedFlow5.cont = null;
                    length++;
                }
                i10++;
                resumesIn = resumesIn;
            }
        }
        return (Continuation[]) resumesIn;
    }

    /* JADX INFO: renamed from: G */
    public final long m11076G() {
        return m11077H() + ((long) this.bufferSize);
    }

    /* JADX INFO: renamed from: H */
    public final long m11077H() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    /* JADX INFO: renamed from: I */
    public final T m11078I() {
        Object[] objArr = this.buffer;
        Intrinsics3.m34264d(objArr);
        return (T) SharedFlow4.m11103f(objArr, (this.replayIndex + ((long) m11081L())) - 1);
    }

    /* JADX INFO: renamed from: J */
    public final Object m11079J(long index) {
        Object[] objArr = this.buffer;
        Intrinsics3.m34264d(objArr);
        Object objM11103f = SharedFlow4.m11103f(objArr, index);
        return objM11103f instanceof a ? ((a) objM11103f).value : objM11103f;
    }

    /* JADX INFO: renamed from: K */
    public final long m11080K() {
        return m11077H() + ((long) this.bufferSize) + ((long) this.queueSize);
    }

    /* JADX INFO: renamed from: L */
    public final int m11081L() {
        return (int) ((m11077H() + ((long) this.bufferSize)) - this.replayIndex);
    }

    /* JADX INFO: renamed from: M */
    public final int m11082M() {
        return this.bufferSize + this.queueSize;
    }

    /* JADX INFO: renamed from: N */
    public final Object[] m11083N(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer == null) {
            return objArr;
        }
        long jM11077H = m11077H();
        for (int i10 = 0; i10 < curSize; i10++) {
            long j10 = ((long) i10) + jM11077H;
            SharedFlow4.m11104g(objArr, j10, SharedFlow4.m11103f(curBuffer, j10));
        }
        return objArr;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m11084O(T value) {
        if (getNCollectors() == 0) {
            return m11085P(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i10 = b.f9600a[this.onBufferOverflow.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
        }
        m11074E(value);
        int i11 = this.bufferSize + 1;
        this.bufferSize = i11;
        if (i11 > this.bufferCapacity) {
            m11072B();
        }
        if (m11081L() > this.replay) {
            m11088S(this.replayIndex + 1, this.minCollectorIndex, m11076G(), m11080K());
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m11085P(T value) {
        if (this.replay == 0) {
            return true;
        }
        m11074E(value);
        int i10 = this.bufferSize + 1;
        this.bufferSize = i10;
        if (i10 > this.replay) {
            m11072B();
        }
        this.minCollectorIndex = m11077H() + ((long) this.bufferSize);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final long m11086Q(SharedFlow5 slot) {
        long j10 = slot.index;
        if (j10 < m11076G()) {
            return j10;
        }
        if (this.bufferCapacity <= 0 && j10 <= m11077H() && this.queueSize != 0) {
            return j10;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: R */
    public final Object m11087R(SharedFlow5 slot) {
        Object obj;
        Continuation<Unit>[] continuationArrM11089T = AbstractSharedFlow2.f10161a;
        synchronized (this) {
            try {
                long jM11086Q = m11086Q(slot);
                if (jM11086Q < 0) {
                    obj = SharedFlow4.f9608a;
                } else {
                    long j10 = slot.index;
                    Object objM11079J = m11079J(jM11086Q);
                    slot.index = jM11086Q + 1;
                    continuationArrM11089T = m11089T(j10);
                    obj = objM11079J;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM11089T) {
            if (continuation != null) {
                Result2.Companion companion = Result2.INSTANCE;
                continuation.resumeWith(Result2.m27668a(Unit.f31232a));
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: S */
    public final void m11088S(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jM11077H = m11077H(); jM11077H < jMin; jM11077H++) {
            Object[] objArr = this.buffer;
            Intrinsics3.m34264d(objArr);
            SharedFlow4.m11104g(objArr, jM11077H, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    /* JADX INFO: renamed from: T */
    public final Continuation<Unit>[] m11089T(long oldIndex) {
        long j10;
        long j11;
        long j12;
        AbstractSharedFlow3[] abstractSharedFlow3Arr;
        if (oldIndex > this.minCollectorIndex) {
            return AbstractSharedFlow2.f10161a;
        }
        long jM11077H = m11077H();
        long j13 = ((long) this.bufferSize) + jM11077H;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j13++;
        }
        if (this.nCollectors != 0 && (abstractSharedFlow3Arr = this.slots) != null) {
            for (AbstractSharedFlow3 abstractSharedFlow3 : abstractSharedFlow3Arr) {
                if (abstractSharedFlow3 != null) {
                    long j14 = ((SharedFlow5) abstractSharedFlow3).index;
                    if (j14 >= 0 && j14 < j13) {
                        j13 = j14;
                    }
                }
            }
        }
        if (j13 <= this.minCollectorIndex) {
            return AbstractSharedFlow2.f10161a;
        }
        long jM11076G = m11076G();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jM11076G - j13))) : this.queueSize;
        Continuation<Unit>[] continuationArr = AbstractSharedFlow2.f10161a;
        long j15 = ((long) this.queueSize) + jM11076G;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.buffer;
            Intrinsics3.m34264d(objArr);
            long j16 = jM11076G;
            int i10 = 0;
            while (true) {
                if (jM11076G >= j15) {
                    j10 = j13;
                    j11 = j15;
                    break;
                }
                Object objM11103f = SharedFlow4.m11103f(objArr, jM11076G);
                j10 = j13;
                Symbol symbol = SharedFlow4.f9608a;
                if (objM11103f != symbol) {
                    Intrinsics3.m34265e(objM11103f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objM11103f;
                    int i11 = i10 + 1;
                    j11 = j15;
                    continuationArr[i10] = aVar.cont;
                    SharedFlow4.m11104g(objArr, jM11076G, symbol);
                    SharedFlow4.m11104g(objArr, j16, aVar.value);
                    j12 = 1;
                    j16++;
                    if (i11 >= iMin) {
                        break;
                    }
                    i10 = i11;
                } else {
                    j11 = j15;
                    j12 = 1;
                }
                jM11076G += j12;
                j13 = j10;
                j15 = j11;
            }
            jM11076G = j16;
        } else {
            j10 = j13;
            j11 = j15;
        }
        int i12 = (int) (jM11076G - jM11077H);
        long j17 = getNCollectors() == 0 ? jM11076G : j10;
        long jMax = Math.max(this.replayIndex, jM11076G - ((long) Math.min(this.replay, i12)));
        if (this.bufferCapacity == 0 && jMax < j11) {
            Object[] objArr2 = this.buffer;
            Intrinsics3.m34264d(objArr2);
            if (Intrinsics3.m34262b(SharedFlow4.m11103f(objArr2, jMax), SharedFlow4.f9608a)) {
                jM11076G++;
                jMax++;
            }
        }
        m11088S(jMax, j17, jM11076G, j11);
        m11095w();
        return (continuationArr.length == 0) ^ true ? m11075F(continuationArr) : continuationArr;
    }

    /* JADX INFO: renamed from: U */
    public final long m11090U() {
        long j10 = this.replayIndex;
        if (j10 < this.minCollectorIndex) {
            this.minCollectorIndex = j10;
        }
        return j10;
    }

    @Override // p189S8.SharedFlow
    /* JADX INFO: renamed from: a */
    public boolean mo11057a(T value) {
        int i10;
        boolean z9;
        Continuation<Unit>[] continuationArrM11075F = AbstractSharedFlow2.f10161a;
        synchronized (this) {
            if (m11084O(value)) {
                continuationArrM11075F = m11075F(continuationArrM11075F);
                z9 = true;
            } else {
                z9 = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM11075F) {
            if (continuation != null) {
                Result2.Companion companion = Result2.INSTANCE;
                continuation.resumeWith(Result2.m27668a(Unit.f31232a));
            }
        }
        return z9;
    }

    @Override // p559T8.ChannelFlow5
    /* JADX INFO: renamed from: b */
    public Flow3<T> mo11058b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return SharedFlow4.m11102e(this, context, capacity, onBufferOverflow);
    }

    @Override // p189S8.SharedFlow2, p189S8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<?> continuation) {
        return m11070x(this, flowCollector, continuation);
    }

    @Override // p189S8.FlowCollector
    public Object emit(T t10, Continuation<? super Unit> continuation) {
        return m11059C(this, t10, continuation);
    }

    /* JADX INFO: renamed from: u */
    public final Object m11093u(SharedFlow5 sharedFlow5, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        synchronized (this) {
            try {
                if (m11086Q(sharedFlow5) < 0) {
                    sharedFlow5.cont = cancellableContinuationImpl5;
                } else {
                    Result2.Companion companion = Result2.INSTANCE;
                    cancellableContinuationImpl5.resumeWith(Result2.m27668a(Unit.f31232a));
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9992w == Intrinsics2.m33856d() ? objM9992w : Unit.f31232a;
    }

    /* JADX INFO: renamed from: v */
    public final void m11094v(a emitter) {
        synchronized (this) {
            if (emitter.index < m11077H()) {
                return;
            }
            Object[] objArr = this.buffer;
            Intrinsics3.m34264d(objArr);
            if (SharedFlow4.m11103f(objArr, emitter.index) != emitter) {
                return;
            }
            SharedFlow4.m11104g(objArr, emitter.index, SharedFlow4.f9608a);
            m11095w();
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m11095w() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            Intrinsics3.m34264d(objArr);
            while (this.queueSize > 0 && SharedFlow4.m11103f(objArr, (m11077H() + ((long) m11082M())) - 1) == SharedFlow4.f9608a) {
                this.queueSize--;
                SharedFlow4.m11104g(objArr, m11077H() + ((long) m11082M()), null);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m11096y(long newHead) {
        AbstractSharedFlow3[] abstractSharedFlow3Arr;
        if (this.nCollectors != 0 && (abstractSharedFlow3Arr = this.slots) != null) {
            for (AbstractSharedFlow3 abstractSharedFlow3 : abstractSharedFlow3Arr) {
                if (abstractSharedFlow3 != null) {
                    SharedFlow5 sharedFlow5 = (SharedFlow5) abstractSharedFlow3;
                    long j10 = sharedFlow5.index;
                    if (j10 >= 0 && j10 < newHead) {
                        sharedFlow5.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    @Override // p559T8.AbstractSharedFlow
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public SharedFlow5 mo11091f() {
        return new SharedFlow5();
    }
}
