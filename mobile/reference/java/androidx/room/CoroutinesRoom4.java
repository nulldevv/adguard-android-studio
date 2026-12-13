package androidx.room;

import java.util.concurrent.Callable;
import p159P8.CoroutineScope;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$execute$2, reason: use source file name */
/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m34209d2 = {"R", "LP8/G;", "kotlin.jvm.PlatformType", "<anonymous>"}, m34210k = 3, m34211mv = {1, 7, 1})
@DebugMetadata(m34385c = "androidx.room.CoroutinesRoom$Companion$execute$2", m34386f = "CoroutinesRoom.kt", m34387l = {}, m34388m = "invokeSuspend")
public final class CoroutinesRoom4<R> extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super R>, Object> {
    final /* synthetic */ Callable<R> $callable;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom4(Callable<R> callable, Continuation<? super CoroutinesRoom4> continuation) {
        super(2, continuation);
        this.$callable = callable;
    }

    @Override // p400l7.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutinesRoom4(this.$callable, continuation);
    }

    @Override // p568kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
        return ((CoroutinesRoom4) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
    }

    @Override // p400l7.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Intrinsics2.m33856d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Result3.m27673b(obj);
        return this.$callable.call();
    }
}
