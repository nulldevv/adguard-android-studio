package p407m3;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.v, reason: use source file name */
/* JADX INFO: compiled from: KitReportingExecution.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"", "T", "Lm3/L;", "Lkotlin/Function0;", "block", "a", "(Lm3/L;Lt7/a;)Ljava/lang/Object;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KitReportingExecution {
    /* JADX INFO: renamed from: a */
    public static final <T> T m35064a(SerialWorkExecutor serialWorkExecutor, InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(serialWorkExecutor, "<this>");
        Intrinsics3.m34267g(block, "block");
        return (T) ReportedFailures.m34937a(serialWorkExecutor, block);
    }
}
