package p243a8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p233Z7.BufferOverflow;
import p233Z7.Produce3;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p520b8.ChannelFlow;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: a8.b, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BR\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R9\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m19802d2 = {"La8/b;", "T", "La8/c;", "Lkotlin/Function2;", "LZ7/r;", "Lr6/d;", "Lm6/E;", "", "block", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function2;Lr6/g;ILZ7/a;)V", Action.SCOPE_ATTRIBUTE, "e", "(LZ7/r;Lr6/d;)Ljava/lang/Object;", "Lb8/d;", "f", "(Lr6/g;ILZ7/a;)Lb8/d;", "l", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Builders3<T> extends Builders4<T> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function2<Produce3<? super T>, Continuation<? super Unit>, Object> block;

    /* JADX INFO: renamed from: a8.b$a */
    /* JADX INFO: compiled from: Builders.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.CallbackFlowBuilder", m24785f = "Builders.kt", m24786l = {334}, m24787m = "collectTo")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f7123e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f7124i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Builders3<T> f7125j;

        /* JADX INFO: renamed from: k */
        public int f7126k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Builders3<T> builders3, Continuation<? super a> continuation) {
            super(continuation);
            this.f7125j = builders3;
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f7124i = obj;
            this.f7126k |= Integer.MIN_VALUE;
            return this.f7125j.mo8904e(null, this);
        }
    }

    public /* synthetic */ Builders3(Function2 function2, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i10 & 2) != 0 ? CoroutineContextImpl4.f20125e : coroutineContext4, (i10 & 4) != 0 ? -2 : i9, (i10 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p243a8.Builders4, p520b8.ChannelFlow
    /* JADX INFO: renamed from: e */
    public Object mo8904e(Produce3<? super T> produce3, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i9 = aVar.f7126k;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                aVar.f7126k = i9 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f7124i;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = aVar.f7126k;
        if (i10 == 0) {
            Result3.m21617b(obj);
            aVar.f7123e = produce3;
            aVar.f7126k = 1;
            if (super.mo8904e(produce3, aVar) == objM23916d) {
                return objM23916d;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produce3 = (Produce3) aVar.f7123e;
            Result3.m21617b(obj);
        }
        if (produce3.mo8557n()) {
            return Unit.f18551a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // p520b8.ChannelFlow
    /* JADX INFO: renamed from: f */
    public ChannelFlow<T> mo8905f(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return new Builders3(this.block, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Builders3(Function2<? super Produce3<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow) {
        super(function2, coroutineContext4, i9, bufferOverflow);
        this.block = function2;
    }
}
