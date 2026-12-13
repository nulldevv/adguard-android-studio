package io.noties.markwon.core.spans;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import p123N5.LinkResolver;
import p132O5.MarkwonTheme;

/* JADX INFO: loaded from: classes2.dex */
public class LinkSpan extends URLSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f14031e;

    /* JADX INFO: renamed from: i */
    public final String f14032i;

    /* JADX INFO: renamed from: j */
    public final LinkResolver f14033j;

    public LinkSpan(@NonNull MarkwonTheme markwonTheme, @NonNull String str, @NonNull LinkResolver linkResolver) {
        super(str);
        this.f14031e = markwonTheme;
        this.f14032i = str;
        this.f14033j = linkResolver;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.f14033j.mo4580a(view, this.f14032i);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        this.f14031e.m4792f(textPaint);
    }
}
