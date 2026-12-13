package p141P5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p123N5.MarkwonConfiguration;
import p123N5.RenderProps;
import p123N5.SpanFactory2;
import p150Q5.CodeBlockSpan;

/* JADX INFO: renamed from: P5.b, reason: use source file name */
/* JADX INFO: compiled from: CodeBlockSpanFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class CodeBlockSpanFactory implements SpanFactory2 {
    @Override // p123N5.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo4647a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        return new CodeBlockSpan(markwonConfiguration.m4591e());
    }
}
