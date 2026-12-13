package p520b8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import p233Z7.BufferOverflow;
import p233Z7.Produce3;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b8.f, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001c\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m19802d2 = {"Lb8/f;", "S", "T", "Lb8/d;", "La8/e;", "flow", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "<init>", "(La8/e;Lr6/g;ILZ7/a;)V", "La8/f;", "collector", "Lm6/E;", "m", "(La8/f;Lr6/d;)Ljava/lang/Object;", "LZ7/r;", Action.SCOPE_ATTRIBUTE, "e", "(LZ7/r;Lr6/d;)Ljava/lang/Object;", "collect", "", "toString", "()Ljava/lang/String;", "newContext", "l", "(La8/f;Lr6/g;Lr6/d;)Ljava/lang/Object;", "k", "La8/e;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class ChannelFlow3<S, T> extends ChannelFlow<T> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Flow3<S> flow;

    /* JADX INFO: renamed from: b8.f$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"S", "T", "La8/f;", "it", "Lm6/E;", "<anonymous>", "(La8/f;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m24785f = "ChannelFlow.kt", m24786l = {SyslogConstants.LOG_LOCAL3}, m24787m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f8362e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f8363i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ChannelFlow3<S, T> f8364j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChannelFlow3<S, T> channelFlow3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8364j = channelFlow3;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8364j, continuation);
            aVar.f8363i = obj;
            return aVar;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo26418invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((a) create(flowCollector, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.f8362e;
            if (i9 == 0) {
                Result3.m21617b(obj);
                FlowCollector<? super T> flowCollector = (FlowCollector) this.f8363i;
                ChannelFlow3<S, T> channelFlow3 = this.f8364j;
                this.f8362e = 1;
                if (channelFlow3.mo10086m(flowCollector, this) == objM23916d) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlow3(Flow3<? extends S> flow3, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow) {
        super(coroutineContext4, i9, bufferOverflow);
        this.flow = flow3;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ <S, T> Object m10083j(ChannelFlow3<S, T> channelFlow3, FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        if (channelFlow3.capacity == -3) {
            CoroutineContext4 coroutineContext4 = continuation.getContext();
            CoroutineContext4 coroutineContext4Plus = coroutineContext4.plus(channelFlow3.ch.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String);
            if (Intrinsics.m19854a(coroutineContext4Plus, coroutineContext4)) {
                Object objMo10086m = channelFlow3.mo10086m(flowCollector, continuation);
                return objMo10086m == Intrinsics3.m23916d() ? objMo10086m : Unit.f18551a;
            }
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.m19854a(coroutineContext4Plus.get(companion), coroutineContext4.get(companion))) {
                Object objM10085l = channelFlow3.m10085l(flowCollector, coroutineContext4Plus, continuation);
                return objM10085l == Intrinsics3.m23916d() ? objM10085l : Unit.f18551a;
            }
        }
        Object objCollect = super.collect(flowCollector, continuation);
        return objCollect == Intrinsics3.m23916d() ? objCollect : Unit.f18551a;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ <S, T> Object m10084k(ChannelFlow3<S, T> channelFlow3, Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
        Object objMo10086m = channelFlow3.mo10086m(new SendingCollector(produce3), continuation);
        return objMo10086m == Intrinsics3.m23916d() ? objMo10086m : Unit.f18551a;
    }

    @Override // p520b8.ChannelFlow, p243a8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        return m10083j(this, flowCollector, continuation);
    }

    @Override // p520b8.ChannelFlow
    /* JADX INFO: renamed from: e */
    public Object mo8904e(Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
        return m10084k(this, produce3, continuation);
    }

    /* JADX INFO: renamed from: l */
    public final Object m10085l(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4, Continuation<? super Unit> continuation) {
        Object objM10081c = ChannelFlow2.m10081c(coroutineContext4, ChannelFlow2.m10082d(flowCollector, continuation.getContext()), null, new a(this, null), continuation, 4, null);
        return objM10081c == Intrinsics3.m23916d() ? objM10081c : Unit.f18551a;
    }

    /* JADX INFO: renamed from: m */
    public abstract Object mo10086m(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation);

    @Override // p520b8.ChannelFlow
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
}
