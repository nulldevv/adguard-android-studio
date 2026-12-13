package p402p2;

import java.util.concurrent.ExecutorService;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.t, reason: use source file name */
/* JADX INFO: compiled from: JavaExecutorServiceView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lp2/O;", "Ljava/util/concurrent/ExecutorService;", "a", "(Lp2/O;)Ljava/util/concurrent/ExecutorService;", "concurrency_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class JavaExecutorServiceView2 {
    /* JADX INFO: renamed from: a */
    public static final ExecutorService m23080a(WorkExecutor workExecutor) {
        Intrinsics.m19859f(workExecutor, "<this>");
        return new JavaExecutorServiceView(workExecutor);
    }
}
