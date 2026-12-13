package p141P5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p123N5.MarkwonConfiguration;
import p123N5.RenderProps;
import p123N5.SpanFactory2;
import p132O5.CoreProps;
import p150Q5.BulletListItemSpan;
import p150Q5.OrderedListItemSpan;

/* JADX INFO: renamed from: P5.g, reason: use source file name */
/* JADX INFO: compiled from: ListItemSpanFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class ListItemSpanFactory implements SpanFactory2 {
    @Override // p123N5.SpanFactory2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo4647a(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        if (CoreProps.a.BULLET == CoreProps.f3962a.m4641c(renderProps)) {
            return new BulletListItemSpan(markwonConfiguration.m4591e(), CoreProps.f3963b.m4641c(renderProps).intValue());
        }
        return new OrderedListItemSpan(markwonConfiguration.m4591e(), String.valueOf(CoreProps.f3964c.m4641c(renderProps)) + ". ");
    }
}
