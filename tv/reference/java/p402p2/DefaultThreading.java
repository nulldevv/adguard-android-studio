package p402p2;

import p376m6.C6618b;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.m, reason: use source file name */
/* JADX INFO: compiled from: DefaultThreading.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"", "failure", "", "executorName", "Lkotlin/Function2;", "Lm6/E;", "onUncaughtError", "a", "(Ljava/lang/Throwable;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "concurrency_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DefaultThreading {
    /* JADX INFO: renamed from: a */
    public static final void m23056a(Throwable failure, String executorName, Function2<? super Throwable, ? super String, Unit> onUncaughtError) {
        Intrinsics.m19859f(failure, "failure");
        Intrinsics.m19859f(executorName, "executorName");
        Intrinsics.m19859f(onUncaughtError, "onUncaughtError");
        try {
            onUncaughtError.mo26418invoke(failure, executorName);
        } catch (Throwable th) {
            C6618b.m21597a(th, failure);
            try {
                C6875p.m23059c(th, executorName);
            } catch (Throwable unused) {
            }
        }
    }
}
