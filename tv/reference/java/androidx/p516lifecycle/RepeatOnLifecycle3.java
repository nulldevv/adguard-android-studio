package androidx.p516lifecycle;

import p215X7.CoroutineScope;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, reason: use source file name */
/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
@DebugMetadata(m24784c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", m24785f = "RepeatOnLifecycle.kt", m24786l = {111}, m24787m = "invokeSuspend")
public final class RepeatOnLifecycle3 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RepeatOnLifecycle3(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super RepeatOnLifecycle3> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override // p446t6.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RepeatOnLifecycle3 repeatOnLifecycle3 = new RepeatOnLifecycle3(this.$block, continuation);
        repeatOnLifecycle3.L$0 = obj;
        return repeatOnLifecycle3;
    }

    @Override // p522kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RepeatOnLifecycle3) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
    }

    @Override // p446t6.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM23916d = Intrinsics3.m23916d();
        int i9 = this.label;
        if (i9 == 0) {
            Result3.m21617b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
            this.label = 1;
            if (function2.mo26418invoke(coroutineScope, this) == objM23916d) {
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
