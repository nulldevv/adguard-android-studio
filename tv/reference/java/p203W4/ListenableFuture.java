package p203W4;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: W4.a, reason: use source file name */
/* JADX INFO: compiled from: ListenableFuture.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ListenableFuture<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
