package io.noties.markwon.core.spans;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import p057F6.LinkResolver;
import p067G6.MarkwonTheme;

/* JADX INFO: loaded from: classes3.dex */
public class LinkSpan extends URLSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f33883e;

    /* JADX INFO: renamed from: i */
    public final String f33884i;

    /* JADX INFO: renamed from: j */
    public final LinkResolver f33885j;

    public LinkSpan(@NonNull MarkwonTheme markwonTheme, @NonNull String str, @NonNull LinkResolver linkResolver) {
        super(str);
        this.f33883e = markwonTheme;
        this.f33884i = str;
        this.f33885j = linkResolver;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.f33885j.mo3209a(view, this.f33884i);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        this.f33883e.m3850f(textPaint);
    }
}
