package androidx.window.embedding;

/** R8$$SyntheticClass */
public final class a implements java.util.function.Predicate {
    public final java.util.Set a;

    public a(java.util.Set set) {
        this.a = set;
    }

    public final boolean test(Object object) {
        java.util.Set set = this.a;
        android.content.Intent intent = (android.content.Intent) object;
        return androidx.window.embedding.EmbeddingAdapter.c(set, intent);
    }
}
