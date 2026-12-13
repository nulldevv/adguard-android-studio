package p233Z7;

import ch.qos.logback.core.CoreConstants;
import p016B6.InterfaceC0107a;
import p215X7.CancellableContinuation2;
import p215X7.CancellableContinuationImpl5;
import p215X7.CoroutineContext;
import p215X7.CoroutineScope;
import p215X7.CoroutineStart;
import p215X7.Job3;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Z7.p, reason: use source file name */
/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0096\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\u0004\u0018\u0001`\u00122*\b\u0001\u0010\u0003\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m19802d2 = {"LZ7/r;", "Lkotlin/Function0;", "Lm6/E;", "block", "a", "(LZ7/r;LB6/a;Lr6/d;)Ljava/lang/Object;", "E", "LX7/G;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "LX7/I;", "start", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", "Lkotlin/Function2;", "Lr6/d;", "", "LZ7/t;", "b", "(LX7/G;Lr6/g;ILZ7/a;LX7/I;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)LZ7/t;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Produce {

    /* JADX INFO: renamed from: Z7.p$a */
    /* JADX INFO: compiled from: Produce.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.channels.ProduceKt", m24785f = "Produce.kt", m24786l = {153}, m24787m = "awaitClose")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f6923e;

        /* JADX INFO: renamed from: i */
        public Object f6924i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f6925j;

        /* JADX INFO: renamed from: k */
        public int f6926k;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f6925j = obj;
            this.f6926k |= Integer.MIN_VALUE;
            return Produce.m8652a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: Z7.p$b */
    /* JADX INFO: compiled from: Produce.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CancellableContinuation2<Unit> f6927e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation2<? super Unit> cancellableContinuation2) {
            super(1);
            this.f6927e = cancellableContinuation2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            CancellableContinuation2<Unit> cancellableContinuation2 = this.f6927e;
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuation2.resumeWith(Result2.m21612a(Unit.f18551a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m8652a(Produce3<?> produce3, InterfaceC0107a<Unit> interfaceC0107a, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i9 = aVar.f6926k;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                aVar.f6926k = i9 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f6925j;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = aVar.f6926k;
        try {
            if (i10 == 0) {
                Result3.m21617b(obj);
                if (aVar.getContext().get(Job3.INSTANCE) != produce3) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                aVar.f6923e = produce3;
                aVar.f6924i = interfaceC0107a;
                aVar.f6926k = 1;
                CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(aVar), 1);
                cancellableContinuationImpl5.m7984z();
                produce3.mo8552k(new b(cancellableContinuationImpl5));
                Object objM7981w = cancellableContinuationImpl5.m7981w();
                if (objM7981w == Intrinsics3.m23916d()) {
                    DebugProbes2.m24795c(aVar);
                }
                if (objM7981w == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC0107a = (InterfaceC0107a) aVar.f6924i;
                Result3.m21617b(obj);
            }
            interfaceC0107a.invoke();
            return Unit.f18551a;
        } catch (Throwable th) {
            interfaceC0107a.invoke();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <E> Channel7<E> m8653b(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, Function1<? super Throwable, Unit> function1, Function2<? super Produce3<? super E>, ? super Continuation<? super Unit>, ? extends Object> function2) throws Throwable {
        Produce2 produce2 = new Produce2(CoroutineContext.m7814d(coroutineScope, coroutineContext4), Channel3.m8617b(i9, bufferOverflow, null, 4, null));
        if (function1 != null) {
            produce2.mo7986T(function1);
        }
        produce2.m7916I0(coroutineStart, produce2, function2);
        return produce2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Channel7 m8654c(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, Function1 function1, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext4 = CoroutineContextImpl4.f20125e;
        }
        CoroutineContext4 coroutineContext5 = coroutineContext4;
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        int i11 = i9;
        if ((i10 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if ((i10 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        if ((i10 & 16) != 0) {
            function1 = null;
        }
        return m8653b(coroutineScope, coroutineContext5, i11, bufferOverflow2, coroutineStart2, function1, function2);
    }
}
