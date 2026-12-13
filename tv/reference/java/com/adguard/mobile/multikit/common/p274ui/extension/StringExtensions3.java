package com.adguard.mobile.multikit.common.p274ui.extension;

import android.text.TextPaint;
import android.text.style.URLSpan;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.StringExtensionsKt$removeLinkUnderline$1, reason: use source file name */
/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/extension/StringExtensionsKt$removeLinkUnderline$1", "Landroid/text/style/URLSpan;", "Landroid/text/TextPaint;", "textPaint", "Lm6/E;", "updateDrawState", "(Landroid/text/TextPaint;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StringExtensions3 extends URLSpan {
    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.m19859f(textPaint, "textPaint");
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
