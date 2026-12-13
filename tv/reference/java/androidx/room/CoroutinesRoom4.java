package androidx.room;

import java.util.concurrent.Callable;
import p215X7.CoroutineScope;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$execute$2, reason: use source file name */
/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m19802d2 = {"R", "LX7/G;", "kotlin.jvm.PlatformType", "<anonymous>"}, m19803k = 3, m19804mv = {1, 7, 1})
@DebugMetadata(m24784c = "androidx.room.CoroutinesRoom$Companion$execute$2", m24785f = "CoroutinesRoom.kt", m24786l = {}, m24787m = "invokeSuspend")
public final class CoroutinesRoom4<R> extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super R>, Object> {
    final /* synthetic */ Callable<R> $callable;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom4(Callable<R> callable, Continuation<? super CoroutinesRoom4> continuation) {
        super(2, continuation);
        this.$callable = callable;
    }

    @Override // p446t6.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutinesRoom4(this.$callable, continuation);
    }

    @Override // p522kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
        return ((CoroutinesRoom4) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
    }

    @Override // p446t6.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Intrinsics3.m23916d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Result3.m21617b(obj);
        return this.$callable.call();
    }
}
