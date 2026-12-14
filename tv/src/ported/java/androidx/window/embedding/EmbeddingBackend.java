package androidx.window.embedding;

/** EmbeddingBackend.kt */
public interface EmbeddingBackend {
    java.util.Set getSplitRules();

    boolean isSplitSupported();

    void registerRule(androidx.window.embedding.EmbeddingRule embeddingRule);

    void registerSplitListenerForActivity(android.app.Activity activity, java.util.concurrent.Executor executor, androidx.core.util.Consumer consumer);

    void setSplitRules(java.util.Set set);

    void unregisterRule(androidx.window.embedding.EmbeddingRule embeddingRule);

    void unregisterSplitListenerForActivity(androidx.core.util.Consumer consumer);
}
