package androidx.window.embedding;

/** R8$$SyntheticClass */
public final class c implements java.util.function.Predicate {
    public final androidx.window.embedding.EmbeddingAdapter a;
    public final java.util.Set b;

    public c(androidx.window.embedding.EmbeddingAdapter embeddingAdapter, java.util.Set set) {
        this.a = embeddingAdapter;
        this.b = set;
    }

    public final boolean test(Object object) {
        androidx.window.embedding.EmbeddingAdapter embeddingAdapter = this.a;
        java.util.Set set = this.b;
        android.util.Pair pair = (android.util.Pair) object;
        return androidx.window.embedding.EmbeddingAdapter.a(embeddingAdapter, set, pair);
    }
}
