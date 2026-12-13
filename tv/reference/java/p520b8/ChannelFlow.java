package p520b8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import p215X7.CoroutineScope;
import p215X7.CoroutineScope2;
import p215X7.CoroutineStart;
import p215X7.DebugStrings;
import p233Z7.BufferOverflow;
import p233Z7.Channel7;
import p233Z7.Produce;
import p233Z7.Produce3;
import p243a8.C2057g;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Result3;
import p376m6.Unit;
import p386n6._Collections;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b8.d, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H¤@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R9\u0010*\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120&\u0012\u0006\u0012\u0004\u0018\u00010'0%8@X\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m19802d2 = {"Lb8/d;", "T", "Lb8/m;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "<init>", "(Lr6/g;ILZ7/a;)V", "La8/e;", "b", "(Lr6/g;ILZ7/a;)La8/e;", "f", "(Lr6/g;ILZ7/a;)Lb8/d;", "LZ7/r;", Action.SCOPE_ATTRIBUTE, "Lm6/E;", "e", "(LZ7/r;Lr6/d;)Ljava/lang/Object;", "LX7/G;", "LZ7/t;", IntegerTokenConverter.CONVERTER_KEY, "(LX7/G;)LZ7/t;", "La8/f;", "collector", "collect", "(La8/f;Lr6/d;)Ljava/lang/Object;", "", "c", "()Ljava/lang/String;", "toString", "Lr6/g;", "I", "j", "LZ7/a;", "Lkotlin/Function2;", "Lr6/d;", "", "g", "()Lkotlin/jvm/functions/Function2;", "collectToFun", "h", "()I", "produceCapacity", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class ChannelFlow<T> implements ChannelFlow5<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final BufferOverflow onBufferOverflow;

    /* JADX INFO: renamed from: b8.d$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m24785f = "ChannelFlow.kt", m24786l = {123}, m24787m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f8354e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f8355i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FlowCollector<T> f8356j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ChannelFlow<T> f8357k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(FlowCollector<? super T> flowCollector, ChannelFlow<T> channelFlow, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8356j = flowCollector;
            this.f8357k = channelFlow;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8356j, this.f8357k, continuation);
            aVar.f8355i = obj;
            return aVar;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.f8354e;
            if (i9 == 0) {
                Result3.m21617b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f8355i;
                FlowCollector<T> flowCollector = this.f8356j;
                Channel7<T> channel7M10078i = this.f8357k.m10078i(coroutineScope);
                this.f8354e = 1;
                if (C2057g.m8911e(flowCollector, channel7M10078i, this) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: b8.d$b */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "LZ7/r;", "it", "Lm6/E;", "<anonymous>", "(LZ7/r;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m24785f = "ChannelFlow.kt", m24786l = {60}, m24787m = "invokeSuspend")
    public static final class b extends ContinuationImpl6 implements Function2<Produce3<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f8358e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f8359i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ChannelFlow<T> f8360j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ChannelFlow<T> channelFlow, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8360j = channelFlow;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f8360j, continuation);
            bVar.f8359i = obj;
            return bVar;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo26418invoke(Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
            return ((b) create(produce3, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.f8358e;
            if (i9 == 0) {
                Result3.m21617b(obj);
                Produce3<? super T> produce3 = (Produce3) this.f8359i;
                ChannelFlow<T> channelFlow = this.f8360j;
                this.f8358e = 1;
                if (channelFlow.mo8904e(produce3, this) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
    }

    public ChannelFlow(CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow) {
        this.context = coroutineContext4;
        this.capacity = i9;
        this.onBufferOverflow = bufferOverflow;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ <T> Object m10074d(ChannelFlow<T> channelFlow, FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object objM7835b = CoroutineScope2.m7835b(new a(flowCollector, channelFlow, null), continuation);
        return objM7835b == Intrinsics3.m23916d() ? objM7835b : Unit.f18551a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // p520b8.ChannelFlow5
    /* JADX INFO: renamed from: b */
    public Flow3<T> mo8929b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        CoroutineContext4 coroutineContext4Plus = context.plus(this.context);
        if (onBufferOverflow == BufferOverflow.SUSPEND) {
            int i9 = this.capacity;
            if (i9 != -3) {
                if (capacity == -3) {
                    capacity = i9;
                } else if (i9 != -2) {
                    if (capacity == -2) {
                        capacity = i9;
                    } else {
                        capacity += i9;
                        if (capacity < 0) {
                            capacity = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            onBufferOverflow = this.onBufferOverflow;
        }
        return (Intrinsics.m19854a(coroutineContext4Plus, this.context) && capacity == this.capacity && onBufferOverflow == this.onBufferOverflow) ? this : mo8905f(coroutineContext4Plus, capacity, onBufferOverflow);
    }

    /* JADX INFO: renamed from: c */
    public String m10075c() {
        return null;
    }

    @Override // p243a8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        return m10074d(this, flowCollector, continuation);
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo8904e(Produce3<? super T> produce3, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: f */
    public abstract ChannelFlow<T> mo8905f(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow);

    /* JADX INFO: renamed from: g */
    public final Function2<Produce3<? super T>, Continuation<? super Unit>, Object> m10076g() {
        return new b(this, null);
    }

    /* JADX INFO: renamed from: h */
    public final int m10077h() {
        int i9 = this.capacity;
        if (i9 == -3) {
            return -2;
        }
        return i9;
    }

    /* JADX INFO: renamed from: i */
    public Channel7<T> m10078i(CoroutineScope scope) {
        return Produce.m8654c(scope, this.context, m10077h(), this.onBufferOverflow, CoroutineStart.ATOMIC, null, m10076g(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strM10075c = m10075c();
        if (strM10075c != null) {
            arrayList.add(strM10075c);
        }
        if (this.context != CoroutineContextImpl4.f20125e) {
            arrayList.add("context=" + this.context);
        }
        if (this.capacity != -3) {
            arrayList.add("capacity=" + this.capacity);
        }
        if (this.onBufferOverflow != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        return DebugStrings.m7841a(this) + '[' + _Collections.m21932v0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
