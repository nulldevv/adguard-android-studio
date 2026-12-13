package androidx.room;

import java.util.concurrent.Callable;
import p159P8.CancellableContinuation2;
import p159P8.CoroutineScope;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$execute$4$job$1, reason: use source file name */
/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"R", "LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 7, 1})
@DebugMetadata(m34385c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", m34386f = "CoroutinesRoom.kt", m34387l = {}, m34388m = "invokeSuspend")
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

    @Override // p400l7.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutinesRoom6(this.$callable, this.$continuation, continuation);
    }

    @Override // p568kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CoroutinesRoom6) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
    }

    @Override // p400l7.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Intrinsics2.m33856d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Result3.m27673b(obj);
        try {
            this.$continuation.resumeWith(Result2.m27668a(this.$callable.call()));
        } catch (Throwable th) {
            Continuation continuation = this.$continuation;
            Result2.Companion companion = Result2.INSTANCE;
            continuation.resumeWith(Result2.m27668a(Result3.m27672a(th)));
        }
        return Unit.f31232a;
    }
}
