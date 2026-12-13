package p407m3;

import p323e7.C8050b;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.n, reason: use source file name */
/* JADX INFO: compiled from: DefaultThreading.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"", "failure", "", "executorName", "Lkotlin/Function2;", "Le7/E;", "onUncaughtError", "a", "(Ljava/lang/Throwable;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "concurrency_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DefaultThreading {
    /* JADX INFO: renamed from: a */
    public static final void m35039a(Throwable failure, String executorName, Function2<? super Throwable, ? super String, Unit> onUncaughtError) {
        Intrinsics3.m34267g(failure, "failure");
        Intrinsics3.m34267g(executorName, "executorName");
        Intrinsics3.m34267g(onUncaughtError, "onUncaughtError");
        try {
            onUncaughtError.mo40893invoke(failure, executorName);
        } catch (Throwable th) {
            C8050b.m27653a(th, failure);
            try {
                C9597q.m35042c(th, executorName);
            } catch (Throwable unused) {
            }
        }
    }
}
