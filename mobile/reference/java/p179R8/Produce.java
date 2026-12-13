package p179R8;

import ch.qos.logback.core.CoreConstants;
import p159P8.CancellableContinuation2;
import p159P8.CancellableContinuationImpl5;
import p159P8.CoroutineContext;
import p159P8.CoroutineScope;
import p159P8.CoroutineStart;
import p159P8.Job3;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p400l7.DebugProbes2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: R8.p, reason: use source file name */
/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0096\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\u0004\u0018\u0001`\u00122*\b\u0001\u0010\u0003\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m34209d2 = {"LR8/r;", "Lkotlin/Function0;", "Le7/E;", "block", "a", "(LR8/r;Lt7/a;Lj7/d;)Ljava/lang/Object;", "E", "LP8/G;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "LP8/I;", "start", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", "Lkotlin/Function2;", "Lj7/d;", "", "LR8/t;", "b", "(LP8/G;Lj7/g;ILR8/a;LP8/I;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)LR8/t;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Produce {

    /* JADX INFO: renamed from: R8.p$a */
    /* JADX INFO: compiled from: Produce.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.channels.ProduceKt", m34386f = "Produce.kt", m34387l = {153}, m34388m = "awaitClose")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f8956e;

        /* JADX INFO: renamed from: i */
        public Object f8957i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f8958j;

        /* JADX INFO: renamed from: k */
        public int f8959k;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f8958j = obj;
            this.f8959k |= Integer.MIN_VALUE;
            return Produce.m10539a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: R8.p$b */
    /* JADX INFO: compiled from: Produce.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CancellableContinuation2<Unit> f8960e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation2<? super Unit> cancellableContinuation2) {
            super(1);
            this.f8960e = cancellableContinuation2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            CancellableContinuation2<Unit> cancellableContinuation2 = this.f8960e;
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuation2.resumeWith(Result2.m27668a(Unit.f31232a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m10539a(Produce3<?> produce3, InterfaceC10177a<Unit> interfaceC10177a, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f8959k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8959k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f8958j;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = aVar.f8959k;
        try {
            if (i11 == 0) {
                Result3.m27673b(obj);
                if (aVar.getContext().get(Job3.INSTANCE) != produce3) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                aVar.f8956e = produce3;
                aVar.f8957i = interfaceC10177a;
                aVar.f8959k = 1;
                CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(aVar), 1);
                cancellableContinuationImpl5.m9995z();
                produce3.mo10439k(new b(cancellableContinuationImpl5));
                Object objM9992w = cancellableContinuationImpl5.m9992w();
                if (objM9992w == Intrinsics2.m33856d()) {
                    DebugProbes2.m34396c(aVar);
                }
                if (objM9992w == objM33856d) {
                    return objM33856d;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC10177a = (InterfaceC10177a) aVar.f8957i;
                Result3.m27673b(obj);
            }
            interfaceC10177a.invoke();
            return Unit.f31232a;
        } catch (Throwable th) {
            interfaceC10177a.invoke();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <E> Channel7<E> m10540b(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, Function1<? super Throwable, Unit> function1, Function2<? super Produce3<? super E>, ? super Continuation<? super Unit>, ? extends Object> function2) throws Throwable {
        Produce2 produce2 = new Produce2(CoroutineContext.m9825d(coroutineScope, coroutineContext4), Channel3.m10504b(i10, bufferOverflow, null, 4, null));
        if (function1 != null) {
            produce2.mo9997X(function1);
        }
        produce2.m9927I0(coroutineStart, produce2, function2);
        return produce2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Channel7 m10541c(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, Function1 function1, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext4 = CoroutineContextImpl4.f36107e;
        }
        CoroutineContext4 coroutineContext5 = coroutineContext4;
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if ((i11 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        if ((i11 & 16) != 0) {
            function1 = null;
        }
        return m10540b(coroutineScope, coroutineContext5, i12, bufferOverflow2, coroutineStart2, function1, function2);
    }
}
