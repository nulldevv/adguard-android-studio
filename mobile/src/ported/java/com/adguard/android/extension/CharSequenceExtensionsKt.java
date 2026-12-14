package com.adguard.android.extension;

import android.text.SpannableString;
import android.text.style.URLSpan;

public final class CharSequenceExtensionsKt {
    private CharSequenceExtensionsKt() {}

    /** Add URL spans that draw their text without underlining it. */
    public static final SpannableString a(CharSequence text) {
        kotlin.jvm.internal.p.g(text, "<this>");
        SpannableString result = new SpannableString(text);
        URLSpan[] links = result.getSpans(0, result.length(), URLSpan.class);
        kotlin.jvm.internal.p.f(links, "getSpans(...)");
        for (URLSpan link : links) {
            URLSpan plain = new CharSequenceExtensionsKt$removeLinkUnderline$1(link.getURL());
            result.setSpan(plain, result.getSpanStart(link), result.getSpanEnd(link), 0);
        }
        return result;
    }
}
