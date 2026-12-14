package androidx.core.content;

/** R8$$SyntheticClass */
public final class n implements androidx.core.util.Predicate {
    public n() {}

    public final boolean test(Object object) {
        android.net.Uri uri = (android.net.Uri) object;
        return androidx.core.content.IntentSanitizer$Builder.l(uri);
    }
}
