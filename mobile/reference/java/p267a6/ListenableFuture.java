package p267a6;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: a6.a, reason: use source file name */
/* JADX INFO: compiled from: ListenableFuture.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ListenableFuture<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
