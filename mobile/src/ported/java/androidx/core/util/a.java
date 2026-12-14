package androidx.core.util;

/** R8$$SyntheticClass */
public final class a implements androidx.core.util.Predicate {
    public final androidx.core.util.Predicate a;
    public final androidx.core.util.Predicate b;

    public a(androidx.core.util.Predicate predicate, androidx.core.util.Predicate predicate2) {
        this.a = predicate;
        this.b = predicate2;
    }

    public final boolean test(Object object) {
        androidx.core.util.Predicate predicate = this.a;
        androidx.core.util.Predicate predicate2 = this.b;
        return androidx.core.util.Predicate.c(predicate, predicate2, object);
    }
}
