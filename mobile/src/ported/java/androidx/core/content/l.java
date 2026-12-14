package androidx.core.content;

/** R8$$SyntheticClass */
public final class l implements androidx.core.util.Predicate {
    public final String a;

    public l(String text) {
        this.a = text;
    }

    public final boolean test(Object object) {
        String text = this.a;
        android.net.Uri uri = (android.net.Uri) object;
        return androidx.core.content.IntentSanitizer$Builder.h(text, uri);
    }
}
