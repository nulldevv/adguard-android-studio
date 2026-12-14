package androidx.core.content;

/** UriMatcherCompat.java */
public class UriMatcherCompat {
    private UriMatcherCompat() {}

    public static boolean a(android.content.UriMatcher uriMatcher, android.net.Uri uri) {
        return androidx.core.content.UriMatcherCompat.lambda$asPredicate$0(uriMatcher, uri);
    }

    public static androidx.core.util.Predicate asPredicate(android.content.UriMatcher uriMatcher) {
        androidx.core.content.w item = new androidx.core.content.w(uriMatcher);
        return item;
    }

    private static boolean lambda$asPredicate$0(android.content.UriMatcher uriMatcher, android.net.Uri uri) {
        int value = uriMatcher.match(uri);
        if (value == -1) {
            return false;
        }
        return true;
    }
}
