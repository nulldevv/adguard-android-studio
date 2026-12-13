package p189S8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p179R8.BufferOverflow;
import p179R8.Produce3;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p559T8.ChannelFlow;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: S8.b, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BR\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R9\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m34209d2 = {"LS8/b;", "T", "LS8/c;", "Lkotlin/Function2;", "LR8/r;", "Lj7/d;", "Le7/E;", "", "block", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function2;Lj7/g;ILR8/a;)V", Action.SCOPE_ATTRIBUTE, "e", "(LR8/r;Lj7/d;)Ljava/lang/Object;", "LT8/d;", "f", "(Lj7/g;ILR8/a;)LT8/d;", "l", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Builders3<T> extends Builders4<T> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function2<Produce3<? super T>, Continuation<? super Unit>, Object> block;

    /* JADX INFO: renamed from: S8.b$a */
    /* JADX INFO: compiled from: Builders.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.CallbackFlowBuilder", m34386f = "Builders.kt", m34387l = {334}, m34388m = "collectTo")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f9559e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9560i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Builders3<T> f9561j;

        /* JADX INFO: renamed from: k */
        public int f9562k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Builders3<T> builders3, Continuation<? super a> continuation) {
            super(continuation);
            this.f9561j = builders3;
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f9560i = obj;
            this.f9562k |= Integer.MIN_VALUE;
            return this.f9561j.mo11033e(null, this);
        }
    }

    public /* synthetic */ Builders3(Function2 function2, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i11 & 2) != 0 ? CoroutineContextImpl4.f36107e : coroutineContext4, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p189S8.Builders4, p559T8.ChannelFlow
    /* JADX INFO: renamed from: e */
    public Object mo11033e(Produce3<? super T> produce3, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9562k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9562k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f9560i;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = aVar.f9562k;
        if (i11 == 0) {
            Result3.m27673b(obj);
            aVar.f9559e = produce3;
            aVar.f9562k = 1;
            if (super.mo11033e(produce3, aVar) == objM33856d) {
                return objM33856d;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produce3 = (Produce3) aVar.f9559e;
            Result3.m27673b(obj);
        }
        if (produce3.mo10443m()) {
            return Unit.f31232a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // p559T8.ChannelFlow
    /* JADX INFO: renamed from: f */
    public ChannelFlow<T> mo11034f(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return new Builders3(this.block, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Builders3(Function2<? super Produce3<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow) {
        super(function2, coroutineContext4, i10, bufferOverflow);
        this.block = function2;
    }
}
