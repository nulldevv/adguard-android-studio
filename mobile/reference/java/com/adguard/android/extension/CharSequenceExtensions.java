package com.adguard.android.extension;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.URLSpan;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.android.extension.CharSequenceExtensionsKt, reason: use source file name */
/* JADX INFO: compiled from: CharSequenceExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"", "Landroid/text/SpannableString;", "a", "(Ljava/lang/CharSequence;)Landroid/text/SpannableString;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class CharSequenceExtensions {
    /* JADX INFO: renamed from: a */
    public static final SpannableString m16438a(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        SpannableString spannableString = new SpannableString(charSequence);
        Object[] spans = spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        Intrinsics3.m34266f(spans, "getSpans(...)");
        for (URLSpan uRLSpan : (URLSpan[]) spans) {
            final String url = uRLSpan.getURL();
            spannableString.setSpan(new URLSpan(url) { // from class: com.adguard.android.extension.CharSequenceExtensionsKt$removeLinkUnderline$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    Intrinsics3.m34267g(textPaint, "textPaint");
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                }
            }, spannableString.getSpanStart(uRLSpan), spannableString.getSpanEnd(uRLSpan), 0);
        }
        return spannableString;
    }
}
