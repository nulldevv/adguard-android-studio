package androidx.window.embedding;

/** R8$$SyntheticClass */
public final class e implements java.util.function.Predicate {
    public final java.util.Set a;

    public e(java.util.Set set) {
        this.a = set;
    }

    public final boolean test(Object object) {
        java.util.Set set = this.a;
        android.app.Activity activity = (android.app.Activity) object;
        return androidx.window.embedding.EmbeddingAdapter.b(set, activity);
    }
}
