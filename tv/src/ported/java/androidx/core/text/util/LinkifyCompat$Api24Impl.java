package androidx.core.text.util;

/** LinkifyCompat.java */
class LinkifyCompat$Api24Impl {
    private LinkifyCompat$Api24Impl() {}

    public static void addLinks(android.widget.TextView textView, java.util.regex.Pattern pattern, String text, String[] array, android.text.util.Linkify.MatchFilter matchFilter, android.text.util.Linkify.TransformFilter transformFilter) {
        android.text.util.Linkify.addLinks(textView, pattern, text, array, matchFilter, transformFilter);
    }

    public static boolean addLinks(android.text.Spannable spannable, java.util.regex.Pattern pattern, String text, String[] array, android.text.util.Linkify.MatchFilter matchFilter, android.text.util.Linkify.TransformFilter transformFilter) {
        return android.text.util.Linkify.addLinks(spannable, pattern, text, array, matchFilter, transformFilter);
    }
}
