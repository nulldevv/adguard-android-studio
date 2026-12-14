package androidx.core.text;

/** HtmlCompat.java */
class HtmlCompat$Api24Impl {
    private HtmlCompat$Api24Impl() {}

    public static android.text.Spanned fromHtml(String text, int value) {
        return android.text.Html.fromHtml(text, value);
    }

    public static android.text.Spanned fromHtml(String text, int value, android.text.Html.ImageGetter imageGetter, android.text.Html.TagHandler tagHandler) {
        return android.text.Html.fromHtml(text, value, imageGetter, tagHandler);
    }

    public static String toHtml(android.text.Spanned spanned, int value) {
        return android.text.Html.toHtml(spanned, value);
    }
}
