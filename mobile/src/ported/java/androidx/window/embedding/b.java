package androidx.window.embedding;

/** R8$$SyntheticClass */
public final class b implements java.util.function.Predicate {
    public final androidx.window.embedding.SplitRule a;

    public b(androidx.window.embedding.SplitRule splitRule) {
        this.a = splitRule;
    }

    public final boolean test(Object object) {
        androidx.window.embedding.SplitRule splitRule = this.a;
        android.view.WindowMetrics windowMetrics = (android.view.WindowMetrics) object;
        return androidx.window.embedding.EmbeddingAdapter.e(splitRule, windowMetrics);
    }
}
