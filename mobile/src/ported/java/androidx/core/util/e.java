package androidx.core.util;

/** R8$$SyntheticClass */
public final class e implements androidx.core.util.Predicate {
    public final androidx.core.util.Predicate a;

    public e(androidx.core.util.Predicate predicate) {
        this.a = predicate;
    }

    public final boolean test(Object object) {
        androidx.core.util.Predicate predicate = this.a;
        return androidx.core.util.Predicate.b(predicate, object);
    }
}
