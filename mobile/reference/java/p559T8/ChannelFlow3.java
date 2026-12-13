package p559T8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import p179R8.BufferOverflow;
import p179R8.Produce3;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T8.f, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001c\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m34209d2 = {"LT8/f;", "S", "T", "LT8/d;", "LS8/e;", "flow", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "<init>", "(LS8/e;Lj7/g;ILR8/a;)V", "LS8/f;", "collector", "Le7/E;", "m", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "LR8/r;", Action.SCOPE_ATTRIBUTE, "e", "(LR8/r;Lj7/d;)Ljava/lang/Object;", "collect", "", "toString", "()Ljava/lang/String;", "newContext", "l", "(LS8/f;Lj7/g;Lj7/d;)Ljava/lang/Object;", "k", "LS8/e;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class ChannelFlow3<S, T> extends ChannelFlow<T> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Flow3<S> flow;

    /* JADX INFO: renamed from: T8.f$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"S", "T", "LS8/f;", "it", "Le7/E;", "<anonymous>", "(LS8/f;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m34386f = "ChannelFlow.kt", m34387l = {SyslogConstants.LOG_LOCAL3}, m34388m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f10173e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f10174i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ChannelFlow3<S, T> f10175j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChannelFlow3<S, T> channelFlow3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10175j = channelFlow3;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f10175j, continuation);
            aVar.f10174i = obj;
            return aVar;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((a) create(flowCollector, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.f10173e;
            if (i10 == 0) {
                Result3.m27673b(obj);
                FlowCollector<? super T> flowCollector = (FlowCollector) this.f10174i;
                ChannelFlow3<S, T> channelFlow3 = this.f10175j;
                this.f10173e = 1;
                if (channelFlow3.mo11687m(flowCollector, this) == objM33856d) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlow3(Flow3<? extends S> flow3, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow) {
        super(coroutineContext4, i10, bufferOverflow);
        this.flow = flow3;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ <S, T> Object m11684j(ChannelFlow3<S, T> channelFlow3, FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        if (channelFlow3.capacity == -3) {
            CoroutineContext4 coroutineContext4 = continuation.getContext();
            CoroutineContext4 coroutineContext4Plus = coroutineContext4.plus(channelFlow3.ch.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String);
            if (Intrinsics3.m34262b(coroutineContext4Plus, coroutineContext4)) {
                Object objMo11687m = channelFlow3.mo11687m(flowCollector, continuation);
                return objMo11687m == Intrinsics2.m33856d() ? objMo11687m : Unit.f31232a;
            }
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics3.m34262b(coroutineContext4Plus.get(companion), coroutineContext4.get(companion))) {
                Object objM11686l = channelFlow3.m11686l(flowCollector, coroutineContext4Plus, continuation);
                return objM11686l == Intrinsics2.m33856d() ? objM11686l : Unit.f31232a;
            }
        }
        Object objCollect = super.collect(flowCollector, continuation);
        return objCollect == Intrinsics2.m33856d() ? objCollect : Unit.f31232a;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ <S, T> Object m11685k(ChannelFlow3<S, T> channelFlow3, Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
        Object objMo11687m = channelFlow3.mo11687m(new SendingCollector(produce3), continuation);
        return objMo11687m == Intrinsics2.m33856d() ? objMo11687m : Unit.f31232a;
    }

    @Override // p559T8.ChannelFlow, p189S8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        return m11684j(this, flowCollector, continuation);
    }

    @Override // p559T8.ChannelFlow
    /* JADX INFO: renamed from: e */
    public Object mo11033e(Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
        return m11685k(this, produce3, continuation);
    }

    /* JADX INFO: renamed from: l */
    public final Object m11686l(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4, Continuation<? super Unit> continuation) {
        Object objM11682c = ChannelFlow2.m11682c(coroutineContext4, ChannelFlow2.m11683d(flowCollector, continuation.getContext()), null, new a(this, null), continuation, 4, null);
        return objM11682c == Intrinsics2.m33856d() ? objM11682c : Unit.f31232a;
    }

    /* JADX INFO: renamed from: m */
    public abstract Object mo11687m(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation);

    @Override // p559T8.ChannelFlow
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
}
