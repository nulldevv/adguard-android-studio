package androidx.lifecycle;

/** ViewModel.kt */
public final class CloseableCoroutineScope implements java.io.Closeable, P8.G {
    private final j7.g coroutineContext;

    public CloseableCoroutineScope(j7.g context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.coroutineContext = context;
    }

    public void close() {
        j7.g item = this.getCoroutineContext();
        P8.r0.d(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }

    public j7.g getCoroutineContext() {
        return this.coroutineContext;
    }
}
