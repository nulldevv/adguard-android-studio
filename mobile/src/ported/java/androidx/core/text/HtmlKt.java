package androidx.core.text;

/** Html.kt */
public final class HtmlKt {
    private HtmlKt() {}

    public static final android.text.Spanned parseAsHtml(String text, int value, android.text.Html.ImageGetter imageGetter, android.text.Html.TagHandler tagHandler) {
        return androidx.core.text.HtmlCompat.fromHtml(text, value, imageGetter, tagHandler);
    }

    public static android.text.Spanned parseAsHtml$default(String text, int value, android.text.Html.ImageGetter imageGetter, android.text.Html.TagHandler tagHandler, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            int value4 = (value2 & 2);
            if (value4 == 0) {
                int value5 = (value2 & 4);
                if (value5 == 0) {
                    return androidx.core.text.HtmlCompat.fromHtml(text, value, imageGetter, tagHandler);
                }
                return androidx.core.text.HtmlCompat.fromHtml(text, value, imageGetter, (android.text.Html.TagHandler) null);
            }
            int value6 = (value2 & 4);
            if (value6 == 0) {
                return androidx.core.text.HtmlCompat.fromHtml(text, value, (android.text.Html.ImageGetter) null, tagHandler);
            }
            return androidx.core.text.HtmlCompat.fromHtml(text, value, (android.text.Html.ImageGetter) null, (android.text.Html.TagHandler) null);
        }
        int value7 = (value2 & 2);
        if (value7 == 0) {
            int value8 = (value2 & 4);
            if (value8 == 0) {
                return androidx.core.text.HtmlCompat.fromHtml(text, 0, imageGetter, tagHandler);
            }
            return androidx.core.text.HtmlCompat.fromHtml(text, 0, imageGetter, (android.text.Html.TagHandler) null);
        }
        int value9 = (value2 & 4);
        if (value9 == 0) {
            return androidx.core.text.HtmlCompat.fromHtml(text, 0, (android.text.Html.ImageGetter) null, tagHandler);
        }
        return androidx.core.text.HtmlCompat.fromHtml(text, 0, (android.text.Html.ImageGetter) null, (android.text.Html.TagHandler) null);
    }

    public static final String toHtml(android.text.Spanned spanned, int value) {
        return androidx.core.text.HtmlCompat.toHtml(spanned, value);
    }

    public static String toHtml$default(android.text.Spanned spanned, int value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            return androidx.core.text.HtmlCompat.toHtml(spanned, value);
        }
        return androidx.core.text.HtmlCompat.toHtml(spanned, 0);
    }
}
