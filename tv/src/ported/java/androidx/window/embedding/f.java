package androidx.window.embedding;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper e;
    public final java.util.List i;

    public f(androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper splitListenerWrapper, java.util.List list) {
        this.e = splitListenerWrapper;
        this.i = list;
    }

    public final void run() {
        androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper splitListenerWrapper = this.e;
        java.util.List list = this.i;
        androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper.a(splitListenerWrapper, list);
    }
}
