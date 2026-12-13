package androidx.room;

import java.util.concurrent.Callable;
import p215X7.CancellableContinuation2;
import p215X7.CoroutineScope;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$execute$4$job$1, reason: use source file name */
/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"R", "LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 7, 1})
@DebugMetadata(m24784c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", m24785f = "CoroutinesRoom.kt", m24786l = {}, m24787m = "invokeSuspend")
public final class CoroutinesRoom6 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Callable<R> $callable;
    final /* synthetic */ CancellableContinuation2<R> $continuation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesRoom6(Callable<R> callable, CancellableContinuation2<? super R> cancellableContinuation2, Continuation<? super CoroutinesRoom6> continuation) {
        super(2, continuation);
        this.$callable = callable;
        this.$continuation = cancellableContinuation2;
    }

    @Override // p446t6.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutinesRoom6(this.$callable, this.$continuation, continuation);
    }

    @Override // p522kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CoroutinesRoom6) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
    }

    @Override // p446t6.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Intrinsics3.m23916d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Result3.m21617b(obj);
        try {
            this.$continuation.resumeWith(Result2.m21612a(this.$callable.call()));
        } catch (Throwable th) {
            Continuation continuation = this.$continuation;
            Result2.Companion companion = Result2.INSTANCE;
            continuation.resumeWith(Result2.m21612a(Result3.m21616a(th)));
        }
        return Unit.f18551a;
    }
}
