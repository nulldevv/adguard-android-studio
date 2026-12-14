package androidx.core.content;

/** R8$$SyntheticClass */
public final class w implements androidx.core.util.Predicate {
    public final android.content.UriMatcher a;

    public w(android.content.UriMatcher uriMatcher) {
        this.a = uriMatcher;
    }

    public final boolean test(Object object) {
        android.content.UriMatcher uriMatcher = this.a;
        android.net.Uri uri = (android.net.Uri) object;
        return androidx.core.content.UriMatcherCompat.a(uriMatcher, uri);
    }
}
