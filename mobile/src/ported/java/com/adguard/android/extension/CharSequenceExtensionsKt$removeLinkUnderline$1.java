package com.adguard.android.extension;

import android.text.TextPaint;
import android.text.style.URLSpan;

public final class CharSequenceExtensionsKt$removeLinkUnderline$1 extends URLSpan {
    public CharSequenceExtensionsKt$removeLinkUnderline$1(String url) {
        super(url);
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        kotlin.jvm.internal.p.g(textPaint, "textPaint");
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
