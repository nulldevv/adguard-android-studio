package androidx.p561activity.contextaware;

import android.content.Context;
import p159P8.CancellableContinuationImpl5;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.activity.contextaware.ContextAwareKt, reason: use source file name */
/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m34209d2 = {"R", "Landroidx/activity/contextaware/ContextAware;", "Lkotlin/Function1;", "Landroid/content/Context;", "onContextAvailable", "withContextAvailable", "(Landroidx/activity/contextaware/ContextAware;Lkotlin/jvm/functions/Function1;Lj7/d;)Ljava/lang/Object;", "activity_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class ContextAware2 {
    public static final <R> Object withContextAvailable(ContextAware contextAware, Function1<Context, R> function1, Continuation<R> continuation) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return function1.invoke(contextPeekAvailableContext);
        }
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        ContextAware4 contextAware4 = new ContextAware4(cancellableContinuationImpl5, function1);
        contextAware.addOnContextAvailableListener(contextAware4);
        cancellableContinuationImpl5.mo9961d(new ContextAware3(contextAware, contextAware4));
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9992w;
    }

    private static final <R> Object withContextAvailable$$forInline(ContextAware contextAware, Function1<Context, R> function1, Continuation<R> continuation) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return function1.invoke(contextPeekAvailableContext);
        }
        InlineMarker.m34260c(0);
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        ContextAware4 contextAware4 = new ContextAware4(cancellableContinuationImpl5, function1);
        contextAware.addOnContextAvailableListener(contextAware4);
        cancellableContinuationImpl5.mo9961d(new ContextAware3(contextAware, contextAware4));
        Unit unit = Unit.f31232a;
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        InlineMarker.m34260c(1);
        return objM9992w;
    }
}
