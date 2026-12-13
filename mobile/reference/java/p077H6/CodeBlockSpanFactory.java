package p077H6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p057F6.MarkwonConfiguration;
import p057F6.RenderProps;
import p057F6.SpanFactory2;
import p087I6.CodeBlockSpan;

/* JADX INFO: renamed from: H6.b, reason: use source file name */
/* JADX INFO: compiled from: CodeBlockSpanFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class CodeBlockSpanFactory implements SpanFactory2 {
    @Override // p057F6.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo3276a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        return new CodeBlockSpan(markwonConfiguration.m3220e());
    }
}
