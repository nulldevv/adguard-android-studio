package p402p2;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.u, reason: use source file name */
/* JADX INFO: compiled from: KitReportingExecution.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "T", "Lp2/K;", "Lkotlin/Function0;", "block", "a", "(Lp2/K;LB6/a;)Ljava/lang/Object;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KitReportingExecution {
    /* JADX INFO: renamed from: a */
    public static final <T> T m23081a(SerialWorkExecutor serialWorkExecutor, InterfaceC0107a<? extends T> block) {
        Intrinsics.m19859f(serialWorkExecutor, "<this>");
        Intrinsics.m19859f(block, "block");
        return (T) ReportedFailures.m22956a(serialWorkExecutor, block);
    }
}
