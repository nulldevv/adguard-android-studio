package p243a8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p233Z7.BufferOverflow;
import p267c8.Symbol;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p520b8.AbstractSharedFlow;
import p520b8.ChannelFlow5;
import p520b8.NullSurrogate;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a8.x, reason: use source file name */
/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010)R*\u0010\n\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b.\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\tR\u0011\u00101\u001a\b\u0012\u0004\u0012\u00020\u0005008\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, m19802d2 = {"La8/x;", "T", "Lb8/a;", "La8/z;", "La8/o;", "", "Lb8/m;", "initialState", "<init>", "(Ljava/lang/Object;)V", "value", "", "a", "(Ljava/lang/Object;)Z", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "La8/f;", "collector", "", "collect", "(La8/f;Lr6/d;)Ljava/lang/Object;", "k", "()La8/z;", "", "size", "", "l", "(I)[La8/z;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "capacity", "LZ7/a;", "onBufferOverflow", "La8/e;", "b", "(Lr6/g;ILZ7/a;)La8/e;", "expectedState", "newState", "m", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "I", "sequence", "getValue", "()Ljava/lang/Object;", "setValue", "getValue$annotations", "()V", "Lkotlinx/atomicfu/AtomicRef;", "_state", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class StateFlow3<T> extends AbstractSharedFlow<StateFlow5> implements StateFlow<T>, Flow3, ChannelFlow5<T> {

    /* JADX INFO: renamed from: m */
    public static final AtomicReferenceFieldUpdater f7175m = AtomicReferenceFieldUpdater.newUpdater(StateFlow3.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int sequence;

    /* JADX INFO: renamed from: a8.x$a */
    /* JADX INFO: compiled from: StateFlow.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.StateFlowImpl", m24785f = "StateFlow.kt", m24786l = {384, 396, TypedValues.Cycle.TYPE_CURVE_FIT}, m24787m = "collect")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f7177e;

        /* JADX INFO: renamed from: i */
        public Object f7178i;

        /* JADX INFO: renamed from: j */
        public Object f7179j;

        /* JADX INFO: renamed from: k */
        public Object f7180k;

        /* JADX INFO: renamed from: l */
        public Object f7181l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f7182m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ StateFlow3<T> f7183n;

        /* JADX INFO: renamed from: o */
        public int f7184o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StateFlow3<T> stateFlow3, Continuation<? super a> continuation) {
            super(continuation);
            this.f7183n = stateFlow3;
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f7182m = obj;
            this.f7184o |= Integer.MIN_VALUE;
            return this.f7183n.collect(null, this);
        }
    }

    public StateFlow3(Object obj) {
        this._state = obj;
    }

    @Override // p243a8.SharedFlow
    /* JADX INFO: renamed from: a */
    public boolean mo8928a(T value) {
        setValue(value);
        return true;
    }

    @Override // p520b8.ChannelFlow5
    /* JADX INFO: renamed from: b */
    public Flow3<T> mo8929b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return StateFlow4.m8986d(this, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b3 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b3, B:40:0x00b8, B:50:0x00d9, B:52:0x00df, B:42:0x00be, B:46:0x00c5, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b3, B:40:0x00b8, B:50:0x00d9, B:52:0x00df, B:42:0x00be, B:46:0x00c5, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b3, B:40:0x00b8, B:50:0x00d9, B:52:0x00df, B:42:0x00be, B:46:0x00c5, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b3, B:40:0x00b8, B:50:0x00d9, B:52:0x00df, B:42:0x00be, B:46:0x00c5, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [b8.c] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [a8.z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [a8.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00dd -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ef -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p243a8.SharedFlow2, p243a8.Flow3
    public java.lang.Object collect(p243a8.FlowCollector<? super T> r11, p426r6.Continuation<?> r12) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p243a8.StateFlow3.collect(a8.f, r6.d):java.lang.Object");
    }

    @Override // p243a8.FlowCollector
    public Object emit(T t9, Continuation<? super Unit> continuation) {
        setValue(t9);
        return Unit.f18551a;
    }

    @Override // p243a8.StateFlow, p243a8.StateFlow2
    public T getValue() {
        Symbol symbol = NullSurrogate.f8389a;
        T t9 = (T) f7175m.get(this);
        if (t9 == symbol) {
            return null;
        }
        return t9;
    }

    @Override // p520b8.AbstractSharedFlow
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public StateFlow5 mo8962f() {
        return new StateFlow5();
    }

    @Override // p520b8.AbstractSharedFlow
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public StateFlow5[] mo8963g(int size) {
        return new StateFlow5[size];
    }

    /* JADX INFO: renamed from: m */
    public final boolean m8982m(Object expectedState, Object newState) {
        int i9;
        StateFlow5[] stateFlow5ArrM10073j;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7175m;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (expectedState != null && !Intrinsics.m19854a(obj, expectedState)) {
                return false;
            }
            if (Intrinsics.m19854a(obj, newState)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, newState);
            int i10 = this.sequence;
            if ((i10 & 1) != 0) {
                this.sequence = i10 + 2;
                return true;
            }
            int i11 = i10 + 1;
            this.sequence = i11;
            StateFlow5[] stateFlow5ArrM10073j2 = m10073j();
            Unit unit = Unit.f18551a;
            while (true) {
                StateFlow5[] stateFlow5Arr = stateFlow5ArrM10073j2;
                if (stateFlow5Arr != null) {
                    for (StateFlow5 stateFlow5 : stateFlow5Arr) {
                        if (stateFlow5 != null) {
                            stateFlow5.m8991g();
                        }
                    }
                }
                synchronized (this) {
                    i9 = this.sequence;
                    if (i9 == i11) {
                        this.sequence = i11 + 1;
                        return true;
                    }
                    stateFlow5ArrM10073j = m10073j();
                    Unit unit2 = Unit.f18551a;
                }
                stateFlow5ArrM10073j2 = stateFlow5ArrM10073j;
                i11 = i9;
            }
        }
    }

    @Override // p243a8.StateFlow
    public void setValue(T t9) {
        if (t9 == null) {
            t9 = (T) NullSurrogate.f8389a;
        }
        m8982m(null, t9);
    }
}
