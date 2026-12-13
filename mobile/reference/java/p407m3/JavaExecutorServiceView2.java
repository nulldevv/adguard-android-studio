package p407m3;

import java.util.concurrent.ExecutorService;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.u, reason: use source file name */
/* JADX INFO: compiled from: JavaExecutorServiceView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lm3/P;", "Ljava/util/concurrent/ExecutorService;", "a", "(Lm3/P;)Ljava/util/concurrent/ExecutorService;", "concurrency_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class JavaExecutorServiceView2 {
    /* JADX INFO: renamed from: a */
    public static final ExecutorService m35063a(WorkExecutor workExecutor) {
        Intrinsics3.m34267g(workExecutor, "<this>");
        return new JavaExecutorServiceView(workExecutor);
    }
}
