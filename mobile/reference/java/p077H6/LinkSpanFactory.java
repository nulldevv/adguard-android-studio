package p077H6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.core.spans.LinkSpan;
import p057F6.MarkwonConfiguration;
import p057F6.RenderProps;
import p057F6.SpanFactory2;
import p067G6.CoreProps;

/* JADX INFO: renamed from: H6.f, reason: use source file name */
/* JADX INFO: compiled from: LinkSpanFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkSpanFactory implements SpanFactory2 {
    @Override // p057F6.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo3276a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        return new LinkSpan(markwonConfiguration.m3220e(), CoreProps.f2632e.m3270c(renderProps), markwonConfiguration.m3217b());
    }
}
