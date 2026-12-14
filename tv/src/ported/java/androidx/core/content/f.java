package androidx.core.content;

/** R8$$SyntheticClass */
public final class f implements androidx.core.util.Predicate {
    public final String a;

    public f(String text) {
        this.a = text;
    }

    public final boolean test(Object object) {
        String text = this.a;
        android.net.Uri uri = (android.net.Uri) object;
        return androidx.core.content.IntentSanitizer$Builder.n(text, uri);
    }
}
