package p559T8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import p159P8.CoroutineScope;
import p159P8.CoroutineScope2;
import p159P8.CoroutineStart;
import p159P8.DebugStrings;
import p179R8.BufferOverflow;
import p179R8.Channel7;
import p179R8.Produce;
import p179R8.Produce3;
import p189S8.C2018g;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Result3;
import p323e7.Unit;
import p334f7._Collections;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T8.d, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H¤@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R9\u0010*\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120&\u0012\u0006\u0012\u0004\u0018\u00010'0%8@X\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m34209d2 = {"LT8/d;", "T", "LT8/m;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "<init>", "(Lj7/g;ILR8/a;)V", "LS8/e;", "b", "(Lj7/g;ILR8/a;)LS8/e;", "f", "(Lj7/g;ILR8/a;)LT8/d;", "LR8/r;", Action.SCOPE_ATTRIBUTE, "Le7/E;", "e", "(LR8/r;Lj7/d;)Ljava/lang/Object;", "LP8/G;", "LR8/t;", IntegerTokenConverter.CONVERTER_KEY, "(LP8/G;)LR8/t;", "LS8/f;", "collector", "collect", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "", "c", "()Ljava/lang/String;", "toString", "Lj7/g;", "I", "j", "LR8/a;", "Lkotlin/Function2;", "Lj7/d;", "", "g", "()Lkotlin/jvm/functions/Function2;", "collectToFun", "h", "()I", "produceCapacity", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class ChannelFlow<T> implements ChannelFlow5<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final BufferOverflow onBufferOverflow;

    /* JADX INFO: renamed from: T8.d$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m34386f = "ChannelFlow.kt", m34387l = {123}, m34388m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f10165e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f10166i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FlowCollector<T> f10167j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ChannelFlow<T> f10168k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(FlowCollector<? super T> flowCollector, ChannelFlow<T> channelFlow, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10167j = flowCollector;
            this.f10168k = channelFlow;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f10167j, this.f10168k, continuation);
            aVar.f10166i = obj;
            return aVar;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.f10165e;
            if (i10 == 0) {
                Result3.m27673b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f10166i;
                FlowCollector<T> flowCollector = this.f10167j;
                Channel7<T> channel7M11679i = this.f10168k.m11679i(coroutineScope);
                this.f10165e = 1;
                if (C2018g.m11040e(flowCollector, channel7M11679i, this) == objM33856d) {
                    return objM33856d;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m27673b(obj);
            }
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T8.d$b */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "LR8/r;", "it", "Le7/E;", "<anonymous>", "(LR8/r;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m34386f = "ChannelFlow.kt", m34387l = {60}, m34388m = "invokeSuspend")
    public static final class b extends ContinuationImpl6 implements Function2<Produce3<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f10169e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f10170i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ChannelFlow<T> f10171j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ChannelFlow<T> channelFlow, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10171j = channelFlow;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f10171j, continuation);
            bVar.f10170i = obj;
            return bVar;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
            return ((b) create(produce3, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.f10169e;
            if (i10 == 0) {
                Result3.m27673b(obj);
                Produce3<? super T> produce3 = (Produce3) this.f10170i;
                ChannelFlow<T> channelFlow = this.f10171j;
                this.f10169e = 1;
                if (channelFlow.mo11033e(produce3, this) == objM33856d) {
                    return objM33856d;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m27673b(obj);
            }
            return Unit.f31232a;
        }
    }

    public ChannelFlow(CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow) {
        this.context = coroutineContext4;
        this.capacity = i10;
        this.onBufferOverflow = bufferOverflow;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ <T> Object m11675d(ChannelFlow<T> channelFlow, FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object objM9846b = CoroutineScope2.m9846b(new a(flowCollector, channelFlow, null), continuation);
        return objM9846b == Intrinsics2.m33856d() ? objM9846b : Unit.f31232a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // p559T8.ChannelFlow5
    /* JADX INFO: renamed from: b */
    public Flow3<T> mo11058b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        CoroutineContext4 coroutineContext4Plus = context.plus(this.context);
        if (onBufferOverflow == BufferOverflow.SUSPEND) {
            int i10 = this.capacity;
            if (i10 != -3) {
                if (capacity == -3) {
                    capacity = i10;
                } else if (i10 != -2) {
                    if (capacity == -2) {
                        capacity = i10;
                    } else {
                        capacity += i10;
                        if (capacity < 0) {
                            capacity = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            onBufferOverflow = this.onBufferOverflow;
        }
        return (Intrinsics3.m34262b(coroutineContext4Plus, this.context) && capacity == this.capacity && onBufferOverflow == this.onBufferOverflow) ? this : mo11034f(coroutineContext4Plus, capacity, onBufferOverflow);
    }

    /* JADX INFO: renamed from: c */
    public String m11676c() {
        return null;
    }

    @Override // p189S8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        return m11675d(this, flowCollector, continuation);
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo11033e(Produce3<? super T> produce3, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: f */
    public abstract ChannelFlow<T> mo11034f(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow);

    /* JADX INFO: renamed from: g */
    public final Function2<Produce3<? super T>, Continuation<? super Unit>, Object> m11677g() {
        return new b(this, null);
    }

    /* JADX INFO: renamed from: h */
    public final int m11678h() {
        int i10 = this.capacity;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public Channel7<T> m11679i(CoroutineScope scope) {
        return Produce.m10541c(scope, this.context, m11678h(), this.onBufferOverflow, CoroutineStart.ATOMIC, null, m11677g(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strM11676c = m11676c();
        if (strM11676c != null) {
            arrayList.add(strM11676c);
        }
        if (this.context != CoroutineContextImpl4.f36107e) {
            arrayList.add("context=" + this.context);
        }
        if (this.capacity != -3) {
            arrayList.add("capacity=" + this.capacity);
        }
        if (this.onBufferOverflow != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        return DebugStrings.m9852a(this) + '[' + _Collections.m28223u0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
