package androidx.core.view;

/** R8$$SyntheticClass */
public final class b implements androidx.core.util.Predicate {
    public final java.util.function.Predicate a;

    public b(java.util.function.Predicate predicate) {
        this.a = predicate;
    }

    public final boolean test(Object object) {
        java.util.function.Predicate predicate = this.a;
        android.content.ClipData.Item item = (android.content.ClipData.Item) object;
        return predicate.test((Object) item);
    }
}
