package androidx.lifecycle;

/** ViewModel.kt */
public final class CloseableCoroutineScope implements java.io.Closeable, X7.G {
    private final r6.g coroutineContext;

    public CloseableCoroutineScope(r6.g context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.coroutineContext = context;
    }

    public void close() {
        r6.g item = this.getCoroutineContext();
        X7.r0.d(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }

    public r6.g getCoroutineContext() {
        return this.coroutineContext;
    }
}
