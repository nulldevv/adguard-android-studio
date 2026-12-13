package p077H6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p057F6.MarkwonConfiguration;
import p057F6.RenderProps;
import p057F6.SpanFactory2;
import p067G6.CoreProps;
import p087I6.HeadingSpan;

/* JADX INFO: renamed from: H6.e, reason: use source file name */
/* JADX INFO: compiled from: HeadingSpanFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class HeadingSpanFactory implements SpanFactory2 {
    @Override // p057F6.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo3276a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        return new HeadingSpan(markwonConfiguration.m3220e(), CoreProps.f2631d.m3270c(renderProps).intValue());
    }
}
