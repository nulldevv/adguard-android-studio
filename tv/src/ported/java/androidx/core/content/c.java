package androidx.core.content;

/** R8$$SyntheticClass */
public final class c implements androidx.core.util.Predicate {
    public final String a;

    public c(String text) {
        this.a = text;
    }

    public final boolean test(Object object) {
        String text = this.a;
        android.net.Uri uri = (android.net.Uri) object;
        return androidx.core.content.IntentSanitizer$Builder.g(text, uri);
    }
}
