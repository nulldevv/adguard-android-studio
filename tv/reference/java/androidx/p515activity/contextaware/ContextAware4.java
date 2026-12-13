package androidx.p515activity.contextaware;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p215X7.CancellableContinuation2;
import p376m6.Result2;
import p376m6.Result3;
import p426r6.Continuation;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1, reason: use source file name */
/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"androidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$listener$1", "Landroidx/activity/contextaware/OnContextAvailableListener;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "onContextAvailable", "(Landroid/content/Context;)V", "activity_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class ContextAware4 implements OnContextAvailableListener {
    final /* synthetic */ CancellableContinuation2<R> $co;
    final /* synthetic */ Function1<Context, R> $onContextAvailable;

    public ContextAware4(CancellableContinuation2<R> cancellableContinuation2, Function1<Context, R> function1) {
        this.$co = cancellableContinuation2;
        this.$onContextAvailable = function1;
    }

    @Override // androidx.p515activity.contextaware.OnContextAvailableListener
    public void onContextAvailable(Context context) {
        Object objM21612a;
        Intrinsics.m19859f(context, "context");
        Continuation continuation = this.$co;
        Function1<Context, R> function1 = this.$onContextAvailable;
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM21612a = Result2.m21612a(function1.invoke(context));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Result3.m21616a(th));
        }
        continuation.resumeWith(objM21612a);
    }
}
