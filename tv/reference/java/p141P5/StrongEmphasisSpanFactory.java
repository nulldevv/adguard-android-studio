package p141P5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p123N5.MarkwonConfiguration;
import p123N5.RenderProps;
import p123N5.SpanFactory2;
import p150Q5.StrongEmphasisSpan;

/* JADX INFO: renamed from: P5.h, reason: use source file name */
/* JADX INFO: compiled from: StrongEmphasisSpanFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class StrongEmphasisSpanFactory implements SpanFactory2 {
    @Override // p123N5.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo4647a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        return new StrongEmphasisSpan();
    }
}
