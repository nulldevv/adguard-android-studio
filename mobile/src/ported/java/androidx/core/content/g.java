package androidx.core.content;

/** R8$$SyntheticClass */
public final class g implements androidx.core.util.Predicate {
    public final Class a;
    public final androidx.core.util.Predicate b;

    public g(Class type, androidx.core.util.Predicate predicate) {
        this.a = type;
        this.b = predicate;
    }

    public final boolean test(Object object) {
        Class type = this.a;
        androidx.core.util.Predicate predicate = this.b;
        return androidx.core.content.IntentSanitizer$Builder.e(type, predicate, object);
    }
}
