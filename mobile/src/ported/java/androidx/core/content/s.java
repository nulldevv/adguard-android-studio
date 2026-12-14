package androidx.core.content;

/** R8$$SyntheticClass */
public final class s implements androidx.core.util.Predicate {
    public s() {}

    public final boolean test(Object object) {
        android.net.Uri uri = (android.net.Uri) object;
        return androidx.core.content.IntentSanitizer$Builder.m(uri);
    }
}
