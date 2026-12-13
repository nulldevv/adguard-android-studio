package androidx.p515activity.contextaware;

import android.content.Context;
import p215X7.CancellableContinuationImpl5;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.activity.contextaware.ContextAwareKt, reason: use source file name */
/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m19802d2 = {"R", "Landroidx/activity/contextaware/ContextAware;", "Lkotlin/Function1;", "Landroid/content/Context;", "onContextAvailable", "withContextAvailable", "(Landroidx/activity/contextaware/ContextAware;Lkotlin/jvm/functions/Function1;Lr6/d;)Ljava/lang/Object;", "activity_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class ContextAware2 {
    public static final <R> Object withContextAvailable(ContextAware contextAware, Function1<Context, R> function1, Continuation<R> continuation) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return function1.invoke(contextPeekAvailableContext);
        }
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        ContextAware4 contextAware4 = new ContextAware4(cancellableContinuationImpl5, function1);
        contextAware.addOnContextAvailableListener(contextAware4);
        cancellableContinuationImpl5.mo7950b(new ContextAware3(contextAware, contextAware4));
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w;
    }

    private static final <R> Object withContextAvailable$$forInline(ContextAware contextAware, Function1<Context, R> function1, Continuation<R> continuation) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return function1.invoke(contextPeekAvailableContext);
        }
        InlineMarker.m19853c(0);
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        ContextAware4 contextAware4 = new ContextAware4(cancellableContinuationImpl5, function1);
        contextAware.addOnContextAvailableListener(contextAware4);
        cancellableContinuationImpl5.mo7950b(new ContextAware3(contextAware, contextAware4));
        Unit unit = Unit.f18551a;
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        InlineMarker.m19853c(1);
        return objM7981w;
    }
}
