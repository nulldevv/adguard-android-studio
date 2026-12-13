package p141P5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.core.spans.LinkSpan;
import p123N5.MarkwonConfiguration;
import p123N5.RenderProps;
import p123N5.SpanFactory2;
import p132O5.CoreProps;

/* JADX INFO: renamed from: P5.f, reason: use source file name */
/* JADX INFO: compiled from: LinkSpanFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class LinkSpanFactory implements SpanFactory2 {
    @Override // p123N5.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo4647a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        return new LinkSpan(markwonConfiguration.m4591e(), CoreProps.f3966e.m4641c(renderProps), markwonConfiguration.m4588b());
    }
}
