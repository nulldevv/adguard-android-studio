package p159P8;

import java.util.concurrent.Executor;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.f0, reason: use source file name */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003*\f\b\u0007\u0010\u0005\"\u00020\u00042\u00020\u0004¨\u0006\u0006"}, m34209d2 = {"Ljava/util/concurrent/Executor;", "LP8/D;", "a", "(Ljava/util/concurrent/Executor;)LP8/D;", "LP8/d0;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Executors4 {
    /* JADX INFO: renamed from: a */
    public static final CoroutineDispatcher m9950a(Executor executor) {
        CoroutineDispatcher coroutineDispatcher;
        Executors executors = executor instanceof Executors ? (Executors) executor : null;
        return (executors == null || (coroutineDispatcher = executors.dispatcher) == null) ? new Executors3(executor) : coroutineDispatcher;
    }
}
